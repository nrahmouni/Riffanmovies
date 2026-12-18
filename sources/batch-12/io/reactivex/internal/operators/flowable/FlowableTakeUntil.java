package io.reactivex.internal.operators.flowable;

import fg.e;
import fg.f;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import mm.b;
import mm.c;
import rg.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FlowableTakeUntil<T, U> extends a<T, T> {
    public final mm.a<? extends U> c;

    public static final class TakeUntilMainSubscriber<T> extends AtomicInteger implements f<T>, c {
        private static final long serialVersionUID = -4945480365982832967L;
        public final b<? super T> downstream;
        public final AtomicLong requested = new AtomicLong();
        public final AtomicReference<c> upstream = new AtomicReference<>();
        public final TakeUntilMainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
        public final AtomicThrowable error = new AtomicThrowable();

        public final class OtherSubscriber extends AtomicReference<c> implements f<Object> {
            private static final long serialVersionUID = -3592821756711087922L;

            public OtherSubscriber() {
            }

            @Override // mm.b
            public void onComplete() {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.upstream);
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                yg.f.b(takeUntilMainSubscriber.downstream, takeUntilMainSubscriber, takeUntilMainSubscriber.error);
            }

            @Override // mm.b
            public void onError(Throwable th) {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.upstream);
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                yg.f.d(takeUntilMainSubscriber.downstream, th, takeUntilMainSubscriber, takeUntilMainSubscriber.error);
            }

            @Override // mm.b
            public void onNext(Object obj) {
                SubscriptionHelper.cancel(this);
                onComplete();
            }

            @Override // mm.b
            public void onSubscribe(c cVar) {
                SubscriptionHelper.setOnce(this, cVar, Long.MAX_VALUE);
            }
        }

        @Override // mm.c
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            SubscriptionHelper.cancel(this.other);
        }

        @Override // mm.b
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            yg.f.b(this.downstream, this, this.error);
        }

        @Override // mm.b
        public void onError(Throwable th) {
            SubscriptionHelper.cancel(this.other);
            yg.f.d(this.downstream, th, this, this.error);
        }

        @Override // mm.b
        public void onNext(T t) {
            yg.f.f(this.downstream, t, this, this.error);
        }

        @Override // mm.b
        public void onSubscribe(c cVar) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, cVar);
        }

        @Override // mm.c
        public void request(long j2) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j2);
        }

        public TakeUntilMainSubscriber(b<? super T> bVar) {
            this.downstream = bVar;
        }
    }

    public void n(b<? super T> bVar) {
        TakeUntilMainSubscriber takeUntilMainSubscriber = new TakeUntilMainSubscriber(bVar);
        bVar.onSubscribe(takeUntilMainSubscriber);
        this.c.a(takeUntilMainSubscriber.other);
        ((a) this).b.m(takeUntilMainSubscriber);
    }

    public FlowableTakeUntil(e<T> eVar, mm.a<? extends U> aVar) {
        super(eVar);
        this.c = aVar;
    }
}
