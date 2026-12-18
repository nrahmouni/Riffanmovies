package org.eclipse.jetty.http;

import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class HttpStatus {
    public static final Code[] a = new Code[508];

    public enum Code {
        CONTINUE(100, "Continue"),
        SWITCHING_PROTOCOLS(BMError.BAD_CONTENT, "Switching Protocols"),
        PROCESSING(BMError.TIMEOUT, "Processing"),
        OK(BMError.HB_NETWORK, "OK"),
        CREATED(BMError.PLACEHOLDER_TIMEOUT, "Created"),
        ACCEPTED(202, "Accepted"),
        NON_AUTHORITATIVE_INFORMATION(203, "Non Authoritative Information"),
        NO_CONTENT(204, "No Content"),
        RESET_CONTENT(205, "Reset Content"),
        PARTIAL_CONTENT(206, "Partial Content"),
        MULTI_STATUS(207, "Multi-Status"),
        MULTIPLE_CHOICES(300, "Multiple Choices"),
        MOVED_PERMANENTLY(301, "Moved Permanently"),
        MOVED_TEMPORARILY(302, "Moved Temporarily"),
        FOUND(302, "Found"),
        SEE_OTHER(303, "See Other"),
        NOT_MODIFIED(304, "Not Modified"),
        USE_PROXY(305, "Use Proxy"),
        TEMPORARY_REDIRECT(307, "Temporary Redirect"),
        BAD_REQUEST(400, "Bad Request"),
        UNAUTHORIZED(401, "Unauthorized"),
        PAYMENT_REQUIRED(402, "Payment Required"),
        FORBIDDEN(403, "Forbidden"),
        NOT_FOUND(404, "Not Found"),
        METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
        NOT_ACCEPTABLE(406, "Not Acceptable"),
        PROXY_AUTHENTICATION_REQUIRED(407, "Proxy Authentication Required"),
        REQUEST_TIMEOUT(408, "Request Timeout"),
        CONFLICT(409, "Conflict"),
        GONE(410, "Gone"),
        LENGTH_REQUIRED(411, "Length Required"),
        PRECONDITION_FAILED(412, "Precondition Failed"),
        REQUEST_ENTITY_TOO_LARGE(413, "Request Entity Too Large"),
        REQUEST_URI_TOO_LONG(414, "Request-URI Too Long"),
        UNSUPPORTED_MEDIA_TYPE(415, "Unsupported Media Type"),
        REQUESTED_RANGE_NOT_SATISFIABLE(416, "Requested Range Not Satisfiable"),
        EXPECTATION_FAILED(417, "Expectation Failed"),
        UNPROCESSABLE_ENTITY(422, "Unprocessable Entity"),
        LOCKED(423, "Locked"),
        FAILED_DEPENDENCY(424, "Failed Dependency"),
        INTERNAL_SERVER_ERROR(500, "Server Error"),
        NOT_IMPLEMENTED(501, "Not Implemented"),
        BAD_GATEWAY(502, "Bad Gateway"),
        SERVICE_UNAVAILABLE(503, "Service Unavailable"),
        GATEWAY_TIMEOUT(504, "Gateway Timeout"),
        HTTP_VERSION_NOT_SUPPORTED(505, "HTTP Version Not Supported"),
        INSUFFICIENT_STORAGE(507, "Insufficient Storage");

        private final int _code;
        private final String _message;

        @Override // java.lang.Enum
        public String toString() {
            return String.format("[%03d %s]", Integer.valueOf(this._code), getMessage());
        }

        public boolean equals(int i) {
            return this._code == i;
        }

        public int getCode() {
            return this._code;
        }

        public String getMessage() {
            return this._message;
        }

        public boolean isClientError() {
            return HttpStatus.c(this._code);
        }

        public boolean isInformational() {
            return HttpStatus.d(this._code);
        }

        public boolean isRedirection() {
            return HttpStatus.e(this._code);
        }

        public boolean isServerError() {
            return HttpStatus.f(this._code);
        }

        public boolean isSuccess() {
            return HttpStatus.g(this._code);
        }

        Code(int i, String str) {
            this._code = i;
            this._message = str;
        }
    }

    public static boolean c(int i) {
        return 400 <= i && i <= 499;
    }

    public static boolean d(int i) {
        return 100 <= i && i <= 199;
    }

    public static boolean e(int i) {
        return 300 <= i && i <= 399;
    }

    public static boolean f(int i) {
        return 500 <= i && i <= 599;
    }

    public static boolean g(int i) {
        return 200 <= i && i <= 299;
    }

    static {
        for (Code code : Code.values()) {
            a[code._code] = code;
        }
    }

    public static Code a(int i) {
        if (i <= 507) {
            return a[i];
        }
        return null;
    }

    public static String b(int i) {
        Code codeA = a(i);
        if (codeA != null) {
            return codeA.getMessage();
        }
        return Integer.toString(i);
    }
}
