package com.google.common.util.concurrent;

import com.ironsource.a9;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import k5.l;
import o5.i;
import o5.j;
import o5.k;

/* JADX INFO: compiled from: MoreExecutors.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c {

    /* JADX INFO: compiled from: MoreExecutors.java */
    public static class a extends o5.a {
        public final ExecutorService a;

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.a.awaitTermination(j, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            return this.a.shutdownNow();
        }

        public final String toString() {
            return super.toString() + a9.i.d + this.a + a9.i.e;
        }

        public a(ExecutorService executorService) {
            this.a = (ExecutorService) l.m(executorService);
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    public static final class b extends a implements ScheduledExecutorService {
        public final ScheduledExecutorService b;

        /* JADX INFO: compiled from: MoreExecutors.java */
        public static final class a<V> extends com.google.common.util.concurrent.b.a<V> implements j<V> {
            public final ScheduledFuture<?> b;

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
            public int compareTo(Delayed delayed) {
                return this.b.compareTo(delayed);
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.b.getDelay(timeUnit);
            }

            public a(i<V> iVar, ScheduledFuture<?> scheduledFuture) {
                super(iVar);
                this.b = scheduledFuture;
            }

            @Override // java.util.concurrent.Future
            public boolean cancel(boolean z) {
                boolean zCancel = super.cancel(z);
                if (zCancel) {
                    this.b.cancel(z);
                }
                return zCancel;
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.c$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MoreExecutors.java */
        public static final class RunnableC0000b extends AbstractFuture.i<Void> implements Runnable {
            public final Runnable h;

            public String B() {
                return "task=[" + this.h + a9.i.e;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.h.run();
                } catch (Throwable th) {
                    G(th);
                    throw th;
                }
            }

            public RunnableC0000b(Runnable runnable) {
                this.h = (Runnable) l.m(runnable);
            }
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public j<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            TrustedListenableFutureTask trustedListenableFutureTaskJ = TrustedListenableFutureTask.J(runnable, null);
            return new a(trustedListenableFutureTaskJ, this.b.schedule(trustedListenableFutureTaskJ, j, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public j<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            RunnableC0000b runnableC0000b = new RunnableC0000b(runnable);
            return new a(runnableC0000b, this.b.scheduleAtFixedRate(runnableC0000b, j, j2, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public j<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            RunnableC0000b runnableC0000b = new RunnableC0000b(runnable);
            return new a(runnableC0000b, this.b.scheduleWithFixedDelay(runnableC0000b, j, j2, timeUnit));
        }

        public b(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.b = (ScheduledExecutorService) l.m(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public <V> j<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
            TrustedListenableFutureTask trustedListenableFutureTaskK = TrustedListenableFutureTask.K(callable);
            return new a(trustedListenableFutureTaskK, this.b.schedule(trustedListenableFutureTaskK, j, timeUnit));
        }
    }

    public static Executor a() {
        return DirectExecutor.INSTANCE;
    }

    public static k b(ExecutorService executorService) {
        if (executorService instanceof k) {
            return (k) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new b((ScheduledExecutorService) executorService) : new a(executorService);
    }
}
