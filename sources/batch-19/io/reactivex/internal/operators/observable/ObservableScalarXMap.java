package io.reactivex.internal.operators.observable;

import fg.k;
import fg.p;
import fg.r;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import lg.o;
import og.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ObservableScalarXMap {

    public static final class ScalarDisposable<T> extends AtomicInteger implements c<T>, Runnable {
        public static final int FUSED = 1;
        public static final int ON_COMPLETE = 3;
        public static final int ON_NEXT = 2;
        public static final int START = 0;
        private static final long serialVersionUID = 3880992722410194083L;
        public final r<? super T> observer;
        public final T value;

        public void clear() {
            lazySet(3);
        }

        public void dispose() {
            set(3);
        }

        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        public ScalarDisposable(r<? super T> rVar, T t) {
            this.observer = rVar;
            this.value = t;
        }

        public boolean isDisposed() {
            if (get() == 3) {
                return true;
            }
            return false;
        }

        public boolean isEmpty() {
            if (get() != 1) {
                return true;
            }
            return false;
        }

        public T poll() throws Exception {
            if (get() == 1) {
                lazySet(3);
                return this.value;
            }
            return null;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.observer.onNext(this.value);
                if (get() == 2) {
                    lazySet(3);
                    this.observer.onComplete();
                }
            }
        }
    }

    public static final class a<T, R> extends k<R> {
        public final T a;
        public final o<? super T, ? extends p<? extends R>> b;

        public void subscribeActual(r<? super R> rVar) {
            try {
                p pVar = (p) ng.a.e(this.b.apply(this.a), "The mapper returned a null ObservableSource");
                if (!(pVar instanceof Callable)) {
                    pVar.subscribe(rVar);
                    return;
                }
                try {
                    Object objCall = ((Callable) pVar).call();
                    if (objCall == null) {
                        EmptyDisposable.complete(rVar);
                        return;
                    }
                    ScalarDisposable scalarDisposable = new ScalarDisposable(rVar, objCall);
                    rVar.onSubscribe(scalarDisposable);
                    scalarDisposable.run();
                } catch (Throwable th) {
                    kg.a.b(th);
                    EmptyDisposable.error(th, rVar);
                }
            } catch (Throwable th2) {
                EmptyDisposable.error(th2, rVar);
            }
        }

        public a(T t, o<? super T, ? extends p<? extends R>> oVar) {
            this.a = t;
            this.b = oVar;
        }
    }

    public static <T, U> k<U> a(T t, o<? super T, ? extends p<? extends U>> oVar) {
        return bh.a.n(new a(t, oVar));
    }

    public static <T, R> boolean b(p<T> pVar, r<? super R> rVar, o<? super T, ? extends p<? extends R>> oVar) {
        if (!(pVar instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) pVar).call();
            if (objCall == null) {
                EmptyDisposable.complete(rVar);
                return true;
            }
            try {
                p pVar2 = (p) ng.a.e(oVar.apply(objCall), "The mapper returned a null ObservableSource");
                if (pVar2 instanceof Callable) {
                    try {
                        Object objCall2 = ((Callable) pVar2).call();
                        if (objCall2 == null) {
                            EmptyDisposable.complete(rVar);
                            return true;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(rVar, objCall2);
                        rVar.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th) {
                        kg.a.b(th);
                        EmptyDisposable.error(th, rVar);
                        return true;
                    }
                } else {
                    pVar2.subscribe(rVar);
                }
                return true;
            } catch (Throwable th2) {
                kg.a.b(th2);
                EmptyDisposable.error(th2, rVar);
                return true;
            }
        } catch (Throwable th3) {
            kg.a.b(th3);
            EmptyDisposable.error(th3, rVar);
            return true;
        }
    }
}
