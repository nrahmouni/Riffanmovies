package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class lg implements zu {
    private static boolean c;
    private static final ck e;
    private static final ck f;
    private static final ck g;
    public static final lg a = new lg();
    private static final Handler b = new Handler(Looper.getMainLooper());
    private static final ih.h d = kotlin.b.b(a.a);

    public static final class a extends Lambda implements vh.a<mr> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final mr invoke() {
            return new mr(0, null, null, 7, null);
        }
    }

    static {
        ck ckVar = new ck("isadplayer-background");
        ckVar.start();
        ckVar.a();
        e = ckVar;
        ck ckVar2 = new ck("isadplayer-publisher-callbacks");
        ckVar2.start();
        ckVar2.a();
        f = ckVar2;
        ck ckVar3 = new ck("isadplayer-release");
        ckVar3.start();
        ckVar3.a();
        g = ckVar3;
    }

    private lg() {
    }

    public static /* synthetic */ void a(lg lgVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        lgVar.b(runnable, j);
    }

    private final mr b() {
        return (mr) d.getValue();
    }

    public static /* synthetic */ void b(lg lgVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        lgVar.c(runnable, j);
    }

    public static /* synthetic */ void c(lg lgVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        lgVar.d(runnable, j);
    }

    private final boolean f(Runnable runnable) {
        return c && b().getQueue().contains(runnable);
    }

    public final Looper a() {
        return e.getLooper();
    }

    @Override // com.ironsource.zu
    public void a(Runnable runnable) {
        wh.p.g(runnable, a9.h.h);
        c(this, runnable, 0L, 2, null);
    }

    @Override // com.ironsource.zu
    public void a(Runnable runnable, long j) {
        wh.p.g(runnable, a9.h.h);
        if (c) {
            b().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } else {
            g.a(runnable, j);
        }
    }

    public final void a(boolean z) {
        c = z;
    }

    public final void b(Runnable runnable) {
        wh.p.g(runnable, a9.h.h);
        a(this, runnable, 0L, 2, (Object) null);
    }

    public final void b(Runnable runnable, long j) {
        wh.p.g(runnable, a9.h.h);
        e.a(runnable, j);
    }

    public final ThreadPoolExecutor c() {
        return b();
    }

    public final void c(Runnable runnable) {
        wh.p.g(runnable, a9.h.h);
        b(this, runnable, 0L, 2, null);
    }

    public final void c(Runnable runnable, long j) {
        wh.p.g(runnable, a9.h.h);
        f.a(runnable, j);
    }

    public final void d(Runnable runnable) {
        wh.p.g(runnable, a9.h.h);
        c(this, runnable, 0L, 2, null);
    }

    public final void d(Runnable runnable, long j) {
        wh.p.g(runnable, a9.h.h);
        b.postDelayed(runnable, j);
    }

    public final boolean d() {
        return c;
    }

    public final void e(Runnable runnable) {
        wh.p.g(runnable, a9.h.h);
        if (f(runnable)) {
            b().remove(runnable);
        } else {
            g.b(runnable);
        }
    }
}
