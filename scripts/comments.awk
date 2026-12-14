# Cuts the generator's own words from the files it wrote, as scripts/generate.sh runs it over them:
# each file's header keeps the document's title and version alone, the generator's mark, its
# @Generated annotation, goes, and a doc comment, which Javadoc shows, keeps what a name is, takes,
# does or returns. Cut from a doc comment: a line that says a name back, as "Get title", "@return
# title" and a model's class named alone; what the signature already shows, as a parameter's type
# or that it is required, which its annotation shows; a line that says what a name is for or how
# to use it; a caveat; and words that aren't true of what they describe. A doc comment left with no
# words goes whole. Each file's text goes to a file of its own in the folder out names, numbered in
# the order the files were given, and the run fails where a line it cuts, or a header, isn't where
# the generator wrote it.

BEGIN {
  # Lines cut wherever they stand in a doc comment, by their words with the indent set aside.
  cut["* <p>This class can be constructed and modified, then used to instantiate the"] = 1
  cut["* various API classes. The API classes use the settings in this class to"] = 1
  cut["* configure themselves, but otherwise do not store a link to this class.</p>"] = 1
  cut["* <p>This class is mutable and not synchronized, so it is not thread-safe."] = 1
  cut["* The API classes generated from this are immutable and thread-safe.</p>"] = 1
  cut["* <p>The setter methods of this class return the current object to facilitate"] = 1
  cut["* a fluent style of configuration.</p>"] = 1
  cut["* Create an instance of ApiClient."] = 1
  cut["* @param builder Http client builder."] = 1
  cut["* @param mapper Object mapper."] = 1
  cut["* @param baseUri Base URI"] = 1
  cut["* @param builder Custom client builder."] = 1
  cut["* @return The HTTP client."] = 1
  cut["* @param mapper Custom object mapper."] = 1
  cut["* <p>This is useful for altering the requests in a custom manner, such as"] = 1
  cut["* adding headers. It could also be used for logging and monitoring.</p>"] = 1
  cut["* <p>This is useful for logging, monitoring or extraction of header variables</p>"] = 1
  cut["* <p>This is the value used by default for each request, though it can be"] = 1
  cut["* overridden on a per-request basis with a request interceptor.</p>"] = 1
  cut["* @param connectTimeout connection timeout in milliseconds"] = 1
  cut["* Get connection timeout (in milliseconds)."] = 1
  cut["* @return Timeout in milliseconds"] = 1
  cut["* @return Default API client"] = 1
  cut["* @param apiClient API client"] = 1
  cut["* @param data The object deserialized from response bod"] = 1
  cut["* @return HTTP status code"] = 1
  cut["* @return Headers as an HttpHeaders object"] = 1
  cut["* @return Response body in the form of string"] = 1
  cut["* @param dateFormat Date format"] = 1
  cut["* Get the object mapper"] = 1
  cut["* @return object mapper"] = 1
  cut["* @param json JSON instance to be used"] = 1
  cut["* Is nullable"] = 1
  cut["* @param response Response"] = 1
  cut["* @throws ApiException If fail to read file content from response and write to disk"] = 1
  cut["* @throws ApiException if fails to make API call"] = 1
  # Lines whose last words go: how to use a name, or a unit the name doesn't take.
  shorten["* Set a custom async response interceptor. Use this interceptor when asyncNative is set to 'true'."] = "* Set a custom async response interceptor."
  shorten["* Get the custom async response interceptor. Use this interceptor when asyncNative is set to 'true'."] = "* Get the custom async response interceptor."
  shorten["* Sets the connect timeout (in milliseconds) for the http client."] = "* Sets the connect timeout for the http client."
  # A response interceptor isn't invoked before a request, as its parameter's words say.
  responses["* Set a custom response interceptor."] = 1
  responses["* Set a custom async response interceptor."] = 1
  file = 0
}

# A line's words, with the indent and any trailing blanks set aside.
function words(line) {
  sub(/^[ \t]+/, "", line)
  sub(/[ \t]+$/, "", line)
  return line
}

