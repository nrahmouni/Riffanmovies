package kotlinx.coroutines;

import hi.d1;
import hi.f2;
import hi.n;
import hi.p1;
import hi.u0;
import hi.v0;
import hi.w0;
import ih.s;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g extends ExecutorCoroutineDispatcher implements d {
    public final Executor b;

    public boolean equals(Object obj) {
        return (obj instanceof g) && ((g) obj).r() == r();
    }

    public Executor r() {
        return this.b;
    }

    public final void v(kotlin.coroutines.d dVar, RejectedExecutionException rejectedExecutionException) {
        p1.c(dVar, d1.a("The task was rejected", rejectedExecutionException));
    }

    public final ScheduledFuture<?> w(ScheduledExecutorService scheduledExecutorService, Runnable runnable, kotlin.coroutines.d dVar, long j4) {
        try {
            return scheduledExecutorService.schedule(runnable, j4, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            v(dVar, e);
            return null;
        }
    }

    public g(Executor executor) {
        this.b = executor;
        mi.c.a(r());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ExecutorService executorService;
        Executor executorR = r();
        if (executorR instanceof ExecutorService) {
            executorService = (ExecutorService) executorR;
        } else {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public void dispatch(kotlin.coroutines.d dVar, Runnable runnable) {
        try {
            Executor executorR = r();
            hi.c.a();
            executorR.execute(runnable);
        } catch (RejectedExecutionException e) {
            hi.c.a();
            v(dVar, e);
            u0.b().dispatch(dVar, runnable);
        }
    }

    public int hashCode() {
        return System.identityHashCode(r());
    }

    public w0 o(long j4, Runnable runnable, kotlin.coroutines.d dVar) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executorR = r();
        ScheduledFuture<?> scheduledFutureW = null;
        if (executorR instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executorR;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            scheduledFutureW = w(scheduledExecutorService, runnable, dVar, j4);
        }
        if (scheduledFutureW != null) {
            return new v0(scheduledFutureW);
        }
        return c.g.o(j4, runnable, dVar);
    }

    public void p(long j4, n<? super s> nVar) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executorR = r();
        ScheduledFuture<?> scheduledFutureW = null;
        if (executorR instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executorR;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            scheduledFutureW = w(scheduledExecutorService, new f2(this, nVar), nVar.getContext(), j4);
        }
        if (scheduledFutureW != null) {
            p1.e(nVar, scheduledFutureW);
        } else {
            c.g.p(j4, nVar);
        }
    }

    public String toString() {
        return r().toString();
    }
}
