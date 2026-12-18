package kotlinx.coroutines;

import hi.a1;
import hi.k2;
import hi.w0;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import wh.p;

/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c extends e implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final c g;
    public static final long h;

    public final synchronized void b0() {
        if (e0()) {
            debugStatus = 3;
            V();
            p.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final synchronized Thread c0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    public final synchronized boolean f0() {
        if (e0()) {
            return false;
        }
        debugStatus = 1;
        p.e(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    @Override // kotlinx.coroutines.e
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    static {
        Long l2;
        c cVar = new c();
        g = cVar;
        a1.A(cVar, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l2 = 1000L;
        }
        h = timeUnit.toNanos(l2.longValue());
    }

    @Override // kotlinx.coroutines.f
    public Thread K() {
        Thread thread = _thread;
        return thread == null ? c0() : thread;
    }

    public final boolean d0() {
        return debugStatus == 4;
    }

    public final boolean e0() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    public final void g0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zT;
        k2.a.d(this);
        hi.c.a();
        try {
            if (!f0()) {
                if (zT) {
                    return;
                } else {
                    return;
                }
            }
            long j4 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jF = F();
                if (jF == Long.MAX_VALUE) {
                    hi.c.a();
                    long jNanoTime = System.nanoTime();
                    if (j4 == Long.MAX_VALUE) {
                        j4 = h + jNanoTime;
                    }
                    long j5 = j4 - jNanoTime;
                    if (j5 <= 0) {
                        if (zT) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jF = ci.i.e(jF, j5);
                } else {
                    j4 = Long.MAX_VALUE;
                }
                if (jF > 0) {
                    if (e0()) {
                        if (zT) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        hi.c.a();
                        LockSupport.parkNanos(this, jF);
                    }
                }
            }
        } finally {
            _thread = null;
            b0();
            hi.c.a();
            if (!T()) {
                K();
            }
        }
    }

    @Override // kotlinx.coroutines.f
    public void M(long j4, e.c cVar) {
        g0();
    }

    @Override // kotlinx.coroutines.e
    public void R(Runnable runnable) {
        if (d0()) {
            g0();
        }
        super.R(runnable);
    }

    @Override // kotlinx.coroutines.e
    public w0 o(long j4, Runnable runnable, kotlin.coroutines.d dVar) {
        return Y(j4, runnable);
    }
}
