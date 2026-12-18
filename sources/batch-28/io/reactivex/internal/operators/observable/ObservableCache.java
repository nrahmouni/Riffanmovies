package io.reactivex.internal.operators.observable;

import androidx.lifecycle.e;
import fg.k;
import fg.r;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import jg.b;
import yg.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ObservableCache<T> extends ug.a<T, T> {
    public final a<T> b;
    public final AtomicBoolean c;

    public static final class ReplayDisposable<T> extends AtomicInteger implements b {
        private static final long serialVersionUID = 7058506693698832024L;
        public volatile boolean cancelled;
        public final r<? super T> child;
        public Object[] currentBuffer;
        public int currentIndexInBuffer;
        public int index;
        public final a<T> state;

        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.state.f(this);
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public ReplayDisposable(r<? super T> rVar, a<T> aVar) {
            this.child = rVar;
            this.state = aVar;
        }

        public void replay() {
            if (getAndIncrement() != 0) {
                return;
            }
            r<? super T> rVar = this.child;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                int iC = this.state.c();
                if (iC != 0) {
                    Object[] objArrB = this.currentBuffer;
                    if (objArrB == null) {
                        objArrB = this.state.b();
                        this.currentBuffer = objArrB;
                    }
                    int length = objArrB.length - 1;
                    int i = this.index;
                    int i2 = this.currentIndexInBuffer;
                    while (i < iC) {
                        if (this.cancelled) {
                            return;
                        }
                        if (i2 == length) {
                            objArrB = (Object[]) objArrB[length];
                            i2 = 0;
                        }
                        if (NotificationLite.accept(objArrB[i2], rVar)) {
                            return;
                        }
                        i2++;
                        i++;
                    }
                    if (this.cancelled) {
                        return;
                    }
                    this.index = i;
                    this.currentIndexInBuffer = i2;
                    this.currentBuffer = objArrB;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    public static final class a<T> extends g implements r<T> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final ReplayDisposable[] f7k = new ReplayDisposable[0];

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final ReplayDisposable[] f8l = new ReplayDisposable[0];
        public final k<? extends T> f;
        public final SequentialDisposable g;
        public final AtomicReference<ReplayDisposable<T>[]> h;
        public volatile boolean i;
        public boolean j;

        public boolean d(ReplayDisposable<T> replayDisposable) {
            ReplayDisposable<T>[] replayDisposableArr;
            ReplayDisposable[] replayDisposableArr2;
            do {
                replayDisposableArr = this.h.get();
                if (replayDisposableArr == f8l) {
                    return false;
                }
                int length = replayDisposableArr.length;
                replayDisposableArr2 = new ReplayDisposable[length + 1];
                System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, length);
                replayDisposableArr2[length] = replayDisposable;
            } while (!e.a(this.h, replayDisposableArr, replayDisposableArr2));
            return true;
        }

        public void e() {
            this.f.subscribe(this);
            this.i = true;
        }

        public void f(ReplayDisposable<T> replayDisposable) {
            ReplayDisposable<T>[] replayDisposableArr;
            ReplayDisposable[] replayDisposableArr2;
            do {
                replayDisposableArr = this.h.get();
                int length = replayDisposableArr.length;
                if (length == 0) {
                    return;
                }
                int i = -1;
                for (int i2 = 0; i2 < length; i2++) {
                    if (replayDisposableArr[i2].equals(replayDisposable)) {
                        i = i2;
                        break;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    replayDisposableArr2 = f7k;
                } else {
                    ReplayDisposable[] replayDisposableArr3 = new ReplayDisposable[length - 1];
                    System.arraycopy(replayDisposableArr, 0, replayDisposableArr3, 0, i);
                    System.arraycopy(replayDisposableArr, i + 1, replayDisposableArr3, i, (length - i) - 1);
                    replayDisposableArr2 = replayDisposableArr3;
                }
            } while (!e.a(this.h, replayDisposableArr, replayDisposableArr2));
        }

        public void onComplete() {
            if (this.j) {
                return;
            }
            this.j = true;
            a(NotificationLite.complete());
            this.g.dispose();
            for (ReplayDisposable<T> replayDisposable : this.h.getAndSet(f8l)) {
                replayDisposable.replay();
            }
        }

        public void onError(Throwable th) {
            if (this.j) {
                return;
            }
            this.j = true;
            a(NotificationLite.error(th));
            this.g.dispose();
            for (ReplayDisposable<T> replayDisposable : this.h.getAndSet(f8l)) {
                replayDisposable.replay();
            }
        }

        public void onNext(T t) {
            if (this.j) {
                return;
            }
            a(NotificationLite.next(t));
            for (ReplayDisposable<T> replayDisposable : this.h.get()) {
                replayDisposable.replay();
            }
        }

        public void onSubscribe(b bVar) {
            this.g.update(bVar);
        }

        public a(k<? extends T> kVar, int i) {
            super(i);
            this.f = kVar;
            this.h = new AtomicReference<>(f7k);
            this.g = new SequentialDisposable();
        }
    }

    public static <T> k<T> b(k<T> kVar) {
        return c(kVar, 16);
    }

    public static <T> k<T> c(k<T> kVar, int i) {
        ng.a.f(i, "capacityHint");
        return bh.a.n(new ObservableCache(kVar, new a(kVar, i)));
    }

    public void subscribeActual(r<? super T> rVar) {
        ReplayDisposable<T> replayDisposable = new ReplayDisposable<>(rVar, this.b);
        rVar.onSubscribe(replayDisposable);
        this.b.d(replayDisposable);
        if (!this.c.get() && this.c.compareAndSet(false, true)) {
            this.b.e();
        }
        replayDisposable.replay();
    }

    public ObservableCache(k<T> kVar, a<T> aVar) {
        super(kVar);
        this.b = aVar;
        this.c = new AtomicBoolean();
    }
}
