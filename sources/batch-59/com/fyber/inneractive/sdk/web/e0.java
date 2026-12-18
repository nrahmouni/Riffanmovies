package com.fyber.inneractive.sdk.web;

import android.webkit.WebResourceRequest;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e0 {
    public final String a;
    public final String b;
    public final HashMap c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e0.class != obj.getClass()) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (this.a.equals(e0Var.a) && this.b.equals(e0Var.b)) {
            return this.c.equals(e0Var.c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public e0(WebResourceRequest webResourceRequest) {
        Map<String, String> requestHeaders;
        this.a = webResourceRequest.getUrl().toString();
        this.b = webResourceRequest.getMethod();
        if (webResourceRequest.getRequestHeaders() == null) {
            requestHeaders = Collections.emptyMap();
        } else {
            requestHeaders = webResourceRequest.getRequestHeaders();
        }
        this.c = new HashMap(requestHeaders);
    }
}
