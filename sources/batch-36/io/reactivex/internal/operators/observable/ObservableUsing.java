package io.reactivex.internal.operators.observable;

import fg.k;
import fg.p;
import fg.r;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import jg.b;
import lg.g;
import lg.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ObservableUsing<T, D> extends k<T> {
    public final Callable<? extends D> a;
    public final o<? super D, ? extends p<? extends T>> b;
    public final g<? super D> c;
    public final boolean d;

    public static final class UsingObserver<T, D> extends AtomicBoolean implements r<T>, b {
        private static final long serialVersionUID = 5904473792286235046L;
        public final g<? super D> disposer;
        public final r<? super T> downstream;
        public final boolean eager;
        public final D resource;
        public b upstream;

        public void disposeAfter() {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th) {
                    kg.a.b(th);
                    bh.a.s(th);
                }
            }
        }

        public void onComplete() {
            if (!this.eager) {
                this.downstream.onComplete();
                this.upstream.dispose();
                disposeAfter();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th) {
                    kg.a.b(th);
                    this.downstream.onError(th);
                    return;
                }
            }
            this.upstream.dispose();
            this.downstream.onComplete();
        }

        public void onError(Throwable th) {
            if (!this.eager) {
                this.downstream.onError(th);
                this.upstream.dispose();
                disposeAfter();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th2) {
                    kg.a.b(th2);
                    th = new CompositeException(new Throwable[]{th, th2});
                }
            }
            this.upstream.dispose();
            this.downstream.onError(th);
        }

        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public UsingObserver(r<? super T> rVar, D d, g<? super D> gVar, boolean z) {
            this.downstream = rVar;
            this.resource = d;
            this.disposer = gVar;
            this.eager = z;
        }

        public void dispose() {
            disposeAfter();
            this.upstream.dispose();
        }

        public boolean isDisposed() {
            return get();
        }
    }

    public void subscribeActual(r<? super T> rVar) {
        try {
            D dCall = this.a.call();
            try {
                ((p) ng.a.e(this.b.apply(dCall), "The sourceSupplier returned a null ObservableSource")).subscribe(new UsingObserver(rVar, dCall, this.c, this.d));
            } catch (Throwable th) {
                kg.a.b(th);
                try {
                    this.c.accept(dCall);
                    EmptyDisposable.error(th, rVar);
                } catch (Throwable th2) {
                    kg.a.b(th2);
                    EmptyDisposable.error(new CompositeException(new Throwable[]{th, th2}), rVar);
                }
            }
        } catch (Throwable th3) {
            kg.a.b(th3);
            EmptyDisposable.error(th3, rVar);
        }
    }

    public ObservableUsing(Callable<? extends D> callable, o<? super D, ? extends p<? extends T>> oVar, g<? super D> gVar, boolean z) {
        this.a = callable;
        this.b = oVar;
        this.c = gVar;
        this.d = z;
    }
}
