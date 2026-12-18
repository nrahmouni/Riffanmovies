package io.reactivex.internal.operators.flowable;

import ch.a;
import fg.f;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import mm.b;
import mm.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
abstract class FlowableRepeatWhen$WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements f<T> {
    private static final long serialVersionUID = -5604623027276966720L;
    public final b<? super T> downstream;
    public final a<U> processor;
    private long produced;
    public final c receiver;

    public abstract /* synthetic */ void onComplete();

    public abstract /* synthetic */ void onError(Throwable th);

    public final void again(U u) {
        long j2 = this.produced;
        if (j2 != 0) {
            this.produced = 0L;
            produced(j2);
        }
        this.receiver.request(1L);
        this.processor.onNext(u);
    }

    public final void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }

    public FlowableRepeatWhen$WhenSourceSubscriber(b<? super T> bVar, a<U> aVar, c cVar) {
        this.downstream = bVar;
        this.processor = aVar;
        this.receiver = cVar;
    }

    public final void cancel() {
        super.cancel();
        this.receiver.cancel();
    }

    public final void onSubscribe(c cVar) {
        setSubscription(cVar);
    }
}
