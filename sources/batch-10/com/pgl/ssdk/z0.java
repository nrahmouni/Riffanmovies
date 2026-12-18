package com.pgl.ssdk;

import android.os.HandlerThread;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class z0 {
    private final c1<a1> a;
    private d1 b;

    public static class b {
        private static final z0 a = new z0();
    }

    public static z0 a() {
        return b.a;
    }

    public d1 b() {
        if (this.b == null) {
            synchronized (z0.class) {
                if (this.b == null) {
                    this.b = a("ssdk_net_handler");
                }
            }
        }
        return this.b;
    }

    private z0() {
        this.a = c1.a(2);
    }

    public d1 a(String str) {
        return b(null, str);
    }

    public d1 c() {
        if (this.b == null) {
            synchronized (z0.class) {
                if (this.b == null) {
                    this.b = a("ssdk_handler");
                }
            }
        }
        return this.b;
    }

    private a1 a(d1.a aVar, String str) {
        try {
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.start();
            return new a1(handlerThread, aVar);
        } catch (Throwable unused) {
            return null;
        }
    }

    public d1 b(d1.a aVar, String str) {
        a1 a1Var = (a1) this.a.a();
        if (a1Var != null) {
            a1Var.a(aVar);
            a1Var.a(str);
            return a1Var;
        }
        return a(aVar, str);
    }
}
