package io.reactivex.internal.operators.observable;

import fg.k;
import fg.p;
import fg.r;
import fg.t;
import fg.u;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import lg.d;
import og.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ObservableSequenceEqualSingle<T> extends t<Boolean> implements b<Boolean> {
    public final p<? extends T> a;
    public final p<? extends T> b;
    public final d<? super T, ? super T> c;
    public final int d;

    public static final class EqualCoordinator<T> extends AtomicInteger implements jg.b {
        private static final long serialVersionUID = -6178010334400373240L;
        public volatile boolean cancelled;
        public final d<? super T, ? super T> comparer;
        public final u<? super Boolean> downstream;
        public final p<? extends T> first;
        public final a<T>[] observers;
        public final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
        public final p<? extends T> second;
        public T v1;
        public T v2;

        public void cancel(wg.a<T> aVar, wg.a<T> aVar2) {
            this.cancelled = true;
            aVar.clear();
            aVar2.clear();
        }

        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.resources.dispose();
            if (getAndIncrement() == 0) {
                a<T>[] aVarArr = this.observers;
                aVarArr[0].b.clear();
                aVarArr[1].b.clear();
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public boolean setDisposable(jg.b bVar, int i) {
            return this.resources.setResource(i, bVar);
        }

        public void subscribe() {
            a<T>[] aVarArr = this.observers;
            this.first.subscribe(aVarArr[0]);
            this.second.subscribe(aVarArr[1]);
        }

        public EqualCoordinator(u<? super Boolean> uVar, int i, p<? extends T> pVar, p<? extends T> pVar2, d<? super T, ? super T> dVar) {
            this.downstream = uVar;
            this.first = pVar;
            this.second = pVar2;
            this.comparer = dVar;
            this.observers = new a[]{new a<>(this, 0, i), new a<>(this, 1, i)};
        }

        public void drain() {
            boolean z;
            boolean z2;
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            a<T>[] aVarArr = this.observers;
            a<T> aVar = aVarArr[0];
            wg.a<T> aVar2 = aVar.b;
            a<T> aVar3 = aVarArr[1];
            wg.a<T> aVar4 = aVar3.b;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z3 = aVar.d;
                if (z3 && (th2 = aVar.e) != null) {
                    cancel(aVar2, aVar4);
                    this.downstream.onError(th2);
                    return;
                }
                boolean z4 = aVar3.d;
                if (z4 && (th = aVar3.e) != null) {
                    cancel(aVar2, aVar4);
                    this.downstream.onError(th);
                    return;
                }
                if (this.v1 == null) {
                    this.v1 = (T) aVar2.poll();
                }
                if (this.v1 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.v2 == null) {
                    this.v2 = (T) aVar4.poll();
                }
                T t = this.v2;
                if (t == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z3 && z4 && z && z2) {
                    this.downstream.onSuccess(Boolean.TRUE);
                    return;
                }
                if (z3 && z4 && z != z2) {
                    cancel(aVar2, aVar4);
                    this.downstream.onSuccess(Boolean.FALSE);
                    return;
                }
                if (!z && !z2) {
                    try {
                        if (!this.comparer.test(this.v1, t)) {
                            cancel(aVar2, aVar4);
                            this.downstream.onSuccess(Boolean.FALSE);
                            return;
                        } else {
                            this.v1 = null;
                            this.v2 = null;
                        }
                    } catch (Throwable th3) {
                        kg.a.b(th3);
                        cancel(aVar2, aVar4);
                        this.downstream.onError(th3);
                        return;
                    }
                }
                if (z || z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            aVar2.clear();
            aVar4.clear();
        }
    }

    public static final class a<T> implements r<T> {
        public final EqualCoordinator<T> a;
        public final wg.a<T> b;
        public final int c;
        public volatile boolean d;
        public Throwable e;

        public void onComplete() {
            this.d = true;
            this.a.drain();
        }

        public void onError(Throwable th) {
            this.e = th;
            this.d = true;
            this.a.drain();
        }

        public void onNext(T t) {
            this.b.offer(t);
            this.a.drain();
        }

        public void onSubscribe(jg.b bVar) {
            this.a.setDisposable(bVar, this.c);
        }

        public a(EqualCoordinator<T> equalCoordinator, int i, int i2) {
            this.a = equalCoordinator;
            this.c = i;
            this.b = new wg.a<>(i2);
        }
    }

    public k<Boolean> b() {
        return bh.a.n(new ObservableSequenceEqual(this.a, this.b, this.c, this.d));
    }

    public void m(u<? super Boolean> uVar) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(uVar, this.d, this.a, this.b, this.c);
        uVar.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe();
    }

    public ObservableSequenceEqualSingle(p<? extends T> pVar, p<? extends T> pVar2, d<? super T, ? super T> dVar, int i) {
        this.a = pVar;
        this.b = pVar2;
        this.c = dVar;
        this.d = i;
    }
}
