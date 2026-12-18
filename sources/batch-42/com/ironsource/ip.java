package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ip {
    private final String a;

    public ip(String str) {
        wh.p.g(str, "baseControllerUrl");
        this.a = str;
    }

    public final String a() {
        String str = this.a;
        String strSubstring = str.substring(0, fi.b0.o0(str, "/", 0, false, 6, null));
        wh.p.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
