package io.reactivex.internal.operators.flowable;

import fg.e;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.processors.UnicastProcessor;
import lg.o;
import mm.b;
import mm.c;
import rg.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class FlowableRetryWhen<T> extends a<T, T> {
    public final o<? super e<Throwable>, ? extends mm.a<?>> c;

    public static final class RetryWhenSubscriber<T> extends FlowableRepeatWhen.WhenSourceSubscriber<T, Throwable> {
        private static final long serialVersionUID = -2680129890138081029L;

        public void onComplete() {
            ((FlowableRepeatWhen.WhenSourceSubscriber) this).receiver.cancel();
            ((FlowableRepeatWhen.WhenSourceSubscriber) this).downstream.onComplete();
        }

        public RetryWhenSubscriber(b<? super T> bVar, ch.a<Throwable> aVar, c cVar) {
            super(bVar, aVar, cVar);
        }

        public void onError(Throwable th) {
            again(th);
        }
    }

    public void n(b<? super T> bVar) {
        fh.a aVar = new fh.a(bVar);
        ch.a aVarR = UnicastProcessor.t(8).r();
        try {
            mm.a aVar2 = (mm.a) ng.a.e(this.c.apply(aVarR), "handler returned a null Publisher");
            FlowableRepeatWhen.WhenReceiver whenReceiver = new FlowableRepeatWhen.WhenReceiver(((a) this).b);
            RetryWhenSubscriber retryWhenSubscriber = new RetryWhenSubscriber(aVar, aVarR, whenReceiver);
            whenReceiver.subscriber = retryWhenSubscriber;
            bVar.onSubscribe(retryWhenSubscriber);
            aVar2.a(whenReceiver);
            whenReceiver.onNext(0);
        } catch (Throwable th) {
            kg.a.b(th);
            EmptySubscription.error(th, bVar);
        }
    }

    public FlowableRetryWhen(e<T> eVar, o<? super e<Throwable>, ? extends mm.a<?>> oVar) {
        super(eVar);
        this.c = oVar;
    }
}
