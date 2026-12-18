package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: compiled from: NpthHandlerThread.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile p f133a;
    private static volatile Handler b;

    public static p a() {
        if (f133a == null) {
            b();
        }
        return f133a;
    }

    private static HandlerThread b() {
        if (f133a == null) {
            synchronized (m.class) {
                if (f133a == null) {
                    p pVar = new p("default_npth_thread");
                    f133a = pVar;
                    pVar.b();
                }
            }
        }
        return f133a.c();
    }
}
