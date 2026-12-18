package com.apm.insight.b;

import android.os.SystemClock;
import com.apm.insight.runtime.m;

/* JADX INFO: compiled from: ANRThread.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c {
    private static long b;
    private final b a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27c = false;
    private final Runnable d;

    public static boolean c() {
        return SystemClock.uptimeMillis() - b <= 15000;
    }

    public final void b() {
        this.f27c = true;
    }

    public c(b bVar) {
        Runnable runnable = new Runnable() { // from class: com.apm.insight.b.c.1
            @Override // java.lang.Runnable
            public final void run() {
                if (c.this.f27c) {
                    return;
                }
                c.this.a.d();
                long unused = c.b = SystemClock.uptimeMillis();
                if (com.apm.insight.runtime.i.a().b()) {
                    m.a().a(c.this.d, 500L);
                } else {
                    m.a().a(c.this.d, 500L);
                }
                com.apm.insight.runtime.b.a(c.b);
            }
        };
        this.d = runnable;
        this.a = bVar;
        m.a().a(runnable, 5000L);
    }

    public final void a() {
        if (this.f27c) {
            return;
        }
        m.a().a(this.d, 5000L);
    }
}
