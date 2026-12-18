package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class f8 {
    public static g8 a() {
        synchronized (g8.d) {
            g8 g8Var = g8.e;
            if (g8Var == null) {
                return new g8();
            }
            g8.e = g8Var.c;
            g8Var.c = null;
            g8.f--;
            return g8Var;
        }
    }
}
