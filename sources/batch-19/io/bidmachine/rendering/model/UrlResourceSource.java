package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class UrlResourceSource implements ResourceSource {
    private final String a;

    public UrlResourceSource(String str) {
        p.g(str, "url");
        this.a = str;
    }

    public final String getUrl() {
        return this.a;
    }
}
