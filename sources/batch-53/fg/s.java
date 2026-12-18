package fg;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class s {
    public static final long a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15L).longValue());

    /* JADX INFO: compiled from: Scheduler.java */
    public static final class a implements jg.b, Runnable {
        public final Runnable a;
        public final c b;
        public Thread c;

        @Override // jg.b
        public void dispose() {
            if (this.c == Thread.currentThread()) {
                c cVar = this.b;
                if (cVar instanceof io.reactivex.internal.schedulers.a) {
                    ((io.reactivex.internal.schedulers.a) cVar).h();
                    return;
                }
            }
            this.b.dispose();
        }

        @Override // jg.b
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        public a(Runnable runnable, c cVar) {
            this.a = runnable;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c = Thread.currentThread();
            try {
                this.a.run();
            } finally {
                dispose();
                this.c = null;
            }
        }
    }

    /* JADX INFO: compiled from: Scheduler.java */
    public static final class b implements jg.b, Runnable {
        public final Runnable a;
        public final c b;
        public volatile boolean c;

        @Override // jg.b
        public void dispose() {
            this.c = true;
            this.b.dispose();
        }

        @Override // jg.b
        public boolean isDisposed() {
            return this.c;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c) {
                return;
            }
            try {
                this.a.run();
            } catch (Throwable th) {
                kg.a.b(th);
                this.b.dispose();
                throw ExceptionHelper.d(th);
            }
        }

        public b(Runnable runnable, c cVar) {
            this.a = runnable;
            this.b = cVar;
        }
    }

    /* JADX INFO: compiled from: Scheduler.java */
    public static abstract class c implements jg.b {

        /* JADX INFO: compiled from: Scheduler.java */
        public final class a implements Runnable {
            public final Runnable a;
            public final SequentialDisposable b;
            public final long c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f106d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public long f107e;
            public long f;

            public a(long j, Runnable runnable, long j2, SequentialDisposable sequentialDisposable, long j3) {
                this.a = runnable;
                this.b = sequentialDisposable;
                this.c = j3;
                this.f107e = j2;
                this.f = j;
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0034 */
            @Override // java.lang.Runnable
            public void run() {
                long j;
                this.a.run();
                if (this.b.isDisposed()) {
                    return;
                }
                c cVar = c.this;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long jA = cVar.a(timeUnit);
                long j2 = s.a;
                long j3 = jA + j2;
                long j4 = this.f107e;
                if (j3 >= j4) {
                    long j5 = this.c;
                    if (jA >= j4 + j5 + j2) {
                        long j6 = this.c;
                        long j7 = jA + j6;
                        long j8 = this.f106d + 1;
                        this.f106d = j8;
                        this.f = j7 - (j6 * j8);
                        j = j7;
                    } else {
                        long j9 = this.f;
                        long j10 = this.f106d + 1;
                        this.f106d = j10;
                        j = j9 + (j10 * j5);
                    }
                } else {
                    long j11 = this.c;
                    long j12 = jA + j11;
                    long j13 = this.f106d + 1;
                    this.f106d = j13;
                    this.f = j12 - (j11 * j13);
                    j = j12;
                }
                this.f107e = jA;
                this.b.replace(c.this.c(this, j - jA, timeUnit));
            }
        }

        public abstract jg.b c(Runnable runnable, long j, TimeUnit timeUnit);

        public jg.b b(Runnable runnable) {
            return c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public jg.b d(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            Runnable runnableU = bh.a.u(runnable);
            long nanos = timeUnit.toNanos(j2);
            long jA = a(TimeUnit.NANOSECONDS);
            jg.b bVarC = c(new a(jA + timeUnit.toNanos(j), runnableU, jA, sequentialDisposable2, nanos), j, timeUnit);
            if (bVarC == EmptyDisposable.INSTANCE) {
                return bVarC;
            }
            sequentialDisposable.replace(bVarC);
            return sequentialDisposable2;
        }

        public long a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }
    }

    public abstract c a();

    public jg.b c(Runnable runnable) {
        return d(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public long b(TimeUnit timeUnit) {
        return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    public jg.b d(Runnable runnable, long j, TimeUnit timeUnit) {
        c cVarA = a();
        a aVar = new a(bh.a.u(runnable), cVarA);
        cVarA.c(aVar, j, timeUnit);
        return aVar;
    }

    public jg.b e(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        c cVarA = a();
        b bVar = new b(bh.a.u(runnable), cVarA);
        jg.b bVarD = cVarA.d(bVar, j, j2, timeUnit);
        if (bVarD == EmptyDisposable.INSTANCE) {
            return bVarD;
        }
        return bVar;
    }
}
