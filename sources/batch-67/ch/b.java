package ch;

import io.reactivex.internal.util.NotificationLite;
import mm.c;

/* JADX INFO: compiled from: SerializedProcessor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class b<T> extends a<T> {
    public final a<T> b;
    public boolean c;
    public yg.a<Object> d;
    public volatile boolean e;

    public void s() {
        yg.a<Object> aVar;
        while (true) {
            synchronized (this) {
                aVar = this.d;
                if (aVar == null) {
                    this.c = false;
                    return;
                }
                this.d = null;
            }
            aVar.b(this.b);
        }
    }

    public void n(mm.b<? super T> bVar) {
        this.b.a(bVar);
    }

    public void onComplete() {
        if (this.e) {
            return;
        }
        synchronized (this) {
            if (this.e) {
                return;
            }
            this.e = true;
            if (!this.c) {
                this.c = true;
                this.b.onComplete();
                return;
            }
            yg.a<Object> aVar = this.d;
            if (aVar == null) {
                aVar = new yg.a<>(4);
                this.d = aVar;
            }
            aVar.c(NotificationLite.complete());
        }
    }

    public void onError(Throwable th) {
        if (this.e) {
            bh.a.s(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.e) {
                this.e = true;
                if (this.c) {
                    yg.a<Object> aVar = this.d;
                    if (aVar == null) {
                        aVar = new yg.a<>(4);
                        this.d = aVar;
                    }
                    aVar.e(NotificationLite.error(th));
                    return;
                }
                this.c = true;
                z = false;
            }
            if (z) {
                bh.a.s(th);
            } else {
                this.b.onError(th);
            }
        }
    }

    public void onNext(T t) {
        if (this.e) {
            return;
        }
        synchronized (this) {
            if (this.e) {
                return;
            }
            if (!this.c) {
                this.c = true;
                this.b.onNext(t);
                s();
            } else {
                yg.a<Object> aVar = this.d;
                if (aVar == null) {
                    aVar = new yg.a<>(4);
                    this.d = aVar;
                }
                aVar.c(NotificationLite.next(t));
            }
        }
    }

    public void onSubscribe(c cVar) {
        boolean z = true;
        if (!this.e) {
            synchronized (this) {
                if (!this.e) {
                    if (this.c) {
                        yg.a<Object> aVar = this.d;
                        if (aVar == null) {
                            aVar = new yg.a<>(4);
                            this.d = aVar;
                        }
                        aVar.c(NotificationLite.subscription(cVar));
                        return;
                    }
                    this.c = true;
                    z = false;
                }
            }
        }
        if (z) {
            cVar.cancel();
        } else {
            this.b.onSubscribe(cVar);
            s();
        }
    }

    public b(a<T> aVar) {
        this.b = aVar;
    }
}
