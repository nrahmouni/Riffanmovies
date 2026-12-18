package xg;

import fg.s;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: IoScheduler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c extends s {
    public static final RxThreadFactory d;
    public static final RxThreadFactory e;
    public static final TimeUnit f = TimeUnit.SECONDS;
    public static final C0034c g;
    public static final a h;
    public final ThreadFactory b;
    public final AtomicReference<a> c;

    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class a implements Runnable {
        public final long a;
        public final ConcurrentLinkedQueue<C0034c> b;
        public final jg.a c;
        public final ScheduledExecutorService d;
        public final Future<?> e;
        public final ThreadFactory f;

        public void a() {
            if (this.b.isEmpty()) {
                return;
            }
            long jD = d();
            for (C0034c c0034c : this.b) {
                if (c0034c.i() > jD) {
                    return;
                }
                if (this.b.remove(c0034c)) {
                    this.c.a(c0034c);
                }
            }
        }

        public C0034c c() {
            if (this.c.isDisposed()) {
                return c.g;
            }
            while (!this.b.isEmpty()) {
                C0034c c0034cPoll = this.b.poll();
                if (c0034cPoll != null) {
                    return c0034cPoll;
                }
            }
            C0034c c0034c = new C0034c(this.f);
            this.c.b(c0034c);
            return c0034c;
        }

        public void f() {
            this.c.dispose();
            Future<?> future = this.e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        public a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            long nanos;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            if (timeUnit != null) {
                nanos = timeUnit.toNanos(j);
            } else {
                nanos = 0;
            }
            long j2 = nanos;
            this.a = j2;
            this.b = new ConcurrentLinkedQueue<>();
            this.c = new jg.a();
            this.f = threadFactory;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = null;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, c.e);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, j2, j2, TimeUnit.NANOSECONDS);
            } else {
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.d = scheduledExecutorServiceNewScheduledThreadPool;
            this.e = scheduledFutureScheduleWithFixedDelay;
        }

        public long d() {
            return System.nanoTime();
        }

        public void e(C0034c c0034c) {
            c0034c.j(d() + this.a);
            this.b.offer(c0034c);
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }
    }

    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class b extends s.c {
        public final a b;
        public final C0034c c;
        public final AtomicBoolean d = new AtomicBoolean();
        public final jg.a a = new jg.a();

        public jg.b c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.a.isDisposed() ? EmptyDisposable.INSTANCE : this.c.e(runnable, j, timeUnit, this.a);
        }

        public void dispose() {
            if (this.d.compareAndSet(false, true)) {
                this.a.dispose();
                this.b.e(this.c);
            }
        }

        public boolean isDisposed() {
            return this.d.get();
        }

        public b(a aVar) {
            this.b = aVar;
            this.c = aVar.c();
        }
    }

    /* JADX INFO: renamed from: xg.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class C0034c extends io.reactivex.internal.schedulers.a {
        public long c;

        public long i() {
            return this.c;
        }

        public void j(long j) {
            this.c = j;
        }

        public C0034c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.c = 0L;
        }
    }

    public c() {
        this(d);
    }

    static {
        C0034c c0034c = new C0034c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        g = c0034c;
        c0034c.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxCachedThreadScheduler", iMax);
        d = rxThreadFactory;
        e = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax);
        a aVar = new a(0L, null, rxThreadFactory);
        h = aVar;
        aVar.f();
    }

    public c(ThreadFactory threadFactory) {
        this.b = threadFactory;
        this.c = new AtomicReference<>(h);
        f();
    }

    public s.c a() {
        return new b(this.c.get());
    }

    public void f() {
        a aVar = new a(60L, f, this.b);
        if (androidx.lifecycle.e.a(this.c, h, aVar)) {
            return;
        }
        aVar.f();
    }
}
