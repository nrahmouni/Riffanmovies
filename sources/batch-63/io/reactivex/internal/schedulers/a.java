package io.reactivex.internal.schedulers;

import fg.s;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import xg.f;

/* JADX INFO: compiled from: NewThreadWorker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a extends s.c {
    public final ScheduledExecutorService a;
    public volatile boolean b;

    public jg.b b(Runnable runnable) {
        return c(runnable, 0L, null);
    }

    public jg.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
        return this.b ? EmptyDisposable.INSTANCE : e(runnable, j2, timeUnit, null);
    }

    public void dispose() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdownNow();
    }

    public jg.b f(Runnable runnable, long j2, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(bh.a.u(runnable));
        try {
            scheduledDirectTask.setFuture(j2 <= 0 ? this.a.submit(scheduledDirectTask) : this.a.schedule(scheduledDirectTask, j2, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            bh.a.s(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    public void h() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdown();
    }

    public boolean isDisposed() {
        return this.b;
    }

    public a(ThreadFactory threadFactory) {
        this.a = f.a(threadFactory);
    }

    public ScheduledRunnable e(Runnable runnable, long j2, TimeUnit timeUnit, mg.a aVar) {
        Future<?> futureSchedule;
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(bh.a.u(runnable), aVar);
        if (aVar != null && !aVar.b(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            if (j2 <= 0) {
                futureSchedule = this.a.submit((Callable) scheduledRunnable);
            } else {
                futureSchedule = this.a.schedule((Callable) scheduledRunnable, j2, timeUnit);
            }
            scheduledRunnable.setFuture(futureSchedule);
        } catch (RejectedExecutionException e) {
            if (aVar != null) {
                aVar.a(scheduledRunnable);
            }
            bh.a.s(e);
        }
        return scheduledRunnable;
    }

    public jg.b g(Runnable runnable, long j2, long j4, TimeUnit timeUnit) {
        Future futureSchedule;
        Runnable runnableU = bh.a.u(runnable);
        if (j4 <= 0) {
            xg.b bVar = new xg.b(runnableU, this.a);
            try {
                if (j2 <= 0) {
                    futureSchedule = this.a.submit(bVar);
                } else {
                    futureSchedule = this.a.schedule(bVar, j2, timeUnit);
                }
                bVar.a(futureSchedule);
                return bVar;
            } catch (RejectedExecutionException e) {
                bh.a.s(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableU);
        try {
            scheduledDirectPeriodicTask.setFuture(this.a.scheduleAtFixedRate(scheduledDirectPeriodicTask, j2, j4, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e2) {
            bh.a.s(e2);
            return EmptyDisposable.INSTANCE;
        }
    }
}
