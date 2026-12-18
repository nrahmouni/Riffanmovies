package com.applovin.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class r5 {
    private static final ExecutorService o = Executors.newFixedThreadPool(4);
    private final com.applovin.impl.sdk.k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f153c;
    private final ScheduledThreadPoolExecutor d;
    private final ScheduledThreadPoolExecutor e;
    private final ScheduledThreadPoolExecutor f;
    private final ScheduledThreadPoolExecutor g;
    private final ScheduledThreadPoolExecutor h;
    private final ScheduledThreadPoolExecutor i;
    private final Map j = new HashMap();
    private final List k = new ArrayList(5);
    private final Object l = new Object();
    private boolean m;
    private boolean n;

    public enum b {
        CORE,
        CACHING,
        MEDIATION,
        TIMEOUT,
        OTHER
    }

    public class c implements ThreadFactory {
        private final String a;

        public class a implements Thread.UncaughtExceptionHandler {
            public a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                com.applovin.impl.sdk.o unused = r5.this.f152b;
                if (com.applovin.impl.sdk.o.a()) {
                    r5.this.f152b.a("TaskManager", "Caught unhandled exception", th);
                }
            }
        }

        public c(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:" + this.a);
            thread.setDaemon(true);
            thread.setPriority(((Integer) r5.this.a.a(l4.O)).intValue());
            thread.setUncaughtExceptionHandler(new a());
            return thread;
        }
    }

    public static class d implements Runnable {
        private final com.applovin.impl.sdk.k a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.applovin.impl.sdk.o f158c;
        private final w4 d;
        private final b e;

        @Override // java.lang.Runnable
        public void run() {
            try {
                k0.a();
                if (!this.a.E0() || this.d.d()) {
                    ScheduledFuture scheduledFutureB = this.d.b(Thread.currentThread(), ((Long) this.a.a(l4.w)).longValue());
                    this.d.run();
                    if (scheduledFutureB != null) {
                        scheduledFutureB.cancel(false);
                    }
                } else {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f158c.d(this.f157b, "Task re-scheduled...");
                    }
                    this.a.q0().a(this.d, this.e, 2000L);
                }
                if (com.applovin.impl.sdk.o.a()) {
                    this.f158c.d(this.f157b, this.e + " queue finished task " + this.d.c());
                }
            } catch (Throwable th) {
                try {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f158c.a(this.f157b, "Task failed execution", th);
                    }
                    this.d.a(th);
                } finally {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f158c.d(this.f157b, this.e + " queue finished task " + this.d.c());
                    }
                }
            }
        }

        public d(com.applovin.impl.sdk.k kVar, w4 w4Var, b bVar) {
            this.a = kVar;
            this.f158c = kVar.O();
            this.f157b = w4Var.c();
            this.d = w4Var;
            this.e = bVar;
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.CACHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.MEDIATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.TIMEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void a(w4 w4Var, b bVar) {
        a(w4Var, bVar, 0L);
    }

    public ScheduledFuture b(w4 w4Var, b bVar, long j) {
        return this.n ? a(new d(this.a, w4Var, bVar)).schedule(w4Var, j, TimeUnit.MILLISECONDS) : this.f153c.schedule(w4Var, j, TimeUnit.MILLISECONDS);
    }

    public Executor c() {
        return this.n ? this.e : this.d;
    }

    public boolean d() {
        return this.m;
    }

    public void e() {
        synchronized (this.l) {
            this.m = true;
            for (d dVar : this.k) {
                a(dVar.d, dVar.e);
            }
            this.k.clear();
        }
    }

    public void f() {
        synchronized (this.l) {
            this.m = false;
        }
    }

    public r5(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.f152b = kVar.O();
        this.n = ((Boolean) kVar.a(l4.R)).booleanValue();
        this.f153c = a("auxiliary_operations", ((Integer) kVar.a(l4.M)).intValue());
        this.d = a("shared_thread_pool", ((Integer) kVar.a(l4.L)).intValue());
        this.e = a("core", ((Integer) kVar.a(l4.S)).intValue());
        this.g = a("caching", ((Integer) kVar.a(l4.T)).intValue());
        this.h = a("mediation", ((Integer) kVar.a(l4.U)).intValue());
        this.f = a("timeout", ((Integer) kVar.a(l4.V)).intValue());
        this.i = a("other", ((Integer) kVar.a(l4.W)).intValue());
    }

    public void a(w4 w4Var, b bVar, long j) {
        a(w4Var, bVar, j, false);
    }

    public void a(w4 w4Var, b bVar, long j, boolean z) {
        if (w4Var == null) {
            throw new IllegalArgumentException("No task specified");
        }
        if (j >= 0) {
            d dVar = new d(this.a, w4Var, bVar);
            if (!b(dVar)) {
                a(dVar, j, z);
                return;
            } else {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f152b.d(w4Var.c(), "Task execution delayed until after init");
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException("Invalid delay (millis) specified: " + j);
    }

    public ExecutorService b() {
        return this.n ? this.g : o;
    }

    private boolean b(d dVar) {
        if (dVar.d.d()) {
            return false;
        }
        synchronized (this.l) {
            if (this.m) {
                return false;
            }
            this.k.add(dVar);
            return true;
        }
    }

    public void a(Runnable runnable, b bVar) {
        if (this.n) {
            com.applovin.impl.sdk.k kVar = this.a;
            d dVar = new d(kVar, new f6(kVar, "auxiliaryOperation", runnable), bVar);
            a(dVar).submit(dVar);
            return;
        }
        this.f153c.submit(runnable);
    }

    public ExecutorService a() {
        return this.n ? this.i : this.f153c;
    }

    public void a(w4 w4Var) {
        if (w4Var != null) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.n ? this.e : this.d;
            try {
                if (a7.h()) {
                    scheduledThreadPoolExecutor.submit(new d(this.a, w4Var, b.CORE));
                    return;
                }
                ScheduledFuture scheduledFutureB = w4Var.b(Thread.currentThread(), ((Long) this.a.a(l4.w)).longValue());
                w4Var.run();
                if (scheduledFutureB != null) {
                    scheduledFutureB.cancel(false);
                    return;
                }
                return;
            } catch (Throwable th) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f152b.a(w4Var.c(), "Task failed execution", th);
                }
                w4Var.a(th);
                return;
            }
        }
        throw new IllegalArgumentException("No task specified");
    }

    public void a(w4 w4Var, a3 a3Var) {
        String strB = a3Var.b();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA = (ScheduledThreadPoolExecutor) this.j.get(strB);
        if (scheduledThreadPoolExecutorA == null) {
            scheduledThreadPoolExecutorA = a(strB, 1);
            this.j.put(strB, scheduledThreadPoolExecutorA);
        }
        scheduledThreadPoolExecutorA.submit(new d(this.a, w4Var, b.MEDIATION));
    }

    private void a(d dVar, long j, boolean z) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA = this.n ? a(dVar) : this.d;
        if (j <= 0) {
            scheduledThreadPoolExecutorA.submit(dVar);
        } else if (z) {
            c0.a(j, this.a, new cd(scheduledThreadPoolExecutorA, dVar));
        } else {
            scheduledThreadPoolExecutorA.schedule(dVar, j, TimeUnit.MILLISECONDS);
        }
    }

    private ScheduledThreadPoolExecutor a(d dVar) {
        int i = a.a[dVar.e.ordinal()];
        if (i == 1) {
            return this.e;
        }
        if (i == 2) {
            return this.g;
        }
        if (i == 3) {
            return this.h;
        }
        if (i != 4) {
            return this.i;
        }
        return this.f;
    }

    private ScheduledThreadPoolExecutor a(String str, int i) {
        return new ScheduledThreadPoolExecutor(i, new c(str));
    }
}
