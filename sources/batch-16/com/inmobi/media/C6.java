package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class C6 {
    public static final B6 a(String str) {
        wh.p.g(str, "logLevel");
        if (fi.y.B(str, "DEBUG", true)) {
            return B6.DEBUG;
        }
        if (fi.y.B(str, "ERROR", true)) {
            return B6.ERROR;
        }
        if (fi.y.B(str, "INFO", true)) {
            return B6.INFO;
        }
        return fi.y.B(str, "STATE", true) ? B6.STATE : B6.ERROR;
    }
}
