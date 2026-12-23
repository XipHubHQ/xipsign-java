#!/bin/sh
# Makes the SDK from openapi.json, the API's document: scripts/sdk-document.jq writes the document
# it is generated from, openapi-generator 7.17.0 generates the client from that with
# openapi-generator.yaml, and this script holds each call to its time whole, reads each answer as
# UTF-8, takes a 204 alone where a call has nothing to answer, keeps the members a filled value's
# kind doesn't name, keeps the reader's own error out of what a call throws, refuses an id that
# would name
# another path and an Authorization a call is given, leaves out the download no call uses, reads
# each member only as its JSON type, with no setting a host makes for every mapper in its JVM,
# writes the comments' characters back, cuts the generator's own words, as scripts/comments.awk
# says, writes ApiVersion.java from the document's info.version and server, and writes
# Members.java, what each object of the document holds, from the marks scripts/sdk-document.jq
# leaves over the models.
# Nothing it writes is edited by hand. The SDK's own classes, XipSign.java, the webhook's check,
# JsonTypes.java and api/WholeCall.java, are left as they are. The generator is
# openapi-generator-cli on the PATH or, where OPENAPI_GENERATOR_JAR names one, that jar run by java.
# Nothing is fetched.
set -eu
cd "$(dirname "$0")/.."

sources=src/main/java/com/xiphub/xipsign/sdk

generator() {
  if [ -n "${OPENAPI_GENERATOR_JAR:-}" ]; then
    java -jar "$OPENAPI_GENERATOR_JAR" "$@"
  else
    openapi-generator-cli "$@"
  fi
}
have=$(generator version)
if [ "$have" != 7.17.0 ]; then
  echo "openapi-generator is $have, and this SDK is generated with 7.17.0." >&2
  exit 1
fi

if ! version=$(jq -er '.info.version | select(test("^[0-9]{4}-[0-9]{2}-[0-9]{2}$"))' openapi.json); then
  echo "openapi.json's info.version is not a day, as 2026-09-26 is." >&2
  exit 1
