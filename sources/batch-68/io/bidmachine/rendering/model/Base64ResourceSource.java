package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class Base64ResourceSource implements ResourceSource {
    private final String a;

    public Base64ResourceSource(String str) {
        p.g(str, "base64");
        this.a = str;
    }

    public final String getBase64() {
        return this.a;
    }
}
