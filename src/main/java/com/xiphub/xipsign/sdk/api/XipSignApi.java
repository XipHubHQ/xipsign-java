/*
 * XipSign API
 *
 * The version of the OpenAPI document: 2026-09-26
 */

package com.xiphub.xipsign.sdk.api;

import com.xiphub.xipsign.sdk.ApiClient;
import com.xiphub.xipsign.sdk.ApiException;
import com.xiphub.xipsign.sdk.ApiResponse;
import com.xiphub.xipsign.sdk.Configuration;
import com.xiphub.xipsign.sdk.Pair;

import com.xiphub.xipsign.sdk.model.ApiError;
import com.xiphub.xipsign.sdk.model.ConvertDocument;
import com.xiphub.xipsign.sdk.model.ConvertedDocument;
import com.xiphub.xipsign.sdk.model.CreateDraft;
import com.xiphub.xipsign.sdk.model.CreateEnvelope;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeFromTemplate;
import com.xiphub.xipsign.sdk.model.CreateSigningSession;
import com.xiphub.xipsign.sdk.model.DraftCreated;
import com.xiphub.xipsign.sdk.model.Envelope;
import com.xiphub.xipsign.sdk.model.EnvelopeCreated;
import com.xiphub.xipsign.sdk.model.EnvelopePage;
import com.xiphub.xipsign.sdk.model.EnvelopeVoided;
import com.xiphub.xipsign.sdk.model.SealedCopyDownload;
import com.xiphub.xipsign.sdk.model.SearchEnvelopes;
import com.xiphub.xipsign.sdk.model.SigningSession;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.http.HttpRequest;
import java.nio.channels.Channels;
import java.nio.channels.Pipe;
import java.nio.charset.StandardCharsets;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import java.util.ArrayList;
import java.util.StringJoiner;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Locale;
import java.util.function.Consumer;