fi
if ! origin=$(jq -er '.servers
  | select(length == 1 and (.[0] | keys) == ["url"])
  | .[0].url | select(test("^https://[a-z0-9.-]+$"))' openapi.json); then
  echo "openapi.json's servers aren't one https address." >&2
  exit 1
fi

work=$(mktemp -d)
trap 'rm -rf "$work"' EXIT
jq -f scripts/sdk-document.jq openapi.json > "$work/openapi.json"

# The Java files the last run wrote go first, so that one the document no longer makes doesn't stay.
if [ -f .openapi-generator/FILES ]; then
  grep -E '^src/main/java/([A-Za-z0-9_]+/)*[A-Za-z0-9_]+\.java$' .openapi-generator/FILES |
    while IFS= read -r file; do
      rm -f "./$file"
    done
fi

generator generate -g java -i "$work/openapi.json" -o . -c openapi-generator.yaml

# Jackson reads a member left out as null, and takes null wherever a member is: each object a call's
# answer, a refusal or a webhook's event holds is held by JsonTypes to what scripts/sdk-document.jq
# marks over each class the generator makes of an object schema, the members it requires, those
# that take no null, the lists whose items take none and, for an object that is one of several
# kinds, each kind's members. The marks are read into Members.java, each by its class, and cut.
# Each model but AbstractOpenApiSchema holds one mark, over its class, or the run stops here.
grep -E "^$sources/model/[A-Za-z0-9_]+[.]java\$" .openapi-generator/FILES > "$work/models"
mkdir "$work/models.out"
if ! awk -v out="$work/models.out" -v entries="$work/members" '
    function names(list,    part, count, i, text) {
      count = split(list, part, ",")
      text = ""
      for (i = 1; i <= count; i++) {
        text = text (i > 1 ? ", " : "") "\"" part[i] "\""
      }
      return "Set.of(" text ")"
    }
    function kinds(list,    kind, count, i, pair, text) {
      if (list == "") {
        return "Map.of()"
      }
      count = split(list, kind, ";")
      text = ""
      for (i = 1; i <= count; i++) {
        split(kind[i], pair, ":")
        text = text (i > 1 ? ", " : "") "\"" pair[1] "\", " names(pair[2])
      }
      return "Map.of(" text ")"
    }
    FNR == 1 {
      if (mark != "") {
        failed = 1
      }
      if (number > 0) {
        close(out "/" number)
      }
      number++
      name = FILENAME
      sub(/.*\//, "", name)
      sub(/[.]java$/, "", name)
      file[name] = 1
    }
    /^\/\/xipsign-members[|]/ {
      if (mark != "" || name in marked || split($0, part, "[|]") != 5) {
        failed = 1
      }
      mark = $0
      next
    }
    mark != "" {
      if ($1 != "public" || $2 != "class" || $3 != name) {
        failed = 1
      }
      split(mark, part, "[|]")
      marked[name] = 1
      entry[++count] = "          Map.entry(\n" \
        "              com.xiphub.xipsign.sdk.model." name ".class,\n" \
        "              new Members(\n" \
        "                  " names(part[2]) ",\n" \
        "                  " names(part[3]) ",\n" \
        "                  " names(part[4]) ",\n" \
        "                  " kinds(part[5]) "))"
      mark = ""
    }
    { print > (out "/" number) }
    END {
      if (mark != "" || count == 0) {
        failed = 1
      }
      for (name in file) {
        if ((name in marked) == (name == "AbstractOpenApiSchema")) {
          failed = 1
        }
      }
      for (i = 1; i <= count; i++) {
        print entry[i] (i < count ? "," : ");") > entries
      }
      exit failed
    }
  ' $(cat "$work/models"); then
  echo "openapi-generator wrote a model without its members' mark, or with two: see how JsonTypes should hold it to its schema." >&2
  exit 1
fi
number=0
while IFS= read -r file; do
  number=$((number + 1))
  cat "$work/models.out/$number" > "$file"
done < "$work/models"

# Each call is held to its time whole, and a reader's error never leaves it. As generated, a call is
# sent with Java's request timeout, which ends once the answer's headers are in, so each goes
# through WholeCall, the SDK's own, which waits for the whole answer within that time. The JSON
# reader's own error, which may quote the answer, would be thrown as the call's cause: an answer
# that can't be read, an empty one or null too, is thrown as an error that quotes nothing. And an
# answer's bytes became text by the machine's own character set, where the API writes UTF-8: each
# call's, and the error's for an answer that wasn't a success, are read as UTF-8. Every call of the
# generated document answers JSON or, where it has nothing to answer, a 204: one that answers JSON
# takes all three, one with nothing to answer takes a 204 alone for success, since any other answer,
# such as a gateway's page at 200, isn't the API's, and the error and the import go in once each.
# A call's id goes into its path: one that is empty, . or .., as the path would hold it, names
# another path, the list or the root, so the call refuses it, as it refuses a null one, in the
# SDK's words. The generator's other checks of a required parameter, of a header or a body, go,
# since the API answers a missing one itself. Or the run stops here.
calls=$(jq '[.paths[][] | objects | select(has("operationId"))] | length' "$work/openapi.json")
voids=$(jq '[.paths[][] | objects | select(has("operationId"))
  | select([.responses | to_entries[] | select(.key | startswith("2")) | .value | has("content")] | any | not)] | length' \
  "$work/openapi.json")
parameters='. as $document | .paths[][] | objects | . as $operation | .parameters[]?
  | if has("$ref") then ."$ref" as $ref | $document | getpath($ref | ltrimstr("#/") | split("/")) else . end
  | {operation: $operation.operationId, in, name, required}'
ids=$(jq -r "$parameters"' | select(.in == "path") | "\(.operation) \(.name)"' "$work/openapi.json")
required=$(jq "[$parameters | select(.required == true)] | length" "$work/openapi.json")
required=$((required + $(jq '[.paths[][] | objects | select(.requestBody.required == true)] | length' "$work/openapi.json")))
if ! awk -v calls="$calls" -v voids="$voids" -v ids="$ids" -v required="$required" '
    BEGIN {
      count = split(ids, pairs, "\n")
      for (i = 1; i <= count; i++) {
        if (pairs[i] != "") {
          path[pairs[i]] = 1
          paths++
        }
      }
    }
    /^import java\.nio\.channels\.Pipe;$/ {
      print
      print "import java.nio.charset.StandardCharsets;"
      imports++
      next
    }
    /^    \/\/ verify the required parameter \047[A-Za-z0-9]+\047 is set$/ {
      name = $0
      sub(/^    \/\/ verify the required parameter \047/, "", name)
      sub(/\047 is set$/, "", name)
      getline test
      getline thrownLine
      getline closeLine
      operation = thrownLine
      sub(/^      throw new ApiException\(400, "Missing the required parameter \047[A-Za-z0-9]+\047 when calling /, "", operation)
      sub(/"\);$/, "", operation)
      if (test != "    if (" name " == null) {" ||
          thrownLine != "      throw new ApiException(400, \"Missing the required parameter \047" name "\047 when calling " operation "\");" ||
          closeLine != "    }") {
        exit 1
      }
      if ((operation " " name) in path) {
        print "    // An id that is empty, . or .., as the path would hold it, names another path."
        print "    if (" name " == null || ApiClient.urlEncode(" name ").matches(\"\\\\.{0,2}\")) {"
        print "      throw new IllegalArgumentException(\"" operation " needs an id.\");"
        print "    }"
        guarded++
      } else {
        cut++
      }
      next
    }
    /^    String body = response\.body\(\) == null \? null : new String\(response\.body\(\)\.readAllBytes\(\)\);$/ {
      print "    String body ="
      print "        response.body() == null"
      print "            ? null"
      print "            : new String(response.body().readAllBytes(), StandardCharsets.UTF_8);"
      thrown++
      next
    }
    /^        String responseBody = new String\(localVarResponse\.body\(\)\.readAllBytes\(\)\);$/ {
      print "        String responseBody ="
      print "            new String(localVarResponse.body().readAllBytes(), StandardCharsets.UTF_8);"
      decoded++
      next
    }
    /^      HttpResponse<InputStream> localVarResponse = memberVarHttpClient\.send\($/ {
      getline request
      getline handler
      if (request == "          localVarRequestBuilder.build()," &&
          handler == "          HttpResponse.BodyHandlers.ofInputStream());") {
        print "      HttpResponse<InputStream> localVarResponse ="
        print "          WholeCall.send(memberVarHttpClient, localVarRequestBuilder.build());"
        held++
        next
      }
      print
      print request
      print handler
      next
    }
    /^        [A-Za-z0-9]+ responseValue = responseBody\.isBlank\(\)\? null: memberVarObjectMapper\.readValue\(responseBody, new TypeReference<[A-Za-z0-9]+>\(\) [{][}]\);$/ {
      type = $1
      print "        " type " responseValue = null;"
      print "        try {"
      print "          responseValue = memberVarObjectMapper.readValue(responseBody, new TypeReference<" type ">() {});"
      print "        } catch (IOException | RuntimeException unread) {"
      print "          // Nothing of the reader\047s error is kept: it may quote the answer."
      print "        }"
      print "        if (responseValue == null) {"
      print "          throw new ApiException("
      print "              localVarResponse.statusCode(), \"The answer couldn\047t be read.\");"
      print "        }"
      quiet++
      next
    }
    /^        return new ApiResponse<>\($/ {
      getline status
      getline headers
      getline value
      if (value == "            null") {
        print "        if (localVarResponse.statusCode() != 204) {"
        print "          throw new ApiException("
        print "              localVarResponse.statusCode(), \"The answer couldn\047t be read.\");"
        print "        }"
        empty++
      }
      print
      print status
      print headers
      print value
      next
    }
    { print }
    END {
      printf "calls %d: held %d, decoded %d, quiet %d, empty %d of %d, error %d, import %d, ids %d of %d, checks cut %d of %d\n",
             calls, held, decoded, quiet, empty, voids, thrown, imports, guarded, paths, cut, required - paths > "/dev/stderr"
      exit !(calls > 0 && held == calls && decoded == calls - voids && quiet == calls - voids && empty == voids &&
             thrown == 1 && imports == 1 && paths > 0 && guarded == paths && cut == required - paths)
    }
  ' "$sources/api/XipSignApi.java" > "$work/XipSignApi.java"; then
  echo "openapi-generator wrote XipSignApi another way: see how each call should be sent, checked and read." >&2
  exit 1
fi
cat "$work/XipSignApi.java" > "$sources/api/XipSignApi.java"

# Puts OWN in place of the lines GENERATED, which must be in the file once, or the run stops here.
replace() {
  if ! GENERATED=$2 OWN=$3 awk '
      BEGIN { lines = split(ENVIRON["GENERATED"], want, "\n") }
      !at && $0 == want[1] {
        if (lines == 1) { print ENVIRON["OWN"]; replaced++ } else { at = 1 }
        next
      }
      at {
        if ($0 != want[++at]) { failed = 1; exit }
        if (at == lines) { print ENVIRON["OWN"]; replaced++; at = 0 }
        next
      }
      { print }
      END { exit failed || replaced != 1 }
    ' "$1" > "$work/replaced"; then
    echo "openapi-generator wrote $1 another way: see how to $4." >&2
    exit 1
  fi
  cat "$work/replaced" > "$1"
}

# An error keeps a refusal of the API, read by the schema the document gives one, and nothing of any
# other answer, whatever its status: not its body and not its headers, which may hold an address or
# a key. No message quotes a body. The public method the generator writes after it, which saves an
# answer's body to a file of the disk, goes with its helper and File's import, since every call
# answers JSON and none uses it.
replace "$sources/api/XipSignApi.java" \
'import java.io.ByteArrayOutputStream;
import java.io.File;' \
'import java.io.ByteArrayOutputStream;' \
  "leave out the download no call uses"
replace "$sources/api/XipSignApi.java" \
'    String message = formatExceptionMessage(operationId, response.statusCode(), body);
    return new ApiException(response.statusCode(), message, response.headers(), body);
  }

  private String formatExceptionMessage(String operationId, int statusCode, String body) {
    if (body == null || body.isEmpty()) {
      body = "[no body]";
    }
    return operationId + " call failed with: " + statusCode + " - " + body;
  }

  /**
   * Download file from the given response.
   *
   * @param response Response
   * @return File
   * @throws ApiException If fail to read file content from response and write to disk
   */
  public File downloadFileFromResponse(HttpResponse<InputStream> response) throws ApiException {
    try {
      File file = prepareDownloadFile(response);
      java.nio.file.Files.copy(response.body(), file.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
      return file;
    } catch (IOException e) {
      throw new ApiException(e);
    }
  }

  /**
   * <p>Prepare the file for download from the response.</p>
   *
   * @param response a {@link java.net.http.HttpResponse} object.
   * @return a {@link java.io.File} object.
   * @throws java.io.IOException if any.
   */
  private File prepareDownloadFile(HttpResponse<InputStream> response) throws IOException {
    String filename = null;
    java.util.Optional<String> contentDisposition = response.headers().firstValue("Content-Disposition");
    if (contentDisposition.isPresent() && !"".equals(contentDisposition.get())) {
      // Get filename from the Content-Disposition header.
      java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("filename=['"'"'\"]?([^'"'"'\"\\s]+)['"'"'\"]?");
      java.util.regex.Matcher matcher = pattern.matcher(contentDisposition.get());
      if (matcher.find())
        filename = matcher.group(1);
    }
    File file = null;
    if (filename != null) {
      java.nio.file.Path tempDir = java.nio.file.Files.createTempDirectory("swagger-gen-native");
      java.nio.file.Path filePath = java.nio.file.Files.createFile(tempDir.resolve(filename));
      file = filePath.toFile();
      tempDir.toFile().deleteOnExit();   // best effort cleanup
      file.deleteOnExit(); // best effort cleanup
    } else {
      file = java.nio.file.Files.createTempFile("download-", "").toFile();
      file.deleteOnExit(); // best effort cleanup
    }
    return file;
  }' \
'    if (!refusal(body)) {
      return new ApiException(response.statusCode(), "The answer couldn'"'"'t be read.");
    }
    String message = operationId + " call failed with: " + response.statusCode();
    return new ApiException(response.statusCode(), message, response.headers(), body);
  }

  // Whether an answer is a refusal of the API: read as the document gives one, each member of its
  // type and each it requires there, as XipSign.refusal reads it.
  private boolean refusal(String body) {
    try {
      return memberVarObjectMapper.readValue(body, com.xiphub.xipsign.sdk.model.ApiError.class)
          != null;
    } catch (IOException | RuntimeException unread) {
      return false;
    }
  }' \
  "keep a refusal and nothing of any other answer, and leave out the download no call uses"

# A call's map of headers is set on its request before the client sets its own key there, in place
# of any Authorization the map holds: a call given one would go under the key of the client, into
# its org, and not under the key it was given. So the map is read once, and one that names an
# Authorization, in any case, is refused in the SDK's words before any of its headers is set: the
# JDK's own refusal of a header, one before it in the map among them, would come first, and quote
# the value. Each call sets its map through the one helper, or the run stops here.
replace "$sources/api/XipSignApi.java" \
'    static HttpRequest.Builder withAdditionalHeaders(HttpRequest.Builder builder, Map<String, String> headers) {
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builder.header(entry.getKey(), entry.getValue());' \
'    static HttpRequest.Builder withAdditionalHeaders(HttpRequest.Builder builder, Map<String, String> headers) {
        if (headers != null) {
            // The client sets its own key on each call, in place of any Authorization the call
            // names, which would send the call into the org of the client: a map that names one is
            // refused before any of its headers is set, so that no value of it is quoted.
            List<Map.Entry<String, String>> given = new ArrayList<>(headers.entrySet());
            for (Map.Entry<String, String> entry : given) {
                if ("Authorization".equalsIgnoreCase(entry.getKey())) {
                    throw new IllegalArgumentException(
                        "A call takes no key of its own: make a client with XipSign.builder(apiKey) for each key.");
                }
            }
            for (Map.Entry<String, String> entry : given) {
                builder.header(entry.getKey(), entry.getValue());' \
  "refuse an Authorization a call is given"
if [ "$(grep -c '^    localVarRequestBuilder = HttpRequestBuilderExtensions[.]withAdditionalHeaders(localVarRequestBuilder, headers);$' "$sources/api/XipSignApi.java")" != "$calls" ]; then
  echo "openapi-generator wrote XipSignApi another way: see how each call should set its map of headers." >&2
  exit 1
fi

# The JSON reader takes the first value of an answer and leaves what follows it: an answer with
# anything after its value can't be read either.
if ! awk '
    { print }
    $0 == "    mapper.configure(DeserializationFeature.FAIL_ON_INVALID_SUBTYPE, false);" {
      print "    mapper.configure(DeserializationFeature.FAIL_ON_TRAILING_TOKENS, true);"
      added++
    }
    END { exit added != 1 }
  ' "$sources/ApiClient.java" > "$work/ApiClient.java"; then
  echo "openapi-generator wrote ApiClient another way: see how to refuse what follows an answer." >&2
  exit 1
fi
cat "$work/ApiClient.java" > "$sources/ApiClient.java"

# The JSON reader takes a number or a boolean for a string, a string for a number or a boolean, a
# fraction for an integer and a number for a date-time, and a mapper made new takes the limits a host
# set for every mapper in its JVM: the SDK's mapper reads each member only as the JSON type the
# document gives it, and a date-time only in RFC 3339's form, by JsonTypes, in place of the
# generator's own date-time reader, and is made with JsonTypes' factory, whose limits are Jackson's
# own. Whatever else an answer holds, it can't be read.
replace "$sources/ApiClient.java" \
'    ObjectMapper mapper = new ObjectMapper();' \
'    ObjectMapper mapper = new ObjectMapper(JsonTypes.factory());' \
  "make the SDK's mapper with Jackson's own limits"
replace "$sources/ApiClient.java" \
'    mapper.registerModule(new RFC3339JavaTimeModule());' \
'    JsonTypes.hold(mapper);' \
  "read each member only as its JSON type"

# The generator writes a comment's characters as HTML entities, and a type's angle brackets bare
# would break the Javadoc: each comment's entities are written back, a generic type inside {@code}.
grep -E '^src/main/java/.*\.java$' .openapi-generator/FILES > "$work/java"
while IFS= read -r file; do
  awk '
    /^[ \t]*\/[*]/ { inside = 1 }
    inside || /; \/\/ / {
      if ($0 ~ /[*]\//) {
        inside = 0
      }
      while (match($0, /ApiResponse&lt;[A-Za-z0-9]+&gt;/)) {
        $0 = substr($0, 1, RSTART - 1) "{@code ApiResponse<" substr($0, RSTART + 15, RLENGTH - 19) ">}" \
             substr($0, RSTART + RLENGTH)
      }
      gsub(/&#39;/, "\047")
      gsub(/&quot;/, "\"")
      gsub(/&#x60;/, "`")
      gsub(/&#x3D;/, "=")
    }
    { print }
  ' "$file" > "$work/comments.java"
  cat "$work/comments.java" > "$file"
done < "$work/java"

# The generator's own words go, as scripts/comments.awk says: its header but for the document's title
# and version, its @Generated mark, and a doc comment's lines that say a name back or what the
# signature shows.
mkdir "$work/comments"
if ! awk -v out="$work/comments" -f scripts/comments.awk $(cat "$work/java"); then
  echo "openapi-generator wrote its words another way: see which scripts/comments.awk should cut." >&2
  exit 1
fi
number=0
while IFS= read -r file; do
  number=$((number + 1))
  cat "$work/comments/$number" > "$file"
done < "$work/java"

# What a signing request shows as filled in keeps the members its kind doesn't name, as they came,
# which JsonTypes reads into it: a kind added later is handed on whole. It is the one model that
# holds members beyond its own, and no call sends it. Or the run stops here.
filled="$sources/model/SigningRequestFilledInnerValue.java"
replace "$filled" \
'public class SigningRequestFilledInnerValue {' \
'public class SigningRequestFilledInnerValue {
  private final java.util.Map<String, Object> additionalProperties = new java.util.LinkedHashMap<>();

  /** The members the kind of value does not name, as they came. */
  @com.fasterxml.jackson.annotation.JsonAnyGetter
  public java.util.Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /** Keeps a member the kind of value does not name. */
  public void putAdditionalProperty(String name, Object value) {
    additionalProperties.put(name, value);
  }
' \
  "keep the members a filled value's kind doesn't name"
replace "$filled" \
'    return Objects.equals(this.kind, signingRequestFilledInnerValue.kind) &&' \
'    return Objects.equals(this.additionalProperties, signingRequestFilledInnerValue.additionalProperties) &&
        Objects.equals(this.kind, signingRequestFilledInnerValue.kind) &&' \
  "compare the members a filled value's kind doesn't name"
replace "$filled" \
'    return Objects.hash(kind, text, day, checked, name, markSha256, signer);' \
'    return Objects.hash(kind, text, day, checked, name, markSha256, signer, additionalProperties);' \
  "hash the members a filled value's kind doesn't name"
replace "$filled" \
'    sb.append("}");' \
'    sb.append("    additionalProperties: ").append(toIndentedString(additionalProperties)).append("\n");
    sb.append("}");' \
  "print the members a filled value's kind doesn't name"

# A member an answer gains within its version is read and dropped, since ApiClient's reader doesn't
# refuse one it doesn't know, and no model but the filled value above holds members beyond its own,
# which the API refuses in a request.
if ! grep -q -x -F '    mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);' "$sources/ApiClient.java" ||
  grep -rn -E 'JsonAny(Getter|Setter)' src/main/java | grep -v "^$filled:"; then
  echo "openapi-generator reads or writes a member a model doesn't name another way: see how the SDK should." >&2
  exit 1
fi

# A credential an answer holds prints as *, as scripts/sdk-document.jq marks it.
for member in SealedCopyDownload:url SigningSession:embedUrl DraftCreated:prepareUrl \
  SigningRequestDocumentsInnerLink:url WebhookCreated:secret; do
  model=${member%%:*}
  if ! grep -q -F "sb.append(\"    ${member#*:}: \").append(\"*\")" "$sources/model/$model.java"; then
    echo "openapi-generator prints $model's ${member#*:}: see how to keep it from being printed." >&2
    exit 1
  fi
done

if grep -rn -E 'java\.util\.logging|Logger|System\.(out|err)|printStackTrace|TODO|FIXME|xipsign-members|&(lt|gt|amp|quot|#x?[0-9A-Fa-f]+);|[Oo]pen[Aa][Pp][Ii][- ]?[Gg]enerator|[Oo]pen[Aa][Pp][Ii][Tt]ools|annotation\.Generated' src/main/java; then
  echo "openapi-generator wrote a line that logs, a marker, an HTML entity or its own name: see how to leave it out." >&2
  exit 1
fi

cat > "$sources/ApiVersion.java" <<EOF
/* Generated by scripts/generate.sh from openapi.json's info.version and server. Do not edit. */

package com.xiphub.xipsign.sdk;

/** The version of XipSign's API this SDK is made from, and where it answers. */
final class ApiVersion {
  /** The version each request names in its Xip-Version header. */
  static final String API_VERSION = "$version";

  static final String ORIGIN = "$origin";

  private ApiVersion() {}
}
EOF

{
  cat <<'EOF'
/* Generated by scripts/generate.sh from openapi.json's schemas. Do not edit. */

package com.xiphub.xipsign.sdk;

import java.util.Map;
import java.util.Set;

/**
 * What each object of the API's document holds, by the class the SDK reads it into: the members its
 * schema requires, those whose schema takes no null, the lists whose items take none and, for an
 * object that is one of several kinds, each kind's members, each by its name in JSON. JsonTypes
 * holds each object it reads to them.
 */
final class Members {

  private static final Map<Class<?>, Members> OF =
      Map.ofEntries(
EOF
  cat "$work/members"
  cat <<'EOF'

  final Set<String> required;
  final Set<String> nonNull;
  final Set<String> nonNullItems;
  final Map<String, Set<String>> kinds;

  private Members(
      Set<String> required,
      Set<String> nonNull,
      Set<String> nonNullItems,
      Map<String, Set<String>> kinds) {
    this.required = required;
    this.nonNull = nonNull;
    this.nonNullItems = nonNullItems;
    this.kinds = kinds;
  }

  /** What an object read into type holds, or null for a type the document makes no object of. */
  static Members of(Class<?> type) {
    return OF.get(type);
  }
}
EOF
} > "$sources/Members.java"
