package com.mbridge.msdk.foundation.same;

/* JADX INFO: compiled from: MBridgeRefactor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b {
    private static volatile b b;
    private Boolean a = null;

    public static b b() {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new b();
                }
            }
        }
        return b;
    }

    public Boolean a() {
        return this.a;
    }

    private b() {
    }
}
