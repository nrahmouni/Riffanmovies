package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class C0017b extends z3 {
    public final long b;
    public final RunnableC0016a c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;
    public final Handler f;
    public ScheduledExecutorService g;

    public static final StackTraceElement[] a(C0017b c0017b) {
        c0017b.getClass();
        return Looper.getMainLooper().getThread().getStackTrace();
    }

    public static final void b(C0017b c0017b) {
        wh.p.g(c0017b, "this$0");
        if (c0017b.d.getAndSet(true)) {
            return;
        }
        ScheduledExecutorService scheduledExecutorService = c0017b.g;
        if (scheduledExecutorService == null || scheduledExecutorService.scheduleAtFixedRate(c0017b.c, 0L, c0017b.b, TimeUnit.MILLISECONDS) == null) {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new p5("ANRWatchDog"));
            c0017b.g = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            if (scheduledExecutorServiceNewSingleThreadScheduledExecutor != null) {
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(c0017b.c, 0L, c0017b.b, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0017b(long j, A3 a3) {
        super(a3);
        wh.p.g(a3, "listener");
        this.b = j;
        this.c = new RunnableC0016a(this);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new Handler(Looper.getMainLooper());
    }

    public final void a() {
        z6.m4 m4Var = new z6.m4(this);
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        wh.p.g(m4Var, "runnable");
        Xc.a.execute(m4Var);
    }

    public final void b() {
        if (this.d.getAndSet(false)) {
            this.d.set(false);
            this.e.set(false);
            ScheduledExecutorService scheduledExecutorService = this.g;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            this.g = null;
        }
    }
}
