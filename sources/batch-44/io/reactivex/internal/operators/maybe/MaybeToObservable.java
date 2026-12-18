package io.reactivex.internal.operators.maybe;

import fg.h;
import fg.k;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import jg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class MaybeToObservable<T> extends k<T> {

    public static final class MaybeToObservableObserver<T> extends DeferredScalarDisposable<T> implements h<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        public b upstream;

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                ((DeferredScalarDisposable) this).downstream.onSubscribe(this);
            }
        }

        public MaybeToObservableObserver(r<? super T> rVar) {
            super(rVar);
        }

        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }

        public void onComplete() {
            complete();
        }

        public void onError(Throwable th) {
            error(th);
        }

        public void onSuccess(T t) {
            complete(t);
        }
    }

    public static <T> h<T> b(r<? super T> rVar) {
        return new MaybeToObservableObserver(rVar);
    }
}
