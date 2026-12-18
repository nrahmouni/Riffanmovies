package io.reactivex.processors;

import ch.a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import mm.b;
import mm.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class UnicastProcessor<T> extends a<T> {
    public final wg.a<T> b;
    public final AtomicReference<Runnable> c;
    public final boolean d;
    public volatile boolean e;
    public Throwable f;
    public final AtomicReference<b<? super T>> g;
    public volatile boolean h;
    public final AtomicBoolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final BasicIntQueueSubscription<T> f5j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicLong f6k;
    public boolean l;

    public final class UnicastQueueSubscription extends BasicIntQueueSubscription<T> {
        private static final long serialVersionUID = -4896760517184205454L;

        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            UnicastProcessor.this.l = true;
            return 2;
        }

        public UnicastQueueSubscription() {
        }

        public void cancel() {
            if (UnicastProcessor.this.h) {
                return;
            }
            UnicastProcessor.this.h = true;
            UnicastProcessor.this.u();
            UnicastProcessor unicastProcessor = UnicastProcessor.this;
            if (unicastProcessor.l || unicastProcessor.f5j.getAndIncrement() != 0) {
                return;
            }
            UnicastProcessor.this.b.clear();
            UnicastProcessor.this.g.lazySet(null);
        }

        public void clear() {
            UnicastProcessor.this.b.clear();
        }

        public boolean isEmpty() {
            return UnicastProcessor.this.b.isEmpty();
        }

        public T poll() {
            return (T) UnicastProcessor.this.b.poll();
        }

        public void request(long j2) {
            if (SubscriptionHelper.validate(j2)) {
                yg.b.a(UnicastProcessor.this.f6k, j2);
                UnicastProcessor.this.v();
            }
        }
    }

    public UnicastProcessor(int i) {
        this(i, null, true);
    }

    public UnicastProcessor(int i, Runnable runnable, boolean z) {
        this.b = new wg.a<>(ng.a.f(i, "capacityHint"));
        this.c = new AtomicReference<>(runnable);
        this.d = z;
        this.g = new AtomicReference<>();
        this.i = new AtomicBoolean();
        this.f5j = new UnicastQueueSubscription();
        this.f6k = new AtomicLong();
    }

    public static <T> UnicastProcessor<T> t(int i) {
        return new UnicastProcessor<>(i);
    }

    public void n(b<? super T> bVar) {
        if (this.i.get() || !this.i.compareAndSet(false, true)) {
            EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), bVar);
            return;
        }
        bVar.onSubscribe(this.f5j);
        this.g.set(bVar);
        if (this.h) {
            this.g.lazySet(null);
        } else {
            v();
        }
    }

    public void onComplete() {
        if (this.e || this.h) {
            return;
        }
        this.e = true;
        u();
        v();
    }

    public void onError(Throwable th) {
        ng.a.e(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.e || this.h) {
            bh.a.s(th);
            return;
        }
        this.f = th;
        this.e = true;
        u();
        v();
    }

    public void onNext(T t) {
        ng.a.e(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.e || this.h) {
            return;
        }
        this.b.offer(t);
        v();
    }

    public void onSubscribe(c cVar) {
        if (this.e || this.h) {
            cVar.cancel();
        } else {
            cVar.request(Long.MAX_VALUE);
        }
    }

    public boolean s(boolean z, boolean z2, boolean z3, b<? super T> bVar, wg.a<T> aVar) {
        if (this.h) {
            aVar.clear();
            this.g.lazySet(null);
            return true;
        }
        if (!z2) {
            return false;
        }
        if (z && this.f != null) {
            aVar.clear();
            this.g.lazySet(null);
            bVar.onError(this.f);
            return true;
        }
        if (!z3) {
            return false;
        }
        Throwable th = this.f;
        this.g.lazySet(null);
        if (th != null) {
            bVar.onError(th);
        } else {
            bVar.onComplete();
        }
        return true;
    }

    public void u() {
        Runnable andSet = this.c.getAndSet(null);
        if (andSet != null) {
            andSet.run();
        }
    }

    public void v() {
        if (this.f5j.getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        b<? super T> bVar = this.g.get();
        while (bVar == null) {
            iAddAndGet = this.f5j.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                bVar = this.g.get();
            }
        }
        if (this.l) {
            w(bVar);
        } else {
            x(bVar);
        }
    }

    public void w(b<? super T> bVar) {
        wg.a<T> aVar = this.b;
        int iAddAndGet = 1;
        boolean z = !this.d;
        while (!this.h) {
            boolean z2 = this.e;
            if (z && z2 && this.f != null) {
                aVar.clear();
                this.g.lazySet(null);
                bVar.onError(this.f);
                return;
            }
            bVar.onNext(null);
            if (z2) {
                this.g.lazySet(null);
                Throwable th = this.f;
                if (th != null) {
                    bVar.onError(th);
                    return;
                } else {
                    bVar.onComplete();
                    return;
                }
            }
            iAddAndGet = this.f5j.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        aVar.clear();
        this.g.lazySet(null);
    }

    public void x(b<? super T> bVar) {
        long j2;
        wg.a<T> aVar = this.b;
        boolean z = true;
        boolean z2 = !this.d;
        int iAddAndGet = 1;
        while (true) {
            long j4 = this.f6k.get();
            long j5 = 0;
            while (true) {
                if (j4 == j5) {
                    j2 = j5;
                    break;
                }
                boolean z3 = this.e;
                Object objPoll = aVar.poll();
                boolean z4 = objPoll == null ? z : false;
                j2 = j5;
                if (s(z2, z3, z4, bVar, aVar)) {
                    return;
                }
                if (z4) {
                    break;
                }
                bVar.onNext(objPoll);
                j5 = 1 + j2;
                z = true;
            }
            if (j4 == j5 && s(z2, this.e, aVar.isEmpty(), bVar, aVar)) {
                return;
            }
            if (j2 != 0 && j4 != Long.MAX_VALUE) {
                this.f6k.addAndGet(-j2);
            }
            iAddAndGet = this.f5j.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                z = true;
            }
        }
    }
}
