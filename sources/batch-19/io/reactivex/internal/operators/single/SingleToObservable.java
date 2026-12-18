package io.reactivex.internal.operators.single;

import fg.k;
import fg.r;
import fg.u;
import fg.v;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import jg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class SingleToObservable<T> extends k<T> {
    public final v<? extends T> a;

    public static final class SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements u<T> {
        private static final long serialVersionUID = 3786543492451018833L;
        public b upstream;

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                ((DeferredScalarDisposable) this).downstream.onSubscribe(this);
            }
        }

        public SingleToObservableObserver(r<? super T> rVar) {
            super(rVar);
        }

        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }

        public void onError(Throwable th) {
            error(th);
        }

        public void onSuccess(T t) {
            complete(t);
        }
    }

    public static <T> u<T> b(r<? super T> rVar) {
        return new SingleToObservableObserver(rVar);
    }

    public void subscribeActual(r<? super T> rVar) {
        this.a.c(b(rVar));
    }

    public SingleToObservable(v<? extends T> vVar) {
        this.a = vVar;
    }
}
