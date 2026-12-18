package rg;

import fg.t;
import fg.u;
import io.reactivex.internal.operators.flowable.FlowableSingle;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: FlowableSingleSingle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f<T> extends t<T> implements og.a<T> {
    public final fg.e<T> a;
    public final T b;

    /* JADX INFO: compiled from: FlowableSingleSingle.java */
    public static final class a<T> implements fg.f<T>, jg.b {
        public final u<? super T> a;
        public final T b;
        public mm.c c;
        public boolean d;
        public T e;

        public void dispose() {
            this.c.cancel();
            this.c = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.c == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.c = SubscriptionHelper.CANCELLED;
            T t = this.e;
            this.e = null;
            if (t == null) {
                t = this.b;
            }
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        public void onError(Throwable th2) {
            if (this.d) {
                bh.a.s(th2);
                return;
            }
            this.d = true;
            this.c = SubscriptionHelper.CANCELLED;
            this.a.onError(th2);
        }

        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.e == null) {
                this.e = t;
                return;
            }
            this.d = true;
            this.c.cancel();
            this.c = SubscriptionHelper.CANCELLED;
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        public void onSubscribe(mm.c cVar) {
            if (SubscriptionHelper.validate(this.c, cVar)) {
                this.c = cVar;
                this.a.onSubscribe(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        public a(u<? super T> uVar, T t) {
            this.a = uVar;
            this.b = t;
        }
    }

    public fg.e<T> a() {
        return bh.a.l(new FlowableSingle(this.a, this.b, true));
    }

    public void m(u<? super T> uVar) {
        this.a.m(new a(uVar, this.b));
    }

    public f(fg.e<T> eVar, T t) {
        this.a = eVar;
        this.b = t;
    }
}
