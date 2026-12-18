package eh;

import fg.r;
import io.reactivex.internal.util.NotificationLite;

/* JADX INFO: compiled from: SerializedSubject.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b<T> extends c<T> implements yg.a.a<Object> {
    public final c<T> a;
    public boolean b;
    public yg.a<Object> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f105d;

    public void c() {
        yg.a<Object> aVar;
        while (true) {
            synchronized (this) {
                aVar = this.c;
                if (aVar == null) {
                    this.b = false;
                    return;
                }
                this.c = null;
            }
            aVar.d(this);
        }
    }

    public void onComplete() {
        if (this.f105d) {
            return;
        }
        synchronized (this) {
            if (this.f105d) {
                return;
            }
            this.f105d = true;
            if (!this.b) {
                this.b = true;
                this.a.onComplete();
                return;
            }
            yg.a<Object> aVar = this.c;
            if (aVar == null) {
                aVar = new yg.a<>(4);
                this.c = aVar;
            }
            aVar.c(NotificationLite.complete());
        }
    }

    public void onError(Throwable th) {
        if (this.f105d) {
            bh.a.s(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f105d) {
                this.f105d = true;
                if (this.b) {
                    yg.a<Object> aVar = this.c;
                    if (aVar == null) {
                        aVar = new yg.a<>(4);
                        this.c = aVar;
                    }
                    aVar.e(NotificationLite.error(th));
                    return;
                }
                this.b = true;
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
        if (this.f105d) {
            return;
        }
        synchronized (this) {
            if (this.f105d) {
                return;
            }
            if (!this.b) {
                this.b = true;
                this.a.onNext(t);
                c();
            } else {
                yg.a<Object> aVar = this.c;
                if (aVar == null) {
                    aVar = new yg.a<>(4);
                    this.c = aVar;
                }
                aVar.c(NotificationLite.next(t));
            }
        }
    }

    public void onSubscribe(jg.b bVar) {
        boolean z = true;
        if (!this.f105d) {
            synchronized (this) {
                if (!this.f105d) {
                    if (this.b) {
                        yg.a<Object> aVar = this.c;
                        if (aVar == null) {
                            aVar = new yg.a<>(4);
                            this.c = aVar;
                        }
                        aVar.c(NotificationLite.disposable(bVar));
                        return;
                    }
                    this.b = true;
                    z = false;
                }
            }
        }
        if (z) {
            bVar.dispose();
        } else {
            this.a.onSubscribe(bVar);
            c();
        }
    }

    @Override // fg.k
    public void subscribeActual(r<? super T> rVar) {
        this.a.subscribe(rVar);
    }

    public boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.a);
    }

    public b(c<T> cVar) {
        this.a = cVar;
    }
}
