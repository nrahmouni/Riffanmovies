package io.bidmachine.rendering.model;

import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class HtmlResourceSource implements ResourceSource {
    private final String a;

    public HtmlResourceSource(String str) {
        p.g(str, "html");
        this.a = str;
    }

    public final String getHtml() {
        return this.a;
    }
}
