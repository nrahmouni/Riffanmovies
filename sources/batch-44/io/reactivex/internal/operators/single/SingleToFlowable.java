package io.reactivex.internal.operators.single;

import fg.e;
import fg.u;
import fg.v;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import jg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class SingleToFlowable<T> extends e<T> {
    public final v<? extends T> b;

    public static final class SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements u<T> {
        private static final long serialVersionUID = 187782011903685568L;
        public b upstream;

        public void onError(Throwable th) {
            ((DeferredScalarSubscription) this).downstream.onError(th);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                ((DeferredScalarSubscription) this).downstream.onSubscribe(this);
            }
        }

        public SingleToFlowableObserver(mm.b<? super T> bVar) {
            super(bVar);
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
        public void cancel() {
            super.cancel();
            this.upstream.dispose();
        }

        public void onSuccess(T t) {
            complete(t);
        }
    }

    public void n(mm.b<? super T> bVar) {
        this.b.c(new SingleToFlowableObserver(bVar));
    }

    public SingleToFlowable(v<? extends T> vVar) {
        this.b = vVar;
    }
}
