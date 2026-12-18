package ug;

import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: compiled from: ObservableFromPublisher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class m0<T> extends fg.k<T> {
    public final mm.a<? extends T> a;

    /* JADX INFO: compiled from: ObservableFromPublisher.java */
    public static final class a<T> implements fg.f<T>, jg.b {
        public final fg.r<? super T> a;
        public mm.c b;

        public void dispose() {
            this.b.cancel();
            this.b = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.b == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            this.a.onError(th);
        }

        public void onNext(T t) {
            this.a.onNext(t);
        }

        public void onSubscribe(mm.c cVar) {
            if (SubscriptionHelper.validate(this.b, cVar)) {
                this.b = cVar;
                this.a.onSubscribe(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        public a(fg.r<? super T> rVar) {
            this.a = rVar;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        this.a.a(new a(rVar));
    }

    public m0(mm.a<? extends T> aVar) {
        this.a = aVar;
    }
}
