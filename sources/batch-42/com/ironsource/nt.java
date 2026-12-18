package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class nt {
    private final String a;
    private final String b;

    public nt(String str, String str2) {
        wh.p.g(str, "identifier");
        wh.p.g(str2, "baseConst");
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a + '_' + this.b;
    }
}
