package okhttp3.internal.http;

import wh.p;

/* JADX INFO: compiled from: HttpMethod.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class HttpMethod {
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    public static final boolean permitsRequestBody(String str) {
        p.g(str, "method");
        return (p.b(str, "GET") || p.b(str, "HEAD")) ? false : true;
    }

    public static final boolean requiresRequestBody(String str) {
        p.g(str, "method");
        return p.b(str, "POST") || p.b(str, "PUT") || p.b(str, "PATCH") || p.b(str, "PROPPATCH") || p.b(str, "REPORT");
    }

    public final boolean invalidatesCache(String str) {
        p.g(str, "method");
        return p.b(str, "POST") || p.b(str, "PATCH") || p.b(str, "PUT") || p.b(str, "DELETE") || p.b(str, "MOVE");
    }

    public final boolean redirectsToGet(String str) {
        p.g(str, "method");
        return !p.b(str, "PROPFIND");
    }

    public final boolean redirectsWithBody(String str) {
        p.g(str, "method");
        return p.b(str, "PROPFIND");
    }
}
