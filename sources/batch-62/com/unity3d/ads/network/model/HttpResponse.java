package com.unity3d.ads.network.model;

import java.util.Map;
import kotlin.collections.a;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: HttpResponse.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class HttpResponse {
    private final Object body;
    private final Map<String, Object> headers;
    private final int statusCode;
    private final String urlString;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object obj) {
        this(obj, 0, null, null, 14, null);
        p.g(obj, "body");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object obj, int i2) {
        this(obj, i2, null, null, 12, null);
        p.g(obj, "body");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object obj, int i2, Map<String, ? extends Object> map) {
        this(obj, i2, map, null, 8, null);
        p.g(obj, "body");
        p.g(map, "headers");
    }

    public HttpResponse(Object obj, int i2, Map<String, ? extends Object> map, String str) {
        p.g(obj, "body");
        p.g(map, "headers");
        p.g(str, "urlString");
        this.body = obj;
        this.statusCode = i2;
        this.headers = map;
        this.urlString = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpResponse copy$default(HttpResponse httpResponse, Object obj, int i2, Map map, String str, int i4, Object obj2) {
        if ((i4 & 1) != 0) {
            obj = httpResponse.body;
        }
        if ((i4 & 2) != 0) {
            i2 = httpResponse.statusCode;
        }
        if ((i4 & 4) != 0) {
            map = httpResponse.headers;
        }
        if ((i4 & 8) != 0) {
            str = httpResponse.urlString;
        }
        return httpResponse.copy(obj, i2, map, str);
    }

    public final Object component1() {
        return this.body;
    }

    public final int component2() {
        return this.statusCode;
    }

    public final Map<String, Object> component3() {
        return this.headers;
    }

    public final String component4() {
        return this.urlString;
    }

    public final HttpResponse copy(Object obj, int i2, Map<String, ? extends Object> map, String str) {
        p.g(obj, "body");
        p.g(map, "headers");
        p.g(str, "urlString");
        return new HttpResponse(obj, i2, map, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpResponse)) {
            return false;
        }
        HttpResponse httpResponse = (HttpResponse) obj;
        return p.b(this.body, httpResponse.body) && this.statusCode == httpResponse.statusCode && p.b(this.headers, httpResponse.headers) && p.b(this.urlString, httpResponse.urlString);
    }

    public int hashCode() {
        return (((((this.body.hashCode() * 31) + Integer.hashCode(this.statusCode)) * 31) + this.headers.hashCode()) * 31) + this.urlString.hashCode();
    }

    public String toString() {
        return "HttpResponse(body=" + this.body + ", statusCode=" + this.statusCode + ", headers=" + this.headers + ", urlString=" + this.urlString + ')';
    }

    public final Object getBody() {
        return this.body;
    }

    public final Map<String, Object> getHeaders() {
        return this.headers;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getUrlString() {
        return this.urlString;
    }

    public /* synthetic */ HttpResponse(Object obj, int i2, Map map, String str, int i4, i iVar) {
        this(obj, (i4 & 2) != 0 ? 200 : i2, (i4 & 4) != 0 ? a.h() : map, (i4 & 8) != 0 ? "" : str);
    }
}
