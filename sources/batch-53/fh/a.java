package fh;

import fg.f;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import mm.b;
import mm.c;

/* JADX INFO: compiled from: SerializedSubscriber.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a<T> implements f<T>, c {
    public final b<? super T> a;
    public final boolean b;
    public c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public yg.a<Object> f109e;
    public volatile boolean f;

    public a(b<? super T> bVar) {
        this(bVar, false);
    }

    public void a() {
        yg.a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f109e;
                if (aVar == null) {
                    this.f108d = false;
                    return;
                }
                this.f109e = null;
            }
        } while (!aVar.b(this.a));
    }

    public a(b<? super T> bVar, boolean z) {
        this.a = bVar;
        this.b = z;
    }

    public void cancel() {
        this.c.cancel();
    }

    public void onComplete() {
        if (this.f) {
            return;
        }
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.f108d) {
                this.f = true;
                this.f108d = true;
                this.a.onComplete();
            } else {
                yg.a<Object> aVar = this.f109e;
                if (aVar == null) {
                    aVar = new yg.a<>(4);
                    this.f109e = aVar;
                }
                aVar.c(NotificationLite.complete());
            }
        }
    }

    public void onError(Throwable th) {
        if (this.f) {
            bh.a.s(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f) {
                if (this.f108d) {
                    this.f = true;
                    yg.a<Object> aVar = this.f109e;
                    if (aVar == null) {
                        aVar = new yg.a<>(4);
                        this.f109e = aVar;
                    }
                    Object objError = NotificationLite.error(th);
                    if (this.b) {
                        aVar.c(objError);
                    } else {
                        aVar.e(objError);
                    }
                    return;
                }
                this.f = true;
                this.f108d = true;
                z = false;
            }
            if (z) {
                bh.a.s(th);
            } else {
                this.a.onError(th);
            }
        }
    }

    public void onNext(T t) {
        if (this.f) {
            return;
        }
        if (t == null) {
            this.c.cancel();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.f108d) {
                this.f108d = true;
                this.a.onNext(t);
                a();
            } else {
                yg.a<Object> aVar = this.f109e;
                if (aVar == null) {
                    aVar = new yg.a<>(4);
                    this.f109e = aVar;
                }
                aVar.c(NotificationLite.next(t));
            }
        }
    }

    public void onSubscribe(c cVar) {
        if (SubscriptionHelper.validate(this.c, cVar)) {
            this.c = cVar;
            this.a.onSubscribe(this);
        }
    }

    public void request(long j) {
        this.c.request(j);
    }
}