# Whether a doc comment's line is the generator's own and goes, first being the comment's first line
# of words.
function said(line, first,   text) {
  text = words(line)
  if (text in cut) {
    hits[text]++
    return 1
  }
  if ((first in responses) && (text == "* @param interceptor A function invoked before creating each request. A value" ||
      text == "*                    of null resets the interceptor to a no-op.")) {
    interceptors++
    return 1
  }
  if (text ~ /^\* @param apiRequest \{@link API[A-Za-z0-9]+Request\}$/ ||
      text ~ /^\* @param [A-Za-z0-9]+  \((required|optional)\)$/ ||
      text ~ /^\* @return [A-Za-z0-9]+$/ ||
      text ~ /^\* @return \{@code ApiResponse<[A-Za-z0-9]+>\}$/ ||
      text ~ /^\* Get [a-z][A-Za-z0-9]*$/ ||
      text ~ /^\* Return true if this [A-Za-z0-9_]+ object is equal to o\.$/ ||
      (model && text ~ /^\* [A-Z][A-Za-z0-9]*$/)) {
    echoes++
    return 1
  }
  return 0
}

# Writes the doc comment held in block, less the generator's own lines.
function flush(   i, text, first, kept, n, lines, out_lines, indent) {
  first = ""
  for (i = 2; i < count; i++) {
    text = words(block[i])
    if (text in shorten) {
      shortened[text]++
      indent = block[i]
      sub(/\*.*$/, "", indent)
      block[i] = indent shorten[text]
      text = shorten[text]
    }
    if (first == "" && text != "*") {
      first = text
    }
  }
  n = 0
  for (i = 2; i < count; i++) {
    if (said(block[i], first)) {
      continue
    }
    if (block[i] ~ /^[ \t]*\* @param [A-Za-z0-9]+ .* \(required\)$/) {
      sub(/ \(required\)$/, "", block[i])
      required++
    }
    kept[++n] = block[i]
  }
  # A blank line at either end, or after another, goes.
  lines = 0
  for (i = 1; i <= n; i++) {
    if (words(kept[i]) == "*" && (lines == 0 || i == n || words(kept[i + 1]) == "*")) {
      continue
    }
    out_lines[++lines] = kept[i]
  }
  if (lines > 0) {
    print block[1] > target
    for (i = 1; i <= lines; i++) {
      print out_lines[i] > target
    }
    print block[count] > target
  } else {
    emptied++
  }
  count = 0
}

FNR == 1 {
  if (count > 0 || inHeader) {
    exit 1
  }
  if (target != "") {
    close(target)
  }
  file++
  target = out "/" file
  model = FILENAME ~ /\/model\/[A-Za-z0-9]+\.java$/
  title = ""
  version = ""
  if ($0 == "/*") {
    inHeader = 1
    next
  }
}

inHeader {
  if ($0 == " */") {
    if (title == "" || version == "") {
      exit 1
    }
    print "/*" > target
    print title > target
    print " *" > target
    print version > target
    print " */" > target
    headers++
    inHeader = 0
  } else if (FNR == 2) {
    title = $0
  } else if ($0 ~ /^ \* The version of the OpenAPI document: [0-9][0-9][0-9][0-9]-[0-9][0-9]-[0-9][0-9]$/) {
    version = $0
  }
  next
}

words($0) == "@jakarta.annotation.Generated(value = \"org.openapitools.codegen.languages.JavaClientCodegen\", comments = \"Generator version: 7.17.0\")" {
  marks++
  next
}

count > 0 {
  block[++count] = $0
  if ($0 ~ /\*\//) {
    flush()
  }
  next
}

/^[ \t]*\/\*\*$/ {
  count = 1
  block[1] = $0
  next
}

{ print > target }

END {
  failed = count > 0 || inHeader || file != ARGC - 1 || headers != file || marks == 0 || echoes == 0 ||
           interceptors != 4 || required == 0
  for (text in cut) {
    if (!(text in hits)) {
      print "not found: " text > "/dev/stderr"
      failed = 1
    }
  }
  for (text in shorten) {
    if (!(text in shortened)) {
      print "not found: " text > "/dev/stderr"
      failed = 1
    }
  }
  printf "comments: %d files, %d headers, %d marks, %d echoes, %d required, %d interceptor lines, %d comments emptied\n",
         file, headers, marks, echoes, required, interceptors, emptied > "/dev/stderr"
  exit failed
}
