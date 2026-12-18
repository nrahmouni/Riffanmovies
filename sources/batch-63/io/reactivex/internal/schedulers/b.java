package io.reactivex.internal.schedulers;

import fg.s;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import xg.f;

/* JADX INFO: compiled from: SingleScheduler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b extends s {
    public static final RxThreadFactory d;
    public static final ScheduledExecutorService e;
    public final ThreadFactory b;
    public final AtomicReference<ScheduledExecutorService> c;

    /* JADX INFO: compiled from: SingleScheduler.java */
    public static final class a extends s.c {
        public final ScheduledExecutorService a;
        public final jg.a b = new jg.a();
        public volatile boolean c;

        public jg.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
            if (this.c) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(bh.a.u(runnable), this.b);
            this.b.b(scheduledRunnable);
            try {
                scheduledRunnable.setFuture(j2 <= 0 ? this.a.submit((Callable) scheduledRunnable) : this.a.schedule((Callable) scheduledRunnable, j2, timeUnit));
                return scheduledRunnable;
            } catch (RejectedExecutionException e) {
                dispose();
                bh.a.s(e);
                return EmptyDisposable.INSTANCE;
            }
        }

        public void dispose() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.dispose();
        }

        public boolean isDisposed() {
            return this.c;
        }

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.a = scheduledExecutorService;
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        e = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        d = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public b() {
        this(d);
    }

    public b(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.c = atomicReference;
        this.b = threadFactory;
        atomicReference.lazySet(f(threadFactory));
    }

    public s.c a() {
        return new a(this.c.get());
    }

    public jg.b d(Runnable runnable, long j2, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(bh.a.u(runnable));
        try {
            scheduledDirectTask.setFuture(j2 <= 0 ? this.c.get().submit(scheduledDirectTask) : this.c.get().schedule(scheduledDirectTask, j2, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e2) {
            bh.a.s(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    public static ScheduledExecutorService f(ThreadFactory threadFactory) {
        return f.a(threadFactory);
    }

    public jg.b e(Runnable runnable, long j2, long j4, TimeUnit timeUnit) {
        Future futureSchedule;
        Runnable runnableU = bh.a.u(runnable);
        if (j4 <= 0) {
            ScheduledExecutorService scheduledExecutorService = this.c.get();
            xg.b bVar = new xg.b(runnableU, scheduledExecutorService);
            try {
                if (j2 <= 0) {
                    futureSchedule = scheduledExecutorService.submit(bVar);
                } else {
                    futureSchedule = scheduledExecutorService.schedule(bVar, j2, timeUnit);
                }
                bVar.a(futureSchedule);
                return bVar;
            } catch (RejectedExecutionException e2) {
                bh.a.s(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableU);
        try {
            scheduledDirectPeriodicTask.setFuture(this.c.get().scheduleAtFixedRate(scheduledDirectPeriodicTask, j2, j4, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e3) {
            bh.a.s(e3);
            return EmptyDisposable.INSTANCE;
        }
    }
}
