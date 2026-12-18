package xg;

import fg.s;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: TrampolineScheduler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class g extends s {
    public static final g b = new g();

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class a implements Runnable {
        public final Runnable a;
        public final c b;
        public final long c;

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.d) {
                return;
            }
            long jA = this.b.a(TimeUnit.MILLISECONDS);
            long j = this.c;
            if (j > jA) {
                try {
                    Thread.sleep(j - jA);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    bh.a.s(e);
                    return;
                }
            }
            if (this.b.d) {
                return;
            }
            this.a.run();
        }

        public a(Runnable runnable, c cVar, long j) {
            this.a = runnable;
            this.b = cVar;
            this.c = j;
        }
    }

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class b implements Comparable<b> {
        public final Runnable a;
        public final long b;
        public final int c;
        public volatile boolean d;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public int compareTo(b bVar) {
            int iB = ng.a.b(this.b, bVar.b);
            return iB == 0 ? ng.a.a(this.c, bVar.c) : iB;
        }

        public b(Runnable runnable, Long l2, int i) {
            this.a = runnable;
            this.b = l2.longValue();
            this.c = i;
        }
    }

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class c extends s.c {
        public final PriorityBlockingQueue<b> a = new PriorityBlockingQueue<>();
        public final AtomicInteger b = new AtomicInteger();
        public final AtomicInteger c = new AtomicInteger();
        public volatile boolean d;

        /* JADX INFO: compiled from: TrampolineScheduler.java */
        public final class a implements Runnable {
            public final b a;

            public a(b bVar) {
                this.a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d = true;
                c.this.a.remove(this.a);
            }
        }

        public void dispose() {
            this.d = true;
        }

        public jg.b b(Runnable runnable) {
            return e(runnable, a(TimeUnit.MILLISECONDS));
        }

        public jg.b c(Runnable runnable, long j, TimeUnit timeUnit) {
            long jA = a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return e(new a(runnable, this, jA), jA);
        }

        public jg.b e(Runnable runnable, long j) {
            if (this.d) {
                return EmptyDisposable.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.c.incrementAndGet());
            this.a.add(bVar);
            if (this.b.getAndIncrement() != 0) {
                return io.reactivex.disposables.a.c(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.d) {
                b bVarPoll = this.a.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!bVarPoll.d) {
                    bVarPoll.a.run();
                }
            }
            this.a.clear();
            return EmptyDisposable.INSTANCE;
        }

        public boolean isDisposed() {
            return this.d;
        }
    }

    public static g f() {
        return b;
    }

    public s.c a() {
        return new c();
    }

    public jg.b c(Runnable runnable) {
        bh.a.u(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    public jg.b d(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            bh.a.u(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            bh.a.s(e);
        }
        return EmptyDisposable.INSTANCE;
    }
}
