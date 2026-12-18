package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f9 extends D7 {
    public final boolean x;
    public String y;
    public boolean z;

    public final void b() {
        this.z = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(String str, String str2, E7 e7, String str3, boolean z) {
        super(str, str2, "WEBVIEW", e7, 16);
        wh.p.g(str, "assetId");
        wh.p.g(str2, "assetName");
        wh.p.g(e7, "assetStyle");
        wh.p.g(str3, "textValue");
        this.x = z;
        ((D7) this).e = str3;
    }

    public final void e(String str) {
        this.y = str;
    }
}