public class XipSignApi {
  /**
   * Utility class for extending HttpRequest.Builder functionality.
   */
  private static class HttpRequestBuilderExtensions {
    /**
     * Adds additional headers to the provided HttpRequest.Builder. Useful for adding method/endpoint specific headers.
     *
     * @param builder the HttpRequest.Builder to which headers will be added
     * @param headers a map of header names and values to add; may be null
     * @return the same HttpRequest.Builder instance with the additional headers set
     */
    static HttpRequest.Builder withAdditionalHeaders(HttpRequest.Builder builder, Map<String, String> headers) {
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builder.header(entry.getKey(), entry.getValue());
            }
        }
        return builder;
    }
  }
  private final HttpClient memberVarHttpClient;
  private final ObjectMapper memberVarObjectMapper;
  private final String memberVarBaseUri;
  private final Consumer<HttpRequest.Builder> memberVarInterceptor;
  private final Duration memberVarReadTimeout;
  private final Consumer<HttpResponse<InputStream>> memberVarResponseInterceptor;
  private final Consumer<HttpResponse<String>> memberVarAsyncResponseInterceptor;

  public XipSignApi() {
    this(Configuration.getDefaultApiClient());
  }

  public XipSignApi(ApiClient apiClient) {
    memberVarHttpClient = apiClient.getHttpClient();
    memberVarObjectMapper = apiClient.getObjectMapper();
    memberVarBaseUri = apiClient.getBaseUri();
    memberVarInterceptor = apiClient.getRequestInterceptor();
    memberVarReadTimeout = apiClient.getReadTimeout();
    memberVarResponseInterceptor = apiClient.getResponseInterceptor();
    memberVarAsyncResponseInterceptor = apiClient.getAsyncResponseInterceptor();
  }


  protected ApiException getApiException(String operationId, HttpResponse<InputStream> response) throws IOException {
    String body =
        response.body() == null
            ? null
            : new String(response.body().readAllBytes(), StandardCharsets.UTF_8);
    if (!refusal(body)) {
      return new ApiException(response.statusCode(), "The answer couldn't be read.");
    }
    String message = operationId + " call failed with: " + response.statusCode();
    return new ApiException(response.statusCode(), message, response.headers(), body);
  }

  // Whether an answer is a refusal of the API: read as the document gives one, each member of its
  // type, as XipSign.refusal reads it, with its code, message and request id there.
  private boolean refusal(String body) {
    com.xiphub.xipsign.sdk.model.ApiError read;
    try {
      read = memberVarObjectMapper.readValue(body, com.xiphub.xipsign.sdk.model.ApiError.class);
    } catch (IOException | RuntimeException unread) {
      return false;
    }
    return read != null
        && read.getError() != null
        && read.getError().getCode() != null
        && read.getError().getMessage() != null
        && read.getError().getRequestId() != null;
  }

  /**
   * Download file from the given response.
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
      java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("filename=['\"]?([^'\"\\s]+)['\"]?");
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
  }

  /**
   * Convert a document to a PDF
   * Turns a file into a PDF and answers it as an envelope's document, to send as documents[0] of the create request. The name's extension says the format, one of .doc .docx .docm .dot .dotx .dotm .rtf .txt .htm .html .wpd .xls .xlsx .xlsm .csv .ppt .pptx .pptm .pps .ppsx .pot .potx .jpg .jpeg .png .gif .bmp .tif .tiff, and the bytes must be of that kind. The file and the PDF are each at most 25 MiB, which the request and the answer hold as base64. The answer's name is the file's with .pdf in place of its extension. A request sent again converts again. The envelope's document is XipSign's copy of this PDF: place the fields by position on its pages.
   */
  public ConvertedDocument convertDocument(APIConvertDocumentRequest apiRequest) throws ApiException {
    return convertDocument(apiRequest, null);
  }

  /**
   * Convert a document to a PDF
   * Turns a file into a PDF and answers it as an envelope's document, to send as documents[0] of the create request. The name's extension says the format, one of .doc .docx .docm .dot .dotx .dotm .rtf .txt .htm .html .wpd .xls .xlsx .xlsm .csv .ppt .pptx .pptm .pps .ppsx .pot .potx .jpg .jpeg .png .gif .bmp .tif .tiff, and the bytes must be of that kind. The file and the PDF are each at most 25 MiB, which the request and the answer hold as base64. The answer's name is the file's with .pdf in place of its extension. A request sent again converts again. The envelope's document is XipSign's copy of this PDF: place the fields by position on its pages.
   * @param headers Optional headers to include in the request
   */
  public ConvertedDocument convertDocument(APIConvertDocumentRequest apiRequest, Map<String, String> headers) throws ApiException {
    @jakarta.annotation.Nonnull
    ConvertDocument convertDocument = apiRequest.convertDocument();
    return convertDocument(convertDocument, headers);
  }

  /**
   * Convert a document to a PDF
   * Turns a file into a PDF and answers it as an envelope's document, to send as documents[0] of the create request. The name's extension says the format, one of .doc .docx .docm .dot .dotx .dotm .rtf .txt .htm .html .wpd .xls .xlsx .xlsm .csv .ppt .pptx .pptm .pps .ppsx .pot .potx .jpg .jpeg .png .gif .bmp .tif .tiff, and the bytes must be of that kind. The file and the PDF are each at most 25 MiB, which the request and the answer hold as base64. The answer's name is the file's with .pdf in place of its extension. A request sent again converts again. The envelope's document is XipSign's copy of this PDF: place the fields by position on its pages.
   */
  public ApiResponse<ConvertedDocument> convertDocumentWithHttpInfo(APIConvertDocumentRequest apiRequest) throws ApiException {
    return convertDocumentWithHttpInfo(apiRequest, null);
  }

  /**
   * Convert a document to a PDF
   * Turns a file into a PDF and answers it as an envelope's document, to send as documents[0] of the create request. The name's extension says the format, one of .doc .docx .docm .dot .dotx .dotm .rtf .txt .htm .html .wpd .xls .xlsx .xlsm .csv .ppt .pptx .pptm .pps .ppsx .pot .potx .jpg .jpeg .png .gif .bmp .tif .tiff, and the bytes must be of that kind. The file and the PDF are each at most 25 MiB, which the request and the answer hold as base64. The answer's name is the file's with .pdf in place of its extension. A request sent again converts again. The envelope's document is XipSign's copy of this PDF: place the fields by position on its pages.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<ConvertedDocument> convertDocumentWithHttpInfo(APIConvertDocumentRequest apiRequest, Map<String, String> headers) throws ApiException {
    ConvertDocument convertDocument = apiRequest.convertDocument();
    return convertDocumentWithHttpInfo(convertDocument, headers);
  }

  /**
   * Convert a document to a PDF
   * Turns a file into a PDF and answers it as an envelope's document, to send as documents[0] of the create request. The name's extension says the format, one of .doc .docx .docm .dot .dotx .dotm .rtf .txt .htm .html .wpd .xls .xlsx .xlsm .csv .ppt .pptx .pptm .pps .ppsx .pot .potx .jpg .jpeg .png .gif .bmp .tif .tiff, and the bytes must be of that kind. The file and the PDF are each at most 25 MiB, which the request and the answer hold as base64. The answer's name is the file's with .pdf in place of its extension. A request sent again converts again. The envelope's document is XipSign's copy of this PDF: place the fields by position on its pages.
   */
  public ConvertedDocument convertDocument(@jakarta.annotation.Nonnull ConvertDocument convertDocument) throws ApiException {
    return convertDocument(convertDocument, null);
  }

  /**
   * Convert a document to a PDF
   * Turns a file into a PDF and answers it as an envelope's document, to send as documents[0] of the create request. The name's extension says the format, one of .doc .docx .docm .dot .dotx .dotm .rtf .txt .htm .html .wpd .xls .xlsx .xlsm .csv .ppt .pptx .pptm .pps .ppsx .pot .potx .jpg .jpeg .png .gif .bmp .tif .tiff, and the bytes must be of that kind. The file and the PDF are each at most 25 MiB, which the request and the answer hold as base64. The answer's name is the file's with .pdf in place of its extension. A request sent again converts again. The envelope's document is XipSign's copy of this PDF: place the fields by position on its pages.
   * @param headers Optional headers to include in the request
   */
  public ConvertedDocument convertDocument(@jakarta.annotation.Nonnull ConvertDocument convertDocument, Map<String, String> headers) throws ApiException {
    ApiResponse<ConvertedDocument> localVarResponse = convertDocumentWithHttpInfo(convertDocument, headers);
    return localVarResponse.getData();
  }

  /**
   * Convert a document to a PDF
   * Turns a file into a PDF and answers it as an envelope's document, to send as documents[0] of the create request. The name's extension says the format, one of .doc .docx .docm .dot .dotx .dotm .rtf .txt .htm .html .wpd .xls .xlsx .xlsm .csv .ppt .pptx .pptm .pps .ppsx .pot .potx .jpg .jpeg .png .gif .bmp .tif .tiff, and the bytes must be of that kind. The file and the PDF are each at most 25 MiB, which the request and the answer hold as base64. The answer's name is the file's with .pdf in place of its extension. A request sent again converts again. The envelope's document is XipSign's copy of this PDF: place the fields by position on its pages.
   */
  public ApiResponse<ConvertedDocument> convertDocumentWithHttpInfo(@jakarta.annotation.Nonnull ConvertDocument convertDocument) throws ApiException {
    return convertDocumentWithHttpInfo(convertDocument, null);
  }

  /**
   * Convert a document to a PDF
   * Turns a file into a PDF and answers it as an envelope's document, to send as documents[0] of the create request. The name's extension says the format, one of .doc .docx .docm .dot .dotx .dotm .rtf .txt .htm .html .wpd .xls .xlsx .xlsm .csv .ppt .pptx .pptm .pps .ppsx .pot .potx .jpg .jpeg .png .gif .bmp .tif .tiff, and the bytes must be of that kind. The file and the PDF are each at most 25 MiB, which the request and the answer hold as base64. The answer's name is the file's with .pdf in place of its extension. A request sent again converts again. The envelope's document is XipSign's copy of this PDF: place the fields by position on its pages.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<ConvertedDocument> convertDocumentWithHttpInfo(@jakarta.annotation.Nonnull ConvertDocument convertDocument, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = convertDocumentRequestBuilder(convertDocument, headers);
    try {
      HttpResponse<InputStream> localVarResponse =
          WholeCall.send(memberVarHttpClient, localVarRequestBuilder.build());
      if (memberVarResponseInterceptor != null) {
        memberVarResponseInterceptor.accept(localVarResponse);
      }
      try {
        if (localVarResponse.statusCode()/ 100 != 2) {
          throw getApiException("convertDocument", localVarResponse);
        }
        if (localVarResponse.body() == null) {
          return new ApiResponse<ConvertedDocument>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody =
            new String(localVarResponse.body().readAllBytes(), StandardCharsets.UTF_8);
        ConvertedDocument responseValue = null;
        try {
          responseValue = memberVarObjectMapper.readValue(responseBody, new TypeReference<ConvertedDocument>() {});
        } catch (IOException | RuntimeException unread) {
          // Nothing of the reader's error is kept: it may quote the answer.
        }
        if (responseValue == null) {
          throw new ApiException(
              localVarResponse.statusCode(), "The answer couldn't be read.");
        }
        
        localVarResponse.body().close();

        return new ApiResponse<ConvertedDocument>(
            localVarResponse.statusCode(),
            localVarResponse.headers().map(),
            responseValue
        );
      } finally {
      }
    } catch (IOException e) {
      throw new ApiException(e);
    }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ApiException(e);
    }
  }

  private HttpRequest.Builder convertDocumentRequestBuilder(@jakarta.annotation.Nonnull ConvertDocument convertDocument, Map<String, String> headers) throws ApiException {

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/document-conversions";

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    localVarRequestBuilder.header("Content-Type", "application/json");
    localVarRequestBuilder.header("Accept", "application/json");

    try {
      byte[] localVarPostBody = memberVarObjectMapper.writeValueAsBytes(convertDocument);
      localVarRequestBuilder.method("POST", HttpRequest.BodyPublishers.ofByteArray(localVarPostBody));
    } catch (IOException e) {
      throw new ApiException(e);
    }
    if (memberVarReadTimeout != null) {
      localVarRequestBuilder.timeout(memberVarReadTimeout);
    }
    // Add custom headers if provided
    localVarRequestBuilder = HttpRequestBuilderExtensions.withAdditionalHeaders(localVarRequestBuilder, headers);
    if (memberVarInterceptor != null) {
      memberVarInterceptor.accept(localVarRequestBuilder);
    }
    return localVarRequestBuilder;
  }


  public static final class APIConvertDocumentRequest {
    @jakarta.annotation.Nonnull
    private ConvertDocument convertDocument; //  (required)

    private APIConvertDocumentRequest(Builder builder) {
      this.convertDocument = builder.convertDocument;
    }
    @jakarta.annotation.Nonnull
    public ConvertDocument convertDocument() {
      return convertDocument;
    }
    public static Builder newBuilder() {
      return new Builder();
    }

    public static class Builder {
      private ConvertDocument convertDocument;

      public Builder convertDocument(@jakarta.annotation.Nonnull ConvertDocument convertDocument) {
        this.convertDocument = convertDocument;
        return this;
      }
      public APIConvertDocumentRequest build() {
        return new APIConvertDocumentRequest(this);
      }
    }
  }

  /**
   * Create a draft
   * Reads each document from its url once and keeps it: an https link on a public host, answering 200 with a PDF of at most 25 MiB whose SHA-256 is sha256. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. Send the person to prepare_url, which opens the draft in the web app for sender_email, signed in and a member of the key's org: the first time before expires_at, and for that person alone after. The envelope they send has the draft's id and the key's mode, so getEnvelope and getSealedCopy read it and the org's webhooks of that mode are told of it. An org's drafts are limited: past the limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, prepare_url null.
   */
  public DraftCreated createDraft(APICreateDraftRequest apiRequest) throws ApiException {
    return createDraft(apiRequest, null);
  }

  /**
   * Create a draft
   * Reads each document from its url once and keeps it: an https link on a public host, answering 200 with a PDF of at most 25 MiB whose SHA-256 is sha256. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. Send the person to prepare_url, which opens the draft in the web app for sender_email, signed in and a member of the key's org: the first time before expires_at, and for that person alone after. The envelope they send has the draft's id and the key's mode, so getEnvelope and getSealedCopy read it and the org's webhooks of that mode are told of it. An org's drafts are limited: past the limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, prepare_url null.
   * @param headers Optional headers to include in the request
   */
  public DraftCreated createDraft(APICreateDraftRequest apiRequest, Map<String, String> headers) throws ApiException {
    @jakarta.annotation.Nonnull
    String idempotencyKey = apiRequest.idempotencyKey();
    @jakarta.annotation.Nonnull
    CreateDraft createDraft = apiRequest.createDraft();
    return createDraft(idempotencyKey, createDraft, headers);
  }

  /**
   * Create a draft
   * Reads each document from its url once and keeps it: an https link on a public host, answering 200 with a PDF of at most 25 MiB whose SHA-256 is sha256. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. Send the person to prepare_url, which opens the draft in the web app for sender_email, signed in and a member of the key's org: the first time before expires_at, and for that person alone after. The envelope they send has the draft's id and the key's mode, so getEnvelope and getSealedCopy read it and the org's webhooks of that mode are told of it. An org's drafts are limited: past the limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, prepare_url null.
   */
  public ApiResponse<DraftCreated> createDraftWithHttpInfo(APICreateDraftRequest apiRequest) throws ApiException {
    return createDraftWithHttpInfo(apiRequest, null);
  }

  /**
   * Create a draft
   * Reads each document from its url once and keeps it: an https link on a public host, answering 200 with a PDF of at most 25 MiB whose SHA-256 is sha256. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. Send the person to prepare_url, which opens the draft in the web app for sender_email, signed in and a member of the key's org: the first time before expires_at, and for that person alone after. The envelope they send has the draft's id and the key's mode, so getEnvelope and getSealedCopy read it and the org's webhooks of that mode are told of it. An org's drafts are limited: past the limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, prepare_url null.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<DraftCreated> createDraftWithHttpInfo(APICreateDraftRequest apiRequest, Map<String, String> headers) throws ApiException {
    String idempotencyKey = apiRequest.idempotencyKey();
    CreateDraft createDraft = apiRequest.createDraft();
    return createDraftWithHttpInfo(idempotencyKey, createDraft, headers);
  }

  /**
   * Create a draft
   * Reads each document from its url once and keeps it: an https link on a public host, answering 200 with a PDF of at most 25 MiB whose SHA-256 is sha256. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. Send the person to prepare_url, which opens the draft in the web app for sender_email, signed in and a member of the key's org: the first time before expires_at, and for that person alone after. The envelope they send has the draft's id and the key's mode, so getEnvelope and getSealedCopy read it and the org's webhooks of that mode are told of it. An org's drafts are limited: past the limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, prepare_url null.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   */
  public DraftCreated createDraft(@jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateDraft createDraft) throws ApiException {
    return createDraft(idempotencyKey, createDraft, null);
  }

  /**
   * Create a draft
   * Reads each document from its url once and keeps it: an https link on a public host, answering 200 with a PDF of at most 25 MiB whose SHA-256 is sha256. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. Send the person to prepare_url, which opens the draft in the web app for sender_email, signed in and a member of the key's org: the first time before expires_at, and for that person alone after. The envelope they send has the draft's id and the key's mode, so getEnvelope and getSealedCopy read it and the org's webhooks of that mode are told of it. An org's drafts are limited: past the limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, prepare_url null.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   * @param headers Optional headers to include in the request
   */
  public DraftCreated createDraft(@jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateDraft createDraft, Map<String, String> headers) throws ApiException {
    ApiResponse<DraftCreated> localVarResponse = createDraftWithHttpInfo(idempotencyKey, createDraft, headers);
    return localVarResponse.getData();
  }

  /**
   * Create a draft
   * Reads each document from its url once and keeps it: an https link on a public host, answering 200 with a PDF of at most 25 MiB whose SHA-256 is sha256. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. Send the person to prepare_url, which opens the draft in the web app for sender_email, signed in and a member of the key's org: the first time before expires_at, and for that person alone after. The envelope they send has the draft's id and the key's mode, so getEnvelope and getSealedCopy read it and the org's webhooks of that mode are told of it. An org's drafts are limited: past the limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, prepare_url null.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   */
  public ApiResponse<DraftCreated> createDraftWithHttpInfo(@jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateDraft createDraft) throws ApiException {
    return createDraftWithHttpInfo(idempotencyKey, createDraft, null);
  }

  /**
   * Create a draft
   * Reads each document from its url once and keeps it: an https link on a public host, answering 200 with a PDF of at most 25 MiB whose SHA-256 is sha256. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. Send the person to prepare_url, which opens the draft in the web app for sender_email, signed in and a member of the key's org: the first time before expires_at, and for that person alone after. The envelope they send has the draft's id and the key's mode, so getEnvelope and getSealedCopy read it and the org's webhooks of that mode are told of it. An org's drafts are limited: past the limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, prepare_url null.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<DraftCreated> createDraftWithHttpInfo(@jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateDraft createDraft, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = createDraftRequestBuilder(idempotencyKey, createDraft, headers);
    try {
      HttpResponse<InputStream> localVarResponse =
          WholeCall.send(memberVarHttpClient, localVarRequestBuilder.build());
      if (memberVarResponseInterceptor != null) {
        memberVarResponseInterceptor.accept(localVarResponse);
      }
      try {
        if (localVarResponse.statusCode()/ 100 != 2) {
          throw getApiException("createDraft", localVarResponse);
        }
        if (localVarResponse.body() == null) {
          return new ApiResponse<DraftCreated>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody =
            new String(localVarResponse.body().readAllBytes(), StandardCharsets.UTF_8);
        DraftCreated responseValue = null;
        try {
          responseValue = memberVarObjectMapper.readValue(responseBody, new TypeReference<DraftCreated>() {});
        } catch (IOException | RuntimeException unread) {
          // Nothing of the reader's error is kept: it may quote the answer.
        }
        if (responseValue == null) {
          throw new ApiException(
              localVarResponse.statusCode(), "The answer couldn't be read.");
        }
        
        localVarResponse.body().close();

        return new ApiResponse<DraftCreated>(
            localVarResponse.statusCode(),
            localVarResponse.headers().map(),
            responseValue
        );
      } finally {
      }
    } catch (IOException e) {
      throw new ApiException(e);
    }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ApiException(e);
    }
  }

  private HttpRequest.Builder createDraftRequestBuilder(@jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateDraft createDraft, Map<String, String> headers) throws ApiException {

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/drafts";

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    if (idempotencyKey != null) {
      localVarRequestBuilder.header("Idempotency-Key", idempotencyKey.toString());
    }
    localVarRequestBuilder.header("Content-Type", "application/json");
    localVarRequestBuilder.header("Accept", "application/json");

    try {
      byte[] localVarPostBody = memberVarObjectMapper.writeValueAsBytes(createDraft);
      localVarRequestBuilder.method("POST", HttpRequest.BodyPublishers.ofByteArray(localVarPostBody));
    } catch (IOException e) {
      throw new ApiException(e);
    }
    if (memberVarReadTimeout != null) {
      localVarRequestBuilder.timeout(memberVarReadTimeout);
    }
    // Add custom headers if provided
    localVarRequestBuilder = HttpRequestBuilderExtensions.withAdditionalHeaders(localVarRequestBuilder, headers);
    if (memberVarInterceptor != null) {
      memberVarInterceptor.accept(localVarRequestBuilder);
    }
    return localVarRequestBuilder;
  }


  public static final class APICreateDraftRequest {
    @jakarta.annotation.Nonnull
    private String idempotencyKey; // A key you make for this request, at most 255 characters. (required)
    @jakarta.annotation.Nonnull
    private CreateDraft createDraft; //  (required)

    private APICreateDraftRequest(Builder builder) {
      this.idempotencyKey = builder.idempotencyKey;
      this.createDraft = builder.createDraft;
    }
    @jakarta.annotation.Nonnull
    public String idempotencyKey() {
      return idempotencyKey;
    }
    @jakarta.annotation.Nonnull
    public CreateDraft createDraft() {
      return createDraft;
    }
    public static Builder newBuilder() {
      return new Builder();
    }

    public static class Builder {
      private String idempotencyKey;
      private CreateDraft createDraft;

      public Builder idempotencyKey(@jakarta.annotation.Nonnull String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
        return this;
      }
      public Builder createDraft(@jakarta.annotation.Nonnull CreateDraft createDraft) {
        this.createDraft = createDraft;
        return this;
      }
      public APICreateDraftRequest build() {
        return new APICreateDraftRequest(this);
      }
    }
  }

  /**
   * Create an envelope
   * The document is at most 25 MiB, which the request holds as base64. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   */
  public EnvelopeCreated createEnvelope(APICreateEnvelopeRequest apiRequest) throws ApiException {
    return createEnvelope(apiRequest, null);
  }

  /**
   * Create an envelope
   * The document is at most 25 MiB, which the request holds as base64. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param headers Optional headers to include in the request
   */
  public EnvelopeCreated createEnvelope(APICreateEnvelopeRequest apiRequest, Map<String, String> headers) throws ApiException {
    @jakarta.annotation.Nonnull
    String idempotencyKey = apiRequest.idempotencyKey();
    @jakarta.annotation.Nonnull
    CreateEnvelope createEnvelope = apiRequest.createEnvelope();
    return createEnvelope(idempotencyKey, createEnvelope, headers);
  }

  /**
   * Create an envelope
   * The document is at most 25 MiB, which the request holds as base64. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   */
  public ApiResponse<EnvelopeCreated> createEnvelopeWithHttpInfo(APICreateEnvelopeRequest apiRequest) throws ApiException {
    return createEnvelopeWithHttpInfo(apiRequest, null);
  }

  /**
   * Create an envelope
   * The document is at most 25 MiB, which the request holds as base64. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<EnvelopeCreated> createEnvelopeWithHttpInfo(APICreateEnvelopeRequest apiRequest, Map<String, String> headers) throws ApiException {
    String idempotencyKey = apiRequest.idempotencyKey();
    CreateEnvelope createEnvelope = apiRequest.createEnvelope();
    return createEnvelopeWithHttpInfo(idempotencyKey, createEnvelope, headers);
  }

  /**
   * Create an envelope
   * The document is at most 25 MiB, which the request holds as base64. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   */
  public EnvelopeCreated createEnvelope(@jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateEnvelope createEnvelope) throws ApiException {
    return createEnvelope(idempotencyKey, createEnvelope, null);
  }

  /**
   * Create an envelope
   * The document is at most 25 MiB, which the request holds as base64. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   * @param headers Optional headers to include in the request
   */
  public EnvelopeCreated createEnvelope(@jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateEnvelope createEnvelope, Map<String, String> headers) throws ApiException {
    ApiResponse<EnvelopeCreated> localVarResponse = createEnvelopeWithHttpInfo(idempotencyKey, createEnvelope, headers);
    return localVarResponse.getData();
  }

  /**
   * Create an envelope
   * The document is at most 25 MiB, which the request holds as base64. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   */
  public ApiResponse<EnvelopeCreated> createEnvelopeWithHttpInfo(@jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateEnvelope createEnvelope) throws ApiException {
    return createEnvelopeWithHttpInfo(idempotencyKey, createEnvelope, null);
  }

  /**
   * Create an envelope
   * The document is at most 25 MiB, which the request holds as base64. XipSign keeps its own copy of the document, which the signer is shown and which is sealed: the envelope's documents give that copy's size_bytes and sha256. A document is at most 2000 pages. One XipSign does not take answers invalid_request, whose details give its place as document and a reason: unreadable, signed, too_many_pages. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<EnvelopeCreated> createEnvelopeWithHttpInfo(@jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateEnvelope createEnvelope, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = createEnvelopeRequestBuilder(idempotencyKey, createEnvelope, headers);
    try {
      HttpResponse<InputStream> localVarResponse =
          WholeCall.send(memberVarHttpClient, localVarRequestBuilder.build());
      if (memberVarResponseInterceptor != null) {
        memberVarResponseInterceptor.accept(localVarResponse);
      }
      try {
        if (localVarResponse.statusCode()/ 100 != 2) {
          throw getApiException("createEnvelope", localVarResponse);
        }
        if (localVarResponse.body() == null) {
          return new ApiResponse<EnvelopeCreated>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody =
            new String(localVarResponse.body().readAllBytes(), StandardCharsets.UTF_8);
        EnvelopeCreated responseValue = null;
        try {
          responseValue = memberVarObjectMapper.readValue(responseBody, new TypeReference<EnvelopeCreated>() {});
        } catch (IOException | RuntimeException unread) {
          // Nothing of the reader's error is kept: it may quote the answer.
        }
        if (responseValue == null) {
          throw new ApiException(
              localVarResponse.statusCode(), "The answer couldn't be read.");
        }
        
        localVarResponse.body().close();

        return new ApiResponse<EnvelopeCreated>(
            localVarResponse.statusCode(),
            localVarResponse.headers().map(),
            responseValue
        );
      } finally {
      }
    } catch (IOException e) {
      throw new ApiException(e);
    }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ApiException(e);
    }
  }

  private HttpRequest.Builder createEnvelopeRequestBuilder(@jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateEnvelope createEnvelope, Map<String, String> headers) throws ApiException {

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/envelopes";

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    if (idempotencyKey != null) {
      localVarRequestBuilder.header("Idempotency-Key", idempotencyKey.toString());
    }
    localVarRequestBuilder.header("Content-Type", "application/json");
    localVarRequestBuilder.header("Accept", "application/json");

    try {
      byte[] localVarPostBody = memberVarObjectMapper.writeValueAsBytes(createEnvelope);
      localVarRequestBuilder.method("POST", HttpRequest.BodyPublishers.ofByteArray(localVarPostBody));
    } catch (IOException e) {
      throw new ApiException(e);
    }
    if (memberVarReadTimeout != null) {
      localVarRequestBuilder.timeout(memberVarReadTimeout);
    }
    // Add custom headers if provided
    localVarRequestBuilder = HttpRequestBuilderExtensions.withAdditionalHeaders(localVarRequestBuilder, headers);
    if (memberVarInterceptor != null) {
      memberVarInterceptor.accept(localVarRequestBuilder);
    }
    return localVarRequestBuilder;
  }


  public static final class APICreateEnvelopeRequest {
    @jakarta.annotation.Nonnull
    private String idempotencyKey; // A key you make for this request, at most 255 characters. (required)
    @jakarta.annotation.Nonnull
    private CreateEnvelope createEnvelope; //  (required)

    private APICreateEnvelopeRequest(Builder builder) {
      this.idempotencyKey = builder.idempotencyKey;
      this.createEnvelope = builder.createEnvelope;
    }
    @jakarta.annotation.Nonnull
    public String idempotencyKey() {
      return idempotencyKey;
    }
    @jakarta.annotation.Nonnull
    public CreateEnvelope createEnvelope() {
      return createEnvelope;
    }
    public static Builder newBuilder() {
      return new Builder();
    }

    public static class Builder {
      private String idempotencyKey;
      private CreateEnvelope createEnvelope;

      public Builder idempotencyKey(@jakarta.annotation.Nonnull String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
        return this;
      }
      public Builder createEnvelope(@jakarta.annotation.Nonnull CreateEnvelope createEnvelope) {
        this.createEnvelope = createEnvelope;
        return this;
      }
      public APICreateEnvelopeRequest build() {
        return new APICreateEnvelopeRequest(this);
      }
    }
  }

  /**
   * Create an envelope from a template
   * Creates an envelope from a template of the key's org, with the template's document, fields and signing order. recipients holds one person for each of the template's roles, in the template's order, and each signs or gets a copy as the role in their place does. Any other template answers not_found. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   */
  public EnvelopeCreated createEnvelopeFromTemplate(APICreateEnvelopeFromTemplateRequest apiRequest) throws ApiException {
    return createEnvelopeFromTemplate(apiRequest, null);
  }

  /**
   * Create an envelope from a template
   * Creates an envelope from a template of the key's org, with the template's document, fields and signing order. recipients holds one person for each of the template's roles, in the template's order, and each signs or gets a copy as the role in their place does. Any other template answers not_found. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param headers Optional headers to include in the request
   */
  public EnvelopeCreated createEnvelopeFromTemplate(APICreateEnvelopeFromTemplateRequest apiRequest, Map<String, String> headers) throws ApiException {
    @jakarta.annotation.Nonnull
    String id = apiRequest.id();
    @jakarta.annotation.Nonnull
    String idempotencyKey = apiRequest.idempotencyKey();
    @jakarta.annotation.Nonnull
    CreateEnvelopeFromTemplate createEnvelopeFromTemplate = apiRequest.createEnvelopeFromTemplate();
    return createEnvelopeFromTemplate(id, idempotencyKey, createEnvelopeFromTemplate, headers);
  }

  /**
   * Create an envelope from a template
   * Creates an envelope from a template of the key's org, with the template's document, fields and signing order. recipients holds one person for each of the template's roles, in the template's order, and each signs or gets a copy as the role in their place does. Any other template answers not_found. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   */
  public ApiResponse<EnvelopeCreated> createEnvelopeFromTemplateWithHttpInfo(APICreateEnvelopeFromTemplateRequest apiRequest) throws ApiException {
    return createEnvelopeFromTemplateWithHttpInfo(apiRequest, null);
  }

  /**
   * Create an envelope from a template
   * Creates an envelope from a template of the key's org, with the template's document, fields and signing order. recipients holds one person for each of the template's roles, in the template's order, and each signs or gets a copy as the role in their place does. Any other template answers not_found. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<EnvelopeCreated> createEnvelopeFromTemplateWithHttpInfo(APICreateEnvelopeFromTemplateRequest apiRequest, Map<String, String> headers) throws ApiException {
    String id = apiRequest.id();
    String idempotencyKey = apiRequest.idempotencyKey();
    CreateEnvelopeFromTemplate createEnvelopeFromTemplate = apiRequest.createEnvelopeFromTemplate();
    return createEnvelopeFromTemplateWithHttpInfo(id, idempotencyKey, createEnvelopeFromTemplate, headers);
  }

  /**
   * Create an envelope from a template
   * Creates an envelope from a template of the key's org, with the template's document, fields and signing order. recipients holds one person for each of the template's roles, in the template's order, and each signs or gets a copy as the role in their place does. Any other template answers not_found. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   */
  public EnvelopeCreated createEnvelopeFromTemplate(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateEnvelopeFromTemplate createEnvelopeFromTemplate) throws ApiException {
    return createEnvelopeFromTemplate(id, idempotencyKey, createEnvelopeFromTemplate, null);
  }

  /**
   * Create an envelope from a template
   * Creates an envelope from a template of the key's org, with the template's document, fields and signing order. recipients holds one person for each of the template's roles, in the template's order, and each signs or gets a copy as the role in their place does. Any other template answers not_found. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   * @param headers Optional headers to include in the request
   */
  public EnvelopeCreated createEnvelopeFromTemplate(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateEnvelopeFromTemplate createEnvelopeFromTemplate, Map<String, String> headers) throws ApiException {
    ApiResponse<EnvelopeCreated> localVarResponse = createEnvelopeFromTemplateWithHttpInfo(id, idempotencyKey, createEnvelopeFromTemplate, headers);
    return localVarResponse.getData();
  }

  /**
   * Create an envelope from a template
   * Creates an envelope from a template of the key's org, with the template's document, fields and signing order. recipients holds one person for each of the template's roles, in the template's order, and each signs or gets a copy as the role in their place does. Any other template answers not_found. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   */
  public ApiResponse<EnvelopeCreated> createEnvelopeFromTemplateWithHttpInfo(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateEnvelopeFromTemplate createEnvelopeFromTemplate) throws ApiException {
    return createEnvelopeFromTemplateWithHttpInfo(id, idempotencyKey, createEnvelopeFromTemplate, null);
  }

  /**
   * Create an envelope from a template
   * Creates an envelope from a template of the key's org, with the template's document, fields and signing order. recipients holds one person for each of the template's roles, in the template's order, and each signs or gets a copy as the role in their place does. Any other template answers not_found. An org's envelopes are limited, and so are those to one recipient's address: past a limit the answer is rate_limit_exceeded, with Retry-After. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<EnvelopeCreated> createEnvelopeFromTemplateWithHttpInfo(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateEnvelopeFromTemplate createEnvelopeFromTemplate, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = createEnvelopeFromTemplateRequestBuilder(id, idempotencyKey, createEnvelopeFromTemplate, headers);
    try {
      HttpResponse<InputStream> localVarResponse =
          WholeCall.send(memberVarHttpClient, localVarRequestBuilder.build());
      if (memberVarResponseInterceptor != null) {
        memberVarResponseInterceptor.accept(localVarResponse);
      }
      try {
        if (localVarResponse.statusCode()/ 100 != 2) {
          throw getApiException("createEnvelopeFromTemplate", localVarResponse);
        }
        if (localVarResponse.body() == null) {
          return new ApiResponse<EnvelopeCreated>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody =
            new String(localVarResponse.body().readAllBytes(), StandardCharsets.UTF_8);
        EnvelopeCreated responseValue = null;
        try {
          responseValue = memberVarObjectMapper.readValue(responseBody, new TypeReference<EnvelopeCreated>() {});
        } catch (IOException | RuntimeException unread) {
          // Nothing of the reader's error is kept: it may quote the answer.
        }
        if (responseValue == null) {
          throw new ApiException(
              localVarResponse.statusCode(), "The answer couldn't be read.");
        }
        
        localVarResponse.body().close();

        return new ApiResponse<EnvelopeCreated>(
            localVarResponse.statusCode(),
            localVarResponse.headers().map(),
            responseValue
        );
      } finally {
      }
    } catch (IOException e) {
      throw new ApiException(e);
    }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ApiException(e);
    }
  }

  private HttpRequest.Builder createEnvelopeFromTemplateRequestBuilder(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateEnvelopeFromTemplate createEnvelopeFromTemplate, Map<String, String> headers) throws ApiException {
    // An id that is empty, . or .., as the path would hold it, names another path.
    if (id == null || ApiClient.urlEncode(id).matches("\\.{0,2}")) {
      throw new IllegalArgumentException("createEnvelopeFromTemplate needs an id.");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/templates/{id}/envelopes"
        .replace("{id}", ApiClient.urlEncode(id.toString()));

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    if (idempotencyKey != null) {
      localVarRequestBuilder.header("Idempotency-Key", idempotencyKey.toString());
    }
    localVarRequestBuilder.header("Content-Type", "application/json");
    localVarRequestBuilder.header("Accept", "application/json");

    try {
      byte[] localVarPostBody = memberVarObjectMapper.writeValueAsBytes(createEnvelopeFromTemplate);
      localVarRequestBuilder.method("POST", HttpRequest.BodyPublishers.ofByteArray(localVarPostBody));
    } catch (IOException e) {
      throw new ApiException(e);
    }
    if (memberVarReadTimeout != null) {
      localVarRequestBuilder.timeout(memberVarReadTimeout);
    }
    // Add custom headers if provided
    localVarRequestBuilder = HttpRequestBuilderExtensions.withAdditionalHeaders(localVarRequestBuilder, headers);
    if (memberVarInterceptor != null) {
      memberVarInterceptor.accept(localVarRequestBuilder);
    }
    return localVarRequestBuilder;
  }


  public static final class APICreateEnvelopeFromTemplateRequest {
    @jakarta.annotation.Nonnull
    private String id; //  (required)
    @jakarta.annotation.Nonnull
    private String idempotencyKey; // A key you make for this request, at most 255 characters. (required)
    @jakarta.annotation.Nonnull
    private CreateEnvelopeFromTemplate createEnvelopeFromTemplate; //  (required)

    private APICreateEnvelopeFromTemplateRequest(Builder builder) {
      this.id = builder.id;
      this.idempotencyKey = builder.idempotencyKey;
      this.createEnvelopeFromTemplate = builder.createEnvelopeFromTemplate;
    }
    @jakarta.annotation.Nonnull
    public String id() {
      return id;
    }
    @jakarta.annotation.Nonnull
    public String idempotencyKey() {
      return idempotencyKey;
    }
    @jakarta.annotation.Nonnull
    public CreateEnvelopeFromTemplate createEnvelopeFromTemplate() {
      return createEnvelopeFromTemplate;
    }
    public static Builder newBuilder() {
      return new Builder();
    }

    public static class Builder {
      private String id;
      private String idempotencyKey;
      private CreateEnvelopeFromTemplate createEnvelopeFromTemplate;

      public Builder id(@jakarta.annotation.Nonnull String id) {
        this.id = id;
        return this;
      }
      public Builder idempotencyKey(@jakarta.annotation.Nonnull String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
        return this;
      }
      public Builder createEnvelopeFromTemplate(@jakarta.annotation.Nonnull CreateEnvelopeFromTemplate createEnvelopeFromTemplate) {
        this.createEnvelopeFromTemplate = createEnvelopeFromTemplate;
        return this;
      }
      public APICreateEnvelopeFromTemplateRequest build() {
        return new APICreateEnvelopeFromTemplateRequest(this);
      }
    }
  }

  /**
   * Create a signing session
   * Makes a session for a signer whose turn has come, in an envelope that is open, and answers with the embed_url to frame at origin: it opens once, until expires_at. At most 50 sessions are made for a signer in an envelope; past that, 409 conflict. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, embed_url null. At each end it shows, the frame posts {\"type\":\"xipsign.signing.ended\",\"session_id\",\"envelope_id\",\"outcome\"} to window.parent, targeted at origin, with outcome one of signed, declined, expired, closed, not_your_turn, code_locked, gone, envelope_id null on gone. Check the message's origin and its source frame, and take the signed webhook as the outcome: the message carries no proof.
   */
  public SigningSession createSigningSession(APICreateSigningSessionRequest apiRequest) throws ApiException {
    return createSigningSession(apiRequest, null);
  }

  /**
   * Create a signing session
   * Makes a session for a signer whose turn has come, in an envelope that is open, and answers with the embed_url to frame at origin: it opens once, until expires_at. At most 50 sessions are made for a signer in an envelope; past that, 409 conflict. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, embed_url null. At each end it shows, the frame posts {\"type\":\"xipsign.signing.ended\",\"session_id\",\"envelope_id\",\"outcome\"} to window.parent, targeted at origin, with outcome one of signed, declined, expired, closed, not_your_turn, code_locked, gone, envelope_id null on gone. Check the message's origin and its source frame, and take the signed webhook as the outcome: the message carries no proof.
   * @param headers Optional headers to include in the request
   */
  public SigningSession createSigningSession(APICreateSigningSessionRequest apiRequest, Map<String, String> headers) throws ApiException {
    @jakarta.annotation.Nonnull
    String id = apiRequest.id();
    @jakarta.annotation.Nonnull
    String idempotencyKey = apiRequest.idempotencyKey();
    @jakarta.annotation.Nonnull
    CreateSigningSession createSigningSession = apiRequest.createSigningSession();
    return createSigningSession(id, idempotencyKey, createSigningSession, headers);
  }

  /**
   * Create a signing session
   * Makes a session for a signer whose turn has come, in an envelope that is open, and answers with the embed_url to frame at origin: it opens once, until expires_at. At most 50 sessions are made for a signer in an envelope; past that, 409 conflict. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, embed_url null. At each end it shows, the frame posts {\"type\":\"xipsign.signing.ended\",\"session_id\",\"envelope_id\",\"outcome\"} to window.parent, targeted at origin, with outcome one of signed, declined, expired, closed, not_your_turn, code_locked, gone, envelope_id null on gone. Check the message's origin and its source frame, and take the signed webhook as the outcome: the message carries no proof.
   */
  public ApiResponse<SigningSession> createSigningSessionWithHttpInfo(APICreateSigningSessionRequest apiRequest) throws ApiException {
    return createSigningSessionWithHttpInfo(apiRequest, null);
  }

  /**
   * Create a signing session
   * Makes a session for a signer whose turn has come, in an envelope that is open, and answers with the embed_url to frame at origin: it opens once, until expires_at. At most 50 sessions are made for a signer in an envelope; past that, 409 conflict. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, embed_url null. At each end it shows, the frame posts {\"type\":\"xipsign.signing.ended\",\"session_id\",\"envelope_id\",\"outcome\"} to window.parent, targeted at origin, with outcome one of signed, declined, expired, closed, not_your_turn, code_locked, gone, envelope_id null on gone. Check the message's origin and its source frame, and take the signed webhook as the outcome: the message carries no proof.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<SigningSession> createSigningSessionWithHttpInfo(APICreateSigningSessionRequest apiRequest, Map<String, String> headers) throws ApiException {
    String id = apiRequest.id();
    String idempotencyKey = apiRequest.idempotencyKey();
    CreateSigningSession createSigningSession = apiRequest.createSigningSession();
    return createSigningSessionWithHttpInfo(id, idempotencyKey, createSigningSession, headers);
  }

  /**
   * Create a signing session
   * Makes a session for a signer whose turn has come, in an envelope that is open, and answers with the embed_url to frame at origin: it opens once, until expires_at. At most 50 sessions are made for a signer in an envelope; past that, 409 conflict. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, embed_url null. At each end it shows, the frame posts {\"type\":\"xipsign.signing.ended\",\"session_id\",\"envelope_id\",\"outcome\"} to window.parent, targeted at origin, with outcome one of signed, declined, expired, closed, not_your_turn, code_locked, gone, envelope_id null on gone. Check the message's origin and its source frame, and take the signed webhook as the outcome: the message carries no proof.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   */
  public SigningSession createSigningSession(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateSigningSession createSigningSession) throws ApiException {
    return createSigningSession(id, idempotencyKey, createSigningSession, null);
  }

  /**
   * Create a signing session
   * Makes a session for a signer whose turn has come, in an envelope that is open, and answers with the embed_url to frame at origin: it opens once, until expires_at. At most 50 sessions are made for a signer in an envelope; past that, 409 conflict. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, embed_url null. At each end it shows, the frame posts {\"type\":\"xipsign.signing.ended\",\"session_id\",\"envelope_id\",\"outcome\"} to window.parent, targeted at origin, with outcome one of signed, declined, expired, closed, not_your_turn, code_locked, gone, envelope_id null on gone. Check the message's origin and its source frame, and take the signed webhook as the outcome: the message carries no proof.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   * @param headers Optional headers to include in the request
   */
  public SigningSession createSigningSession(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateSigningSession createSigningSession, Map<String, String> headers) throws ApiException {
    ApiResponse<SigningSession> localVarResponse = createSigningSessionWithHttpInfo(id, idempotencyKey, createSigningSession, headers);
    return localVarResponse.getData();
  }

  /**
   * Create a signing session
   * Makes a session for a signer whose turn has come, in an envelope that is open, and answers with the embed_url to frame at origin: it opens once, until expires_at. At most 50 sessions are made for a signer in an envelope; past that, 409 conflict. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, embed_url null. At each end it shows, the frame posts {\"type\":\"xipsign.signing.ended\",\"session_id\",\"envelope_id\",\"outcome\"} to window.parent, targeted at origin, with outcome one of signed, declined, expired, closed, not_your_turn, code_locked, gone, envelope_id null on gone. Check the message's origin and its source frame, and take the signed webhook as the outcome: the message carries no proof.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   */
  public ApiResponse<SigningSession> createSigningSessionWithHttpInfo(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateSigningSession createSigningSession) throws ApiException {
    return createSigningSessionWithHttpInfo(id, idempotencyKey, createSigningSession, null);
  }

  /**
   * Create a signing session
   * Makes a session for a signer whose turn has come, in an envelope that is open, and answers with the embed_url to frame at origin: it opens once, until expires_at. At most 50 sessions are made for a signer in an envelope; past that, 409 conflict. A request sent again within 24 hours with the same Idempotency-Key and body is answered with the first response and its X-Request-Id, embed_url null. At each end it shows, the frame posts {\"type\":\"xipsign.signing.ended\",\"session_id\",\"envelope_id\",\"outcome\"} to window.parent, targeted at origin, with outcome one of signed, declined, expired, closed, not_your_turn, code_locked, gone, envelope_id null on gone. Check the message's origin and its source frame, and take the signed webhook as the outcome: the message carries no proof.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<SigningSession> createSigningSessionWithHttpInfo(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateSigningSession createSigningSession, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = createSigningSessionRequestBuilder(id, idempotencyKey, createSigningSession, headers);
    try {
      HttpResponse<InputStream> localVarResponse =
          WholeCall.send(memberVarHttpClient, localVarRequestBuilder.build());
      if (memberVarResponseInterceptor != null) {
        memberVarResponseInterceptor.accept(localVarResponse);
      }
      try {
        if (localVarResponse.statusCode()/ 100 != 2) {
          throw getApiException("createSigningSession", localVarResponse);
        }
        if (localVarResponse.body() == null) {
          return new ApiResponse<SigningSession>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody =
            new String(localVarResponse.body().readAllBytes(), StandardCharsets.UTF_8);
        SigningSession responseValue = null;
        try {
          responseValue = memberVarObjectMapper.readValue(responseBody, new TypeReference<SigningSession>() {});
        } catch (IOException | RuntimeException unread) {
          // Nothing of the reader's error is kept: it may quote the answer.
        }
        if (responseValue == null) {
          throw new ApiException(
              localVarResponse.statusCode(), "The answer couldn't be read.");
        }
        
        localVarResponse.body().close();

        return new ApiResponse<SigningSession>(
            localVarResponse.statusCode(),
            localVarResponse.headers().map(),
            responseValue
        );
      } finally {
      }
    } catch (IOException e) {
      throw new ApiException(e);
    }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ApiException(e);
    }
  }

  private HttpRequest.Builder createSigningSessionRequestBuilder(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, @jakarta.annotation.Nonnull CreateSigningSession createSigningSession, Map<String, String> headers) throws ApiException {
    // An id that is empty, . or .., as the path would hold it, names another path.
    if (id == null || ApiClient.urlEncode(id).matches("\\.{0,2}")) {
      throw new IllegalArgumentException("createSigningSession needs an id.");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/envelopes/{id}/signing-sessions"
        .replace("{id}", ApiClient.urlEncode(id.toString()));

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    if (idempotencyKey != null) {
      localVarRequestBuilder.header("Idempotency-Key", idempotencyKey.toString());
    }
    localVarRequestBuilder.header("Content-Type", "application/json");
    localVarRequestBuilder.header("Accept", "application/json");

    try {
      byte[] localVarPostBody = memberVarObjectMapper.writeValueAsBytes(createSigningSession);
      localVarRequestBuilder.method("POST", HttpRequest.BodyPublishers.ofByteArray(localVarPostBody));
    } catch (IOException e) {
      throw new ApiException(e);
    }
    if (memberVarReadTimeout != null) {
      localVarRequestBuilder.timeout(memberVarReadTimeout);
    }
    // Add custom headers if provided
    localVarRequestBuilder = HttpRequestBuilderExtensions.withAdditionalHeaders(localVarRequestBuilder, headers);
    if (memberVarInterceptor != null) {
      memberVarInterceptor.accept(localVarRequestBuilder);
    }
    return localVarRequestBuilder;
  }


  public static final class APICreateSigningSessionRequest {
    @jakarta.annotation.Nonnull
    private String id; //  (required)
    @jakarta.annotation.Nonnull
    private String idempotencyKey; // A key you make for this request, at most 255 characters. (required)
    @jakarta.annotation.Nonnull
    private CreateSigningSession createSigningSession; //  (required)

    private APICreateSigningSessionRequest(Builder builder) {
      this.id = builder.id;
      this.idempotencyKey = builder.idempotencyKey;
      this.createSigningSession = builder.createSigningSession;
    }
    @jakarta.annotation.Nonnull
    public String id() {
      return id;
    }
    @jakarta.annotation.Nonnull
    public String idempotencyKey() {
      return idempotencyKey;
    }
    @jakarta.annotation.Nonnull
    public CreateSigningSession createSigningSession() {
      return createSigningSession;
    }
    public static Builder newBuilder() {
      return new Builder();
    }

    public static class Builder {
      private String id;
      private String idempotencyKey;
      private CreateSigningSession createSigningSession;

      public Builder id(@jakarta.annotation.Nonnull String id) {
        this.id = id;
        return this;
      }
      public Builder idempotencyKey(@jakarta.annotation.Nonnull String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
        return this;
      }
      public Builder createSigningSession(@jakarta.annotation.Nonnull CreateSigningSession createSigningSession) {
        this.createSigningSession = createSigningSession;
        return this;
      }
      public APICreateSigningSessionRequest build() {
        return new APICreateSigningSessionRequest(this);
      }
    }
  }

  /**
   * Retrieve an envelope
   * Reads an envelope of the key's org and environment. Any other envelope answers not_found. An envelope every signer has signed is signed until its seal is made, and completed after. While it is signed, seal_failure holds the code and the time of the last try that did not finish, and is null before one fails and once it is completed; XipSign tries again. The codes: credential_unconfigured, no signing key is set for the environment of the envelope; signer_unavailable, the signing key did not answer; signer_certificate_invalid, the signing certificate cannot be used; timestamp_missing, no timestamp was given; timestamp_invalid, a timestamp given did not verify; signature_invalid, the signature did not verify; signature_too_large, the signature did not fit in the file; document_altered, the sealed file did not begin with the file sealed; document_unreadable, the document is not a readable PDF; document_missing, the stored document is missing or is not the one recorded; storage_unavailable, the document store did not answer; ledger_unverified, the envelope's record did not verify; fields_mismatch, a field's value is not the one the record holds; final_document_invalid, the final document cannot be drawn. Once it is completed, sealed_copy holds the size, the SHA-256 and the time of its sealed copy, and is null before.
   */
  public Envelope getEnvelope(APIGetEnvelopeRequest apiRequest) throws ApiException {
    return getEnvelope(apiRequest, null);
  }

  /**
   * Retrieve an envelope
   * Reads an envelope of the key's org and environment. Any other envelope answers not_found. An envelope every signer has signed is signed until its seal is made, and completed after. While it is signed, seal_failure holds the code and the time of the last try that did not finish, and is null before one fails and once it is completed; XipSign tries again. The codes: credential_unconfigured, no signing key is set for the environment of the envelope; signer_unavailable, the signing key did not answer; signer_certificate_invalid, the signing certificate cannot be used; timestamp_missing, no timestamp was given; timestamp_invalid, a timestamp given did not verify; signature_invalid, the signature did not verify; signature_too_large, the signature did not fit in the file; document_altered, the sealed file did not begin with the file sealed; document_unreadable, the document is not a readable PDF; document_missing, the stored document is missing or is not the one recorded; storage_unavailable, the document store did not answer; ledger_unverified, the envelope's record did not verify; fields_mismatch, a field's value is not the one the record holds; final_document_invalid, the final document cannot be drawn. Once it is completed, sealed_copy holds the size, the SHA-256 and the time of its sealed copy, and is null before.
   * @param headers Optional headers to include in the request
   */
  public Envelope getEnvelope(APIGetEnvelopeRequest apiRequest, Map<String, String> headers) throws ApiException {
    @jakarta.annotation.Nonnull
    String id = apiRequest.id();
    return getEnvelope(id, headers);
  }

  /**
   * Retrieve an envelope
   * Reads an envelope of the key's org and environment. Any other envelope answers not_found. An envelope every signer has signed is signed until its seal is made, and completed after. While it is signed, seal_failure holds the code and the time of the last try that did not finish, and is null before one fails and once it is completed; XipSign tries again. The codes: credential_unconfigured, no signing key is set for the environment of the envelope; signer_unavailable, the signing key did not answer; signer_certificate_invalid, the signing certificate cannot be used; timestamp_missing, no timestamp was given; timestamp_invalid, a timestamp given did not verify; signature_invalid, the signature did not verify; signature_too_large, the signature did not fit in the file; document_altered, the sealed file did not begin with the file sealed; document_unreadable, the document is not a readable PDF; document_missing, the stored document is missing or is not the one recorded; storage_unavailable, the document store did not answer; ledger_unverified, the envelope's record did not verify; fields_mismatch, a field's value is not the one the record holds; final_document_invalid, the final document cannot be drawn. Once it is completed, sealed_copy holds the size, the SHA-256 and the time of its sealed copy, and is null before.
   */
  public ApiResponse<Envelope> getEnvelopeWithHttpInfo(APIGetEnvelopeRequest apiRequest) throws ApiException {
    return getEnvelopeWithHttpInfo(apiRequest, null);
  }

  /**
   * Retrieve an envelope
   * Reads an envelope of the key's org and environment. Any other envelope answers not_found. An envelope every signer has signed is signed until its seal is made, and completed after. While it is signed, seal_failure holds the code and the time of the last try that did not finish, and is null before one fails and once it is completed; XipSign tries again. The codes: credential_unconfigured, no signing key is set for the environment of the envelope; signer_unavailable, the signing key did not answer; signer_certificate_invalid, the signing certificate cannot be used; timestamp_missing, no timestamp was given; timestamp_invalid, a timestamp given did not verify; signature_invalid, the signature did not verify; signature_too_large, the signature did not fit in the file; document_altered, the sealed file did not begin with the file sealed; document_unreadable, the document is not a readable PDF; document_missing, the stored document is missing or is not the one recorded; storage_unavailable, the document store did not answer; ledger_unverified, the envelope's record did not verify; fields_mismatch, a field's value is not the one the record holds; final_document_invalid, the final document cannot be drawn. Once it is completed, sealed_copy holds the size, the SHA-256 and the time of its sealed copy, and is null before.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<Envelope> getEnvelopeWithHttpInfo(APIGetEnvelopeRequest apiRequest, Map<String, String> headers) throws ApiException {
    String id = apiRequest.id();
    return getEnvelopeWithHttpInfo(id, headers);
  }

  /**
   * Retrieve an envelope
   * Reads an envelope of the key's org and environment. Any other envelope answers not_found. An envelope every signer has signed is signed until its seal is made, and completed after. While it is signed, seal_failure holds the code and the time of the last try that did not finish, and is null before one fails and once it is completed; XipSign tries again. The codes: credential_unconfigured, no signing key is set for the environment of the envelope; signer_unavailable, the signing key did not answer; signer_certificate_invalid, the signing certificate cannot be used; timestamp_missing, no timestamp was given; timestamp_invalid, a timestamp given did not verify; signature_invalid, the signature did not verify; signature_too_large, the signature did not fit in the file; document_altered, the sealed file did not begin with the file sealed; document_unreadable, the document is not a readable PDF; document_missing, the stored document is missing or is not the one recorded; storage_unavailable, the document store did not answer; ledger_unverified, the envelope's record did not verify; fields_mismatch, a field's value is not the one the record holds; final_document_invalid, the final document cannot be drawn. Once it is completed, sealed_copy holds the size, the SHA-256 and the time of its sealed copy, and is null before.
   */
  public Envelope getEnvelope(@jakarta.annotation.Nonnull String id) throws ApiException {
    return getEnvelope(id, null);
  }

  /**
   * Retrieve an envelope
   * Reads an envelope of the key's org and environment. Any other envelope answers not_found. An envelope every signer has signed is signed until its seal is made, and completed after. While it is signed, seal_failure holds the code and the time of the last try that did not finish, and is null before one fails and once it is completed; XipSign tries again. The codes: credential_unconfigured, no signing key is set for the environment of the envelope; signer_unavailable, the signing key did not answer; signer_certificate_invalid, the signing certificate cannot be used; timestamp_missing, no timestamp was given; timestamp_invalid, a timestamp given did not verify; signature_invalid, the signature did not verify; signature_too_large, the signature did not fit in the file; document_altered, the sealed file did not begin with the file sealed; document_unreadable, the document is not a readable PDF; document_missing, the stored document is missing or is not the one recorded; storage_unavailable, the document store did not answer; ledger_unverified, the envelope's record did not verify; fields_mismatch, a field's value is not the one the record holds; final_document_invalid, the final document cannot be drawn. Once it is completed, sealed_copy holds the size, the SHA-256 and the time of its sealed copy, and is null before.
   * @param headers Optional headers to include in the request
   */
  public Envelope getEnvelope(@jakarta.annotation.Nonnull String id, Map<String, String> headers) throws ApiException {
    ApiResponse<Envelope> localVarResponse = getEnvelopeWithHttpInfo(id, headers);
    return localVarResponse.getData();
  }

  /**
   * Retrieve an envelope
   * Reads an envelope of the key's org and environment. Any other envelope answers not_found. An envelope every signer has signed is signed until its seal is made, and completed after. While it is signed, seal_failure holds the code and the time of the last try that did not finish, and is null before one fails and once it is completed; XipSign tries again. The codes: credential_unconfigured, no signing key is set for the environment of the envelope; signer_unavailable, the signing key did not answer; signer_certificate_invalid, the signing certificate cannot be used; timestamp_missing, no timestamp was given; timestamp_invalid, a timestamp given did not verify; signature_invalid, the signature did not verify; signature_too_large, the signature did not fit in the file; document_altered, the sealed file did not begin with the file sealed; document_unreadable, the document is not a readable PDF; document_missing, the stored document is missing or is not the one recorded; storage_unavailable, the document store did not answer; ledger_unverified, the envelope's record did not verify; fields_mismatch, a field's value is not the one the record holds; final_document_invalid, the final document cannot be drawn. Once it is completed, sealed_copy holds the size, the SHA-256 and the time of its sealed copy, and is null before.
   */
  public ApiResponse<Envelope> getEnvelopeWithHttpInfo(@jakarta.annotation.Nonnull String id) throws ApiException {
    return getEnvelopeWithHttpInfo(id, null);
  }

  /**
   * Retrieve an envelope
   * Reads an envelope of the key's org and environment. Any other envelope answers not_found. An envelope every signer has signed is signed until its seal is made, and completed after. While it is signed, seal_failure holds the code and the time of the last try that did not finish, and is null before one fails and once it is completed; XipSign tries again. The codes: credential_unconfigured, no signing key is set for the environment of the envelope; signer_unavailable, the signing key did not answer; signer_certificate_invalid, the signing certificate cannot be used; timestamp_missing, no timestamp was given; timestamp_invalid, a timestamp given did not verify; signature_invalid, the signature did not verify; signature_too_large, the signature did not fit in the file; document_altered, the sealed file did not begin with the file sealed; document_unreadable, the document is not a readable PDF; document_missing, the stored document is missing or is not the one recorded; storage_unavailable, the document store did not answer; ledger_unverified, the envelope's record did not verify; fields_mismatch, a field's value is not the one the record holds; final_document_invalid, the final document cannot be drawn. Once it is completed, sealed_copy holds the size, the SHA-256 and the time of its sealed copy, and is null before.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<Envelope> getEnvelopeWithHttpInfo(@jakarta.annotation.Nonnull String id, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getEnvelopeRequestBuilder(id, headers);
    try {
      HttpResponse<InputStream> localVarResponse =
          WholeCall.send(memberVarHttpClient, localVarRequestBuilder.build());
      if (memberVarResponseInterceptor != null) {
        memberVarResponseInterceptor.accept(localVarResponse);
      }
      try {
        if (localVarResponse.statusCode()/ 100 != 2) {
          throw getApiException("getEnvelope", localVarResponse);
        }
        if (localVarResponse.body() == null) {
          return new ApiResponse<Envelope>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody =
            new String(localVarResponse.body().readAllBytes(), StandardCharsets.UTF_8);
        Envelope responseValue = null;
        try {
          responseValue = memberVarObjectMapper.readValue(responseBody, new TypeReference<Envelope>() {});
        } catch (IOException | RuntimeException unread) {
          // Nothing of the reader's error is kept: it may quote the answer.
        }
        if (responseValue == null) {
          throw new ApiException(
              localVarResponse.statusCode(), "The answer couldn't be read.");
        }
        
        localVarResponse.body().close();

        return new ApiResponse<Envelope>(
            localVarResponse.statusCode(),
            localVarResponse.headers().map(),
            responseValue
        );
      } finally {
      }
    } catch (IOException e) {
      throw new ApiException(e);
    }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ApiException(e);
    }
  }

  private HttpRequest.Builder getEnvelopeRequestBuilder(@jakarta.annotation.Nonnull String id, Map<String, String> headers) throws ApiException {
    // An id that is empty, . or .., as the path would hold it, names another path.
    if (id == null || ApiClient.urlEncode(id).matches("\\.{0,2}")) {
      throw new IllegalArgumentException("getEnvelope needs an id.");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/envelopes/{id}"
        .replace("{id}", ApiClient.urlEncode(id.toString()));

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    localVarRequestBuilder.header("Accept", "application/json");

    localVarRequestBuilder.method("GET", HttpRequest.BodyPublishers.noBody());
    if (memberVarReadTimeout != null) {
      localVarRequestBuilder.timeout(memberVarReadTimeout);
    }
    // Add custom headers if provided
    localVarRequestBuilder = HttpRequestBuilderExtensions.withAdditionalHeaders(localVarRequestBuilder, headers);
    if (memberVarInterceptor != null) {
      memberVarInterceptor.accept(localVarRequestBuilder);
    }
    return localVarRequestBuilder;
  }


  public static final class APIGetEnvelopeRequest {
    @jakarta.annotation.Nonnull
    private String id; //  (required)

    private APIGetEnvelopeRequest(Builder builder) {
      this.id = builder.id;
    }
    @jakarta.annotation.Nonnull
    public String id() {
      return id;
    }
    public static Builder newBuilder() {
      return new Builder();
    }

    public static class Builder {
      private String id;

      public Builder id(@jakarta.annotation.Nonnull String id) {
        this.id = id;
        return this;
      }
      public APIGetEnvelopeRequest build() {
        return new APIGetEnvelopeRequest(this);
      }
    }
  }

  /**
   * Retrieve an envelope's sealed copy
   * Answers a link to download the sealed copy of a completed envelope of the key's org and environment, with its size_bytes and sha256, which the downloaded file is checked against. The file is one PDF: the signed document with its certificate of completion as its last pages. The link is good until expires_at and stops at once if the key is revoked. An envelope that is not completed answers conflict, and any other answers not_found.
   */
  public SealedCopyDownload getSealedCopy(APIGetSealedCopyRequest apiRequest) throws ApiException {
    return getSealedCopy(apiRequest, null);
  }

  /**
   * Retrieve an envelope's sealed copy
   * Answers a link to download the sealed copy of a completed envelope of the key's org and environment, with its size_bytes and sha256, which the downloaded file is checked against. The file is one PDF: the signed document with its certificate of completion as its last pages. The link is good until expires_at and stops at once if the key is revoked. An envelope that is not completed answers conflict, and any other answers not_found.
   * @param headers Optional headers to include in the request
   */
  public SealedCopyDownload getSealedCopy(APIGetSealedCopyRequest apiRequest, Map<String, String> headers) throws ApiException {
    @jakarta.annotation.Nonnull
    String id = apiRequest.id();
    return getSealedCopy(id, headers);
  }

  /**
   * Retrieve an envelope's sealed copy
   * Answers a link to download the sealed copy of a completed envelope of the key's org and environment, with its size_bytes and sha256, which the downloaded file is checked against. The file is one PDF: the signed document with its certificate of completion as its last pages. The link is good until expires_at and stops at once if the key is revoked. An envelope that is not completed answers conflict, and any other answers not_found.
   */
  public ApiResponse<SealedCopyDownload> getSealedCopyWithHttpInfo(APIGetSealedCopyRequest apiRequest) throws ApiException {
    return getSealedCopyWithHttpInfo(apiRequest, null);
  }

  /**
   * Retrieve an envelope's sealed copy
   * Answers a link to download the sealed copy of a completed envelope of the key's org and environment, with its size_bytes and sha256, which the downloaded file is checked against. The file is one PDF: the signed document with its certificate of completion as its last pages. The link is good until expires_at and stops at once if the key is revoked. An envelope that is not completed answers conflict, and any other answers not_found.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<SealedCopyDownload> getSealedCopyWithHttpInfo(APIGetSealedCopyRequest apiRequest, Map<String, String> headers) throws ApiException {
    String id = apiRequest.id();
    return getSealedCopyWithHttpInfo(id, headers);
  }

  /**
   * Retrieve an envelope's sealed copy
   * Answers a link to download the sealed copy of a completed envelope of the key's org and environment, with its size_bytes and sha256, which the downloaded file is checked against. The file is one PDF: the signed document with its certificate of completion as its last pages. The link is good until expires_at and stops at once if the key is revoked. An envelope that is not completed answers conflict, and any other answers not_found.
   */
  public SealedCopyDownload getSealedCopy(@jakarta.annotation.Nonnull String id) throws ApiException {
    return getSealedCopy(id, null);
  }

  /**
   * Retrieve an envelope's sealed copy
   * Answers a link to download the sealed copy of a completed envelope of the key's org and environment, with its size_bytes and sha256, which the downloaded file is checked against. The file is one PDF: the signed document with its certificate of completion as its last pages. The link is good until expires_at and stops at once if the key is revoked. An envelope that is not completed answers conflict, and any other answers not_found.
   * @param headers Optional headers to include in the request
   */
  public SealedCopyDownload getSealedCopy(@jakarta.annotation.Nonnull String id, Map<String, String> headers) throws ApiException {
    ApiResponse<SealedCopyDownload> localVarResponse = getSealedCopyWithHttpInfo(id, headers);
    return localVarResponse.getData();
  }

  /**
   * Retrieve an envelope's sealed copy
   * Answers a link to download the sealed copy of a completed envelope of the key's org and environment, with its size_bytes and sha256, which the downloaded file is checked against. The file is one PDF: the signed document with its certificate of completion as its last pages. The link is good until expires_at and stops at once if the key is revoked. An envelope that is not completed answers conflict, and any other answers not_found.
   */
  public ApiResponse<SealedCopyDownload> getSealedCopyWithHttpInfo(@jakarta.annotation.Nonnull String id) throws ApiException {
    return getSealedCopyWithHttpInfo(id, null);
  }

  /**
   * Retrieve an envelope's sealed copy
   * Answers a link to download the sealed copy of a completed envelope of the key's org and environment, with its size_bytes and sha256, which the downloaded file is checked against. The file is one PDF: the signed document with its certificate of completion as its last pages. The link is good until expires_at and stops at once if the key is revoked. An envelope that is not completed answers conflict, and any other answers not_found.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<SealedCopyDownload> getSealedCopyWithHttpInfo(@jakarta.annotation.Nonnull String id, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getSealedCopyRequestBuilder(id, headers);
    try {
      HttpResponse<InputStream> localVarResponse =
          WholeCall.send(memberVarHttpClient, localVarRequestBuilder.build());
      if (memberVarResponseInterceptor != null) {
        memberVarResponseInterceptor.accept(localVarResponse);
      }
      try {
        if (localVarResponse.statusCode()/ 100 != 2) {
          throw getApiException("getSealedCopy", localVarResponse);
        }
        if (localVarResponse.body() == null) {
          return new ApiResponse<SealedCopyDownload>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody =
            new String(localVarResponse.body().readAllBytes(), StandardCharsets.UTF_8);
        SealedCopyDownload responseValue = null;
        try {
          responseValue = memberVarObjectMapper.readValue(responseBody, new TypeReference<SealedCopyDownload>() {});
        } catch (IOException | RuntimeException unread) {
          // Nothing of the reader's error is kept: it may quote the answer.
        }
        if (responseValue == null) {
          throw new ApiException(
              localVarResponse.statusCode(), "The answer couldn't be read.");
        }
        
        localVarResponse.body().close();

        return new ApiResponse<SealedCopyDownload>(
            localVarResponse.statusCode(),
            localVarResponse.headers().map(),
            responseValue
        );
      } finally {
      }
    } catch (IOException e) {
      throw new ApiException(e);
    }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ApiException(e);
    }
  }

  private HttpRequest.Builder getSealedCopyRequestBuilder(@jakarta.annotation.Nonnull String id, Map<String, String> headers) throws ApiException {
    // An id that is empty, . or .., as the path would hold it, names another path.
    if (id == null || ApiClient.urlEncode(id).matches("\\.{0,2}")) {
      throw new IllegalArgumentException("getSealedCopy needs an id.");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/envelopes/{id}/sealed-copy"
        .replace("{id}", ApiClient.urlEncode(id.toString()));

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    localVarRequestBuilder.header("Accept", "application/json");

    localVarRequestBuilder.method("GET", HttpRequest.BodyPublishers.noBody());
    if (memberVarReadTimeout != null) {
      localVarRequestBuilder.timeout(memberVarReadTimeout);
    }
    // Add custom headers if provided
    localVarRequestBuilder = HttpRequestBuilderExtensions.withAdditionalHeaders(localVarRequestBuilder, headers);
    if (memberVarInterceptor != null) {
      memberVarInterceptor.accept(localVarRequestBuilder);
    }
    return localVarRequestBuilder;
  }


  public static final class APIGetSealedCopyRequest {
    @jakarta.annotation.Nonnull
    private String id; //  (required)

    private APIGetSealedCopyRequest(Builder builder) {
      this.id = builder.id;
    }
    @jakarta.annotation.Nonnull
    public String id() {
      return id;
    }
    public static Builder newBuilder() {
      return new Builder();
    }

    public static class Builder {
      private String id;

      public Builder id(@jakarta.annotation.Nonnull String id) {
        this.id = id;
        return this;
      }
      public APIGetSealedCopyRequest build() {
        return new APIGetSealedCopyRequest(this);
      }
    }
  }

  /**
   * List envelopes
   * Lists the envelopes of the key's org and environment. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   */
  public EnvelopePage listEnvelopes(APIListEnvelopesRequest apiRequest) throws ApiException {
    return listEnvelopes(apiRequest, null);
  }

  /**
   * List envelopes
   * Lists the envelopes of the key's org and environment. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   * @param headers Optional headers to include in the request
   */
  public EnvelopePage listEnvelopes(APIListEnvelopesRequest apiRequest, Map<String, String> headers) throws ApiException {
    @jakarta.annotation.Nullable
    String state = apiRequest.state();
    @jakarta.annotation.Nullable
    String startingAfter = apiRequest.startingAfter();
    @jakarta.annotation.Nullable
    String endingBefore = apiRequest.endingBefore();
    @jakarta.annotation.Nullable
    Integer limit = apiRequest.limit();
    return listEnvelopes(state, startingAfter, endingBefore, limit, headers);
  }

  /**
   * List envelopes
   * Lists the envelopes of the key's org and environment. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   */
  public ApiResponse<EnvelopePage> listEnvelopesWithHttpInfo(APIListEnvelopesRequest apiRequest) throws ApiException {
    return listEnvelopesWithHttpInfo(apiRequest, null);
  }

  /**
   * List envelopes
   * Lists the envelopes of the key's org and environment. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<EnvelopePage> listEnvelopesWithHttpInfo(APIListEnvelopesRequest apiRequest, Map<String, String> headers) throws ApiException {
    String state = apiRequest.state();
    String startingAfter = apiRequest.startingAfter();
    String endingBefore = apiRequest.endingBefore();
    Integer limit = apiRequest.limit();
    return listEnvelopesWithHttpInfo(state, startingAfter, endingBefore, limit, headers);
  }

  /**
   * List envelopes
   * Lists the envelopes of the key's org and environment. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   * @param limit  (optional, default to 20)
   */
  public EnvelopePage listEnvelopes(@jakarta.annotation.Nullable String state, @jakarta.annotation.Nullable String startingAfter, @jakarta.annotation.Nullable String endingBefore, @jakarta.annotation.Nullable Integer limit) throws ApiException {
    return listEnvelopes(state, startingAfter, endingBefore, limit, null);
  }

  /**
   * List envelopes
   * Lists the envelopes of the key's org and environment. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   * @param limit  (optional, default to 20)
   * @param headers Optional headers to include in the request
   */
  public EnvelopePage listEnvelopes(@jakarta.annotation.Nullable String state, @jakarta.annotation.Nullable String startingAfter, @jakarta.annotation.Nullable String endingBefore, @jakarta.annotation.Nullable Integer limit, Map<String, String> headers) throws ApiException {
    ApiResponse<EnvelopePage> localVarResponse = listEnvelopesWithHttpInfo(state, startingAfter, endingBefore, limit, headers);
    return localVarResponse.getData();
  }

  /**
   * List envelopes
   * Lists the envelopes of the key's org and environment. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   * @param limit  (optional, default to 20)
   */
  public ApiResponse<EnvelopePage> listEnvelopesWithHttpInfo(@jakarta.annotation.Nullable String state, @jakarta.annotation.Nullable String startingAfter, @jakarta.annotation.Nullable String endingBefore, @jakarta.annotation.Nullable Integer limit) throws ApiException {
    return listEnvelopesWithHttpInfo(state, startingAfter, endingBefore, limit, null);
  }

  /**
   * List envelopes
   * Lists the envelopes of the key's org and environment. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   * @param limit  (optional, default to 20)
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<EnvelopePage> listEnvelopesWithHttpInfo(@jakarta.annotation.Nullable String state, @jakarta.annotation.Nullable String startingAfter, @jakarta.annotation.Nullable String endingBefore, @jakarta.annotation.Nullable Integer limit, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = listEnvelopesRequestBuilder(state, startingAfter, endingBefore, limit, headers);
    try {
      HttpResponse<InputStream> localVarResponse =
          WholeCall.send(memberVarHttpClient, localVarRequestBuilder.build());
      if (memberVarResponseInterceptor != null) {
        memberVarResponseInterceptor.accept(localVarResponse);
      }
      try {
        if (localVarResponse.statusCode()/ 100 != 2) {
          throw getApiException("listEnvelopes", localVarResponse);
        }
        if (localVarResponse.body() == null) {
          return new ApiResponse<EnvelopePage>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody =
            new String(localVarResponse.body().readAllBytes(), StandardCharsets.UTF_8);
        EnvelopePage responseValue = null;
        try {
          responseValue = memberVarObjectMapper.readValue(responseBody, new TypeReference<EnvelopePage>() {});
        } catch (IOException | RuntimeException unread) {
          // Nothing of the reader's error is kept: it may quote the answer.
        }
        if (responseValue == null) {
          throw new ApiException(
              localVarResponse.statusCode(), "The answer couldn't be read.");
        }
        
        localVarResponse.body().close();

        return new ApiResponse<EnvelopePage>(
            localVarResponse.statusCode(),
            localVarResponse.headers().map(),
            responseValue
        );
      } finally {
      }
    } catch (IOException e) {
      throw new ApiException(e);
    }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ApiException(e);
    }
  }

  private HttpRequest.Builder listEnvelopesRequestBuilder(@jakarta.annotation.Nullable String state, @jakarta.annotation.Nullable String startingAfter, @jakarta.annotation.Nullable String endingBefore, @jakarta.annotation.Nullable Integer limit, Map<String, String> headers) throws ApiException {

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/envelopes";

    List<Pair> localVarQueryParams = new ArrayList<>();
    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    localVarQueryParameterBaseName = "state";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("state", state));
    localVarQueryParameterBaseName = "starting_after";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("starting_after", startingAfter));
    localVarQueryParameterBaseName = "ending_before";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("ending_before", endingBefore));
    localVarQueryParameterBaseName = "limit";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("limit", limit));

    if (!localVarQueryParams.isEmpty() || localVarQueryStringJoiner.length() != 0) {
      StringJoiner queryJoiner = new StringJoiner("&");
      localVarQueryParams.forEach(p -> queryJoiner.add(p.getName() + '=' + p.getValue()));
      if (localVarQueryStringJoiner.length() != 0) {
        queryJoiner.add(localVarQueryStringJoiner.toString());
      }
      localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath + '?' + queryJoiner.toString()));
    } else {
      localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));
    }

    localVarRequestBuilder.header("Accept", "application/json");

    localVarRequestBuilder.method("GET", HttpRequest.BodyPublishers.noBody());
    if (memberVarReadTimeout != null) {
      localVarRequestBuilder.timeout(memberVarReadTimeout);
    }
    // Add custom headers if provided
    localVarRequestBuilder = HttpRequestBuilderExtensions.withAdditionalHeaders(localVarRequestBuilder, headers);
    if (memberVarInterceptor != null) {
      memberVarInterceptor.accept(localVarRequestBuilder);
    }
    return localVarRequestBuilder;
  }


  public static final class APIListEnvelopesRequest {
    @jakarta.annotation.Nullable
    private String state; //  (optional)
    @jakarta.annotation.Nullable
    private String startingAfter; //  (optional)
    @jakarta.annotation.Nullable
    private String endingBefore; //  (optional)
    @jakarta.annotation.Nullable
    private Integer limit; //  (optional, default to 20)

    private APIListEnvelopesRequest(Builder builder) {
      this.state = builder.state;
      this.startingAfter = builder.startingAfter;
      this.endingBefore = builder.endingBefore;
      this.limit = builder.limit;
    }
    @jakarta.annotation.Nullable
    public String state() {
      return state;
    }
    @jakarta.annotation.Nullable
    public String startingAfter() {
      return startingAfter;
    }
    @jakarta.annotation.Nullable
    public String endingBefore() {
      return endingBefore;
    }
    @jakarta.annotation.Nullable
    public Integer limit() {
      return limit;
    }
    public static Builder newBuilder() {
      return new Builder();
    }

    public static class Builder {
      private String state;
      private String startingAfter;
      private String endingBefore;
      private Integer limit;

      public Builder state(@jakarta.annotation.Nullable String state) {
        this.state = state;
        return this;
      }
      public Builder startingAfter(@jakarta.annotation.Nullable String startingAfter) {
        this.startingAfter = startingAfter;
        return this;
      }
      public Builder endingBefore(@jakarta.annotation.Nullable String endingBefore) {
        this.endingBefore = endingBefore;
        return this;
      }
      public Builder limit(@jakarta.annotation.Nullable Integer limit) {
        this.limit = limit;
        return this;
      }
      public APIListEnvelopesRequest build() {
        return new APIListEnvelopesRequest(this);
      }
    }
  }

  /**
   * Search envelopes
   * Finds the envelopes of the key's org and environment whose title, or a recipient's name or email address, holds q, in any case. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   */
  public EnvelopePage searchEnvelopes(APISearchEnvelopesRequest apiRequest) throws ApiException {
    return searchEnvelopes(apiRequest, null);
  }

  /**
   * Search envelopes
   * Finds the envelopes of the key's org and environment whose title, or a recipient's name or email address, holds q, in any case. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   * @param headers Optional headers to include in the request
   */
  public EnvelopePage searchEnvelopes(APISearchEnvelopesRequest apiRequest, Map<String, String> headers) throws ApiException {
    @jakarta.annotation.Nonnull
    SearchEnvelopes searchEnvelopes = apiRequest.searchEnvelopes();
    return searchEnvelopes(searchEnvelopes, headers);
  }

  /**
   * Search envelopes
   * Finds the envelopes of the key's org and environment whose title, or a recipient's name or email address, holds q, in any case. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   */
  public ApiResponse<EnvelopePage> searchEnvelopesWithHttpInfo(APISearchEnvelopesRequest apiRequest) throws ApiException {
    return searchEnvelopesWithHttpInfo(apiRequest, null);
  }

  /**
   * Search envelopes
   * Finds the envelopes of the key's org and environment whose title, or a recipient's name or email address, holds q, in any case. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<EnvelopePage> searchEnvelopesWithHttpInfo(APISearchEnvelopesRequest apiRequest, Map<String, String> headers) throws ApiException {
    SearchEnvelopes searchEnvelopes = apiRequest.searchEnvelopes();
    return searchEnvelopesWithHttpInfo(searchEnvelopes, headers);
  }

  /**
   * Search envelopes
   * Finds the envelopes of the key's org and environment whose title, or a recipient's name or email address, holds q, in any case. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   */
  public EnvelopePage searchEnvelopes(@jakarta.annotation.Nonnull SearchEnvelopes searchEnvelopes) throws ApiException {
    return searchEnvelopes(searchEnvelopes, null);
  }

  /**
   * Search envelopes
   * Finds the envelopes of the key's org and environment whose title, or a recipient's name or email address, holds q, in any case. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   * @param headers Optional headers to include in the request
   */
  public EnvelopePage searchEnvelopes(@jakarta.annotation.Nonnull SearchEnvelopes searchEnvelopes, Map<String, String> headers) throws ApiException {
    ApiResponse<EnvelopePage> localVarResponse = searchEnvelopesWithHttpInfo(searchEnvelopes, headers);
    return localVarResponse.getData();
  }

  /**
   * Search envelopes
   * Finds the envelopes of the key's org and environment whose title, or a recipient's name or email address, holds q, in any case. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   */
  public ApiResponse<EnvelopePage> searchEnvelopesWithHttpInfo(@jakarta.annotation.Nonnull SearchEnvelopes searchEnvelopes) throws ApiException {
    return searchEnvelopesWithHttpInfo(searchEnvelopes, null);
  }

  /**
   * Search envelopes
   * Finds the envelopes of the key's org and environment whose title, or a recipient's name or email address, holds q, in any case. Newest first, 20 a page where limit is not sent. starting_after takes a page's next_cursor and ending_before its previous_cursor, with the same state and search.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<EnvelopePage> searchEnvelopesWithHttpInfo(@jakarta.annotation.Nonnull SearchEnvelopes searchEnvelopes, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = searchEnvelopesRequestBuilder(searchEnvelopes, headers);
    try {
      HttpResponse<InputStream> localVarResponse =
          WholeCall.send(memberVarHttpClient, localVarRequestBuilder.build());
      if (memberVarResponseInterceptor != null) {
        memberVarResponseInterceptor.accept(localVarResponse);
      }
      try {
        if (localVarResponse.statusCode()/ 100 != 2) {
          throw getApiException("searchEnvelopes", localVarResponse);
        }
        if (localVarResponse.body() == null) {
          return new ApiResponse<EnvelopePage>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody =
            new String(localVarResponse.body().readAllBytes(), StandardCharsets.UTF_8);
        EnvelopePage responseValue = null;
        try {
          responseValue = memberVarObjectMapper.readValue(responseBody, new TypeReference<EnvelopePage>() {});
        } catch (IOException | RuntimeException unread) {
          // Nothing of the reader's error is kept: it may quote the answer.
        }
        if (responseValue == null) {
          throw new ApiException(
              localVarResponse.statusCode(), "The answer couldn't be read.");
        }
        
        localVarResponse.body().close();

        return new ApiResponse<EnvelopePage>(
            localVarResponse.statusCode(),
            localVarResponse.headers().map(),
            responseValue
        );
      } finally {
      }
    } catch (IOException e) {
      throw new ApiException(e);
    }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ApiException(e);
    }
  }

  private HttpRequest.Builder searchEnvelopesRequestBuilder(@jakarta.annotation.Nonnull SearchEnvelopes searchEnvelopes, Map<String, String> headers) throws ApiException {

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/envelopes/search";

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    localVarRequestBuilder.header("Content-Type", "application/json");
    localVarRequestBuilder.header("Accept", "application/json");

    try {
      byte[] localVarPostBody = memberVarObjectMapper.writeValueAsBytes(searchEnvelopes);
      localVarRequestBuilder.method("POST", HttpRequest.BodyPublishers.ofByteArray(localVarPostBody));
    } catch (IOException e) {
      throw new ApiException(e);
    }
    if (memberVarReadTimeout != null) {
      localVarRequestBuilder.timeout(memberVarReadTimeout);
    }
    // Add custom headers if provided
    localVarRequestBuilder = HttpRequestBuilderExtensions.withAdditionalHeaders(localVarRequestBuilder, headers);
    if (memberVarInterceptor != null) {
      memberVarInterceptor.accept(localVarRequestBuilder);
    }
    return localVarRequestBuilder;
  }


  public static final class APISearchEnvelopesRequest {
    @jakarta.annotation.Nonnull
    private SearchEnvelopes searchEnvelopes; //  (required)

    private APISearchEnvelopesRequest(Builder builder) {
      this.searchEnvelopes = builder.searchEnvelopes;
    }
    @jakarta.annotation.Nonnull
    public SearchEnvelopes searchEnvelopes() {
      return searchEnvelopes;
    }
    public static Builder newBuilder() {
      return new Builder();
    }

    public static class Builder {
      private SearchEnvelopes searchEnvelopes;

      public Builder searchEnvelopes(@jakarta.annotation.Nonnull SearchEnvelopes searchEnvelopes) {
        this.searchEnvelopes = searchEnvelopes;
        return this;
      }
      public APISearchEnvelopesRequest build() {
        return new APISearchEnvelopesRequest(this);
      }
    }
  }

  /**
   * Void an envelope
   * A request sent again within 24 hours with the same Idempotency-Key is answered with the first response and its X-Request-Id.
   */
  public EnvelopeVoided voidEnvelope(APIVoidEnvelopeRequest apiRequest) throws ApiException {
    return voidEnvelope(apiRequest, null);
  }

  /**
   * Void an envelope
   * A request sent again within 24 hours with the same Idempotency-Key is answered with the first response and its X-Request-Id.
   * @param headers Optional headers to include in the request
   */
  public EnvelopeVoided voidEnvelope(APIVoidEnvelopeRequest apiRequest, Map<String, String> headers) throws ApiException {
    @jakarta.annotation.Nonnull
    String id = apiRequest.id();
    @jakarta.annotation.Nonnull
    String idempotencyKey = apiRequest.idempotencyKey();
    return voidEnvelope(id, idempotencyKey, headers);
  }

  /**
   * Void an envelope
   * A request sent again within 24 hours with the same Idempotency-Key is answered with the first response and its X-Request-Id.
   */
  public ApiResponse<EnvelopeVoided> voidEnvelopeWithHttpInfo(APIVoidEnvelopeRequest apiRequest) throws ApiException {
    return voidEnvelopeWithHttpInfo(apiRequest, null);
  }

  /**
   * Void an envelope
   * A request sent again within 24 hours with the same Idempotency-Key is answered with the first response and its X-Request-Id.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<EnvelopeVoided> voidEnvelopeWithHttpInfo(APIVoidEnvelopeRequest apiRequest, Map<String, String> headers) throws ApiException {
    String id = apiRequest.id();
    String idempotencyKey = apiRequest.idempotencyKey();
    return voidEnvelopeWithHttpInfo(id, idempotencyKey, headers);
  }

  /**
   * Void an envelope
   * A request sent again within 24 hours with the same Idempotency-Key is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   */
  public EnvelopeVoided voidEnvelope(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey) throws ApiException {
    return voidEnvelope(id, idempotencyKey, null);
  }

  /**
   * Void an envelope
   * A request sent again within 24 hours with the same Idempotency-Key is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   * @param headers Optional headers to include in the request
   */
  public EnvelopeVoided voidEnvelope(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, Map<String, String> headers) throws ApiException {
    ApiResponse<EnvelopeVoided> localVarResponse = voidEnvelopeWithHttpInfo(id, idempotencyKey, headers);
    return localVarResponse.getData();
  }

  /**
   * Void an envelope
   * A request sent again within 24 hours with the same Idempotency-Key is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   */
  public ApiResponse<EnvelopeVoided> voidEnvelopeWithHttpInfo(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey) throws ApiException {
    return voidEnvelopeWithHttpInfo(id, idempotencyKey, null);
  }

  /**
   * Void an envelope
   * A request sent again within 24 hours with the same Idempotency-Key is answered with the first response and its X-Request-Id.
   * @param idempotencyKey A key you make for this request, at most 255 characters.
   * @param headers Optional headers to include in the request
   */
  public ApiResponse<EnvelopeVoided> voidEnvelopeWithHttpInfo(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = voidEnvelopeRequestBuilder(id, idempotencyKey, headers);
    try {
      HttpResponse<InputStream> localVarResponse =
          WholeCall.send(memberVarHttpClient, localVarRequestBuilder.build());
      if (memberVarResponseInterceptor != null) {
        memberVarResponseInterceptor.accept(localVarResponse);
      }
      try {
        if (localVarResponse.statusCode()/ 100 != 2) {
          throw getApiException("voidEnvelope", localVarResponse);
        }
        if (localVarResponse.body() == null) {
          return new ApiResponse<EnvelopeVoided>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody =
            new String(localVarResponse.body().readAllBytes(), StandardCharsets.UTF_8);
        EnvelopeVoided responseValue = null;
        try {
          responseValue = memberVarObjectMapper.readValue(responseBody, new TypeReference<EnvelopeVoided>() {});
        } catch (IOException | RuntimeException unread) {
          // Nothing of the reader's error is kept: it may quote the answer.
        }
        if (responseValue == null) {
          throw new ApiException(
              localVarResponse.statusCode(), "The answer couldn't be read.");
        }
        
        localVarResponse.body().close();

        return new ApiResponse<EnvelopeVoided>(
            localVarResponse.statusCode(),
            localVarResponse.headers().map(),
            responseValue
        );
      } finally {
      }
    } catch (IOException e) {
      throw new ApiException(e);
    }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ApiException(e);
    }
  }

  private HttpRequest.Builder voidEnvelopeRequestBuilder(@jakarta.annotation.Nonnull String id, @jakarta.annotation.Nonnull String idempotencyKey, Map<String, String> headers) throws ApiException {
    // An id that is empty, . or .., as the path would hold it, names another path.
    if (id == null || ApiClient.urlEncode(id).matches("\\.{0,2}")) {
      throw new IllegalArgumentException("voidEnvelope needs an id.");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/envelopes/{id}/void"
        .replace("{id}", ApiClient.urlEncode(id.toString()));

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    if (idempotencyKey != null) {
      localVarRequestBuilder.header("Idempotency-Key", idempotencyKey.toString());
    }
    localVarRequestBuilder.header("Accept", "application/json");

    localVarRequestBuilder.method("POST", HttpRequest.BodyPublishers.noBody());
    if (memberVarReadTimeout != null) {
      localVarRequestBuilder.timeout(memberVarReadTimeout);
    }
    // Add custom headers if provided
    localVarRequestBuilder = HttpRequestBuilderExtensions.withAdditionalHeaders(localVarRequestBuilder, headers);
    if (memberVarInterceptor != null) {
      memberVarInterceptor.accept(localVarRequestBuilder);
    }
    return localVarRequestBuilder;
  }


  public static final class APIVoidEnvelopeRequest {
    @jakarta.annotation.Nonnull
    private String id; //  (required)
    @jakarta.annotation.Nonnull
    private String idempotencyKey; // A key you make for this request, at most 255 characters. (required)

    private APIVoidEnvelopeRequest(Builder builder) {
      this.id = builder.id;
      this.idempotencyKey = builder.idempotencyKey;
    }
    @jakarta.annotation.Nonnull
    public String id() {
      return id;
    }
    @jakarta.annotation.Nonnull
    public String idempotencyKey() {
      return idempotencyKey;
    }
    public static Builder newBuilder() {
      return new Builder();
    }

    public static class Builder {
      private String id;
      private String idempotencyKey;

      public Builder id(@jakarta.annotation.Nonnull String id) {
        this.id = id;
        return this;
      }
      public Builder idempotencyKey(@jakarta.annotation.Nonnull String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
        return this;
      }
      public APIVoidEnvelopeRequest build() {
        return new APIVoidEnvelopeRequest(this);
      }
    }
  }

}
