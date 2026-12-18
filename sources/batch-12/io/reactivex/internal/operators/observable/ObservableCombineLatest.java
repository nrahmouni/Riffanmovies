package io.reactivex.internal.operators.observable;

import fg.k;
import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import jg.b;
import lg.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ObservableCombineLatest<T, R> extends k<R> {
    public final p<? extends T>[] a;
    public final Iterable<? extends p<? extends T>> b;
    public final o<? super Object[], ? extends R> c;
    public final int d;
    public final boolean e;

    public static final class CombinerObserver<T, R> extends AtomicReference<b> implements r<T> {
        private static final long serialVersionUID = -4823716997131257941L;
        public final int index;
        public final LatestCoordinator<T, R> parent;

        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        public void onError(Throwable th) {
            this.parent.innerError(this.index, th);
        }

        public void onNext(T t) {
            this.parent.innerNext(this.index, t);
        }

        public CombinerObserver(LatestCoordinator<T, R> latestCoordinator, int i) {
            this.parent = latestCoordinator;
            this.index = i;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public static final class LatestCoordinator<T, R> extends AtomicInteger implements b {
        private static final long serialVersionUID = 8567835998786448817L;
        public int active;
        public volatile boolean cancelled;
        public final o<? super Object[], ? extends R> combiner;
        public int complete;
        public final boolean delayError;
        public volatile boolean done;
        public final r<? super R> downstream;
        public final AtomicThrowable errors = new AtomicThrowable();
        public Object[] latest;
        public final CombinerObserver<T, R>[] observers;
        public final wg.a<Object[]> queue;

        public void clear(wg.a<?> aVar) {
            synchronized (this) {
                this.latest = null;
            }
            aVar.clear();
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019 */
        public void innerComplete(int i) {
            synchronized (this) {
                Object[] objArr = this.latest;
                if (objArr == null) {
                    return;
                }
                boolean z = objArr[i] == null;
                if (z) {
                    this.done = true;
                } else {
                    int i2 = this.complete + 1;
                    this.complete = i2;
                    if (i2 == objArr.length) {
                        this.done = true;
                    }
                }
                if (z) {
                    cancelSources();
                }
                drain();
            }
        }

        public void innerNext(int i, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.latest;
                if (objArr == null) {
                    return;
                }
                Object obj = objArr[i];
                int i2 = this.active;
                if (obj == null) {
                    i2++;
                    this.active = i2;
                }
                objArr[i] = t;
                if (i2 == objArr.length) {
                    this.queue.offer(objArr.clone());
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    drain();
                }
            }
        }

        public void cancelSources() {
            for (CombinerObserver<T, R> combinerObserver : this.observers) {
                combinerObserver.dispose();
            }
        }

        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelSources();
            if (getAndIncrement() == 0) {
                clear(this.queue);
            }
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0025 */
        public void innerError(int i, Throwable th) {
            if (!this.errors.addThrowable(th)) {
                bh.a.s(th);
                return;
            }
            boolean z = true;
            if (this.delayError) {
                synchronized (this) {
                    Object[] objArr = this.latest;
                    if (objArr == null) {
                        return;
                    }
                    boolean z2 = objArr[i] == null;
                    if (z2) {
                        this.done = true;
                    } else {
                        int i2 = this.complete + 1;
                        this.complete = i2;
                        if (i2 == objArr.length) {
                            this.done = true;
                        }
                    }
                    z = z2;
                }
            }
            if (z) {
                cancelSources();
            }
            drain();
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(p<? extends T>[] pVarArr) {
            CombinerObserver<T, R>[] combinerObserverArr = this.observers;
            int length = combinerObserverArr.length;
            this.downstream.onSubscribe(this);
            for (int i = 0; i < length && !this.done && !this.cancelled; i++) {
                pVarArr[i].subscribe(combinerObserverArr[i]);
            }
        }

        public LatestCoordinator(r<? super R> rVar, o<? super Object[], ? extends R> oVar, int i, int i2, boolean z) {
            this.downstream = rVar;
            this.combiner = oVar;
            this.delayError = z;
            this.latest = new Object[i];
            CombinerObserver<T, R>[] combinerObserverArr = new CombinerObserver[i];
            for (int i3 = 0; i3 < i; i3++) {
                combinerObserverArr[i3] = new CombinerObserver<>(this, i3);
            }
            this.observers = combinerObserverArr;
            this.queue = new wg.a<>(i2);
        }

        public void drain() {
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            wg.a<Object[]> aVar = this.queue;
            r<? super R> rVar = this.downstream;
            boolean z2 = this.delayError;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (!z2 && this.errors.get() != null) {
                    cancelSources();
                    clear(aVar);
                    rVar.onError(this.errors.terminate());
                    return;
                }
                boolean z3 = this.done;
                Object[] objArr = (Object[]) aVar.poll();
                if (objArr == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 && z) {
                    clear(aVar);
                    Throwable thTerminate = this.errors.terminate();
                    if (thTerminate == null) {
                        rVar.onComplete();
                        return;
                    } else {
                        rVar.onError(thTerminate);
                        return;
                    }
                }
                if (z) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        rVar.onNext(ng.a.e(this.combiner.apply(objArr), "The combiner returned a null value"));
                    } catch (Throwable th) {
                        kg.a.b(th);
                        this.errors.addThrowable(th);
                        cancelSources();
                        clear(aVar);
                        rVar.onError(this.errors.terminate());
                        return;
                    }
                }
            }
            clear(aVar);
        }
    }

    public void subscribeActual(r<? super R> rVar) {
        int length;
        p<? extends T>[] pVarArr = this.a;
        if (pVarArr == null) {
            pVarArr = new k[8];
            length = 0;
            for (p<? extends T> pVar : this.b) {
                if (length == pVarArr.length) {
                    p<? extends T>[] pVarArr2 = new p[(length >> 2) + length];
                    System.arraycopy(pVarArr, 0, pVarArr2, 0, length);
                    pVarArr = pVarArr2;
                }
                pVarArr[length] = pVar;
                length++;
            }
        } else {
            length = pVarArr.length;
        }
        int i = length;
        if (i == 0) {
            EmptyDisposable.complete(rVar);
        } else {
            new LatestCoordinator(rVar, this.c, i, this.d, this.e).subscribe(pVarArr);
        }
    }

    public ObservableCombineLatest(p<? extends T>[] pVarArr, Iterable<? extends p<? extends T>> iterable, o<? super Object[], ? extends R> oVar, int i, boolean z) {
        this.a = pVarArr;
        this.b = iterable;
        this.c = oVar;
        this.d = i;
        this.e = z;
    }
}
