package ah;

import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;

/* JADX INFO: compiled from: SerializedObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e<T> implements r<T>, jg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r<? super T> f23a;
    public final boolean b;
    public jg.b c;
    public boolean d;
    public yg.a<Object> e;
    public volatile boolean f;

    public e(r<? super T> rVar) {
        this(rVar, false);
    }

    public void a() {
        yg.a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.e;
                if (aVar == null) {
                    this.d = false;
                    return;
                }
                this.e = null;
            }
        } while (!aVar.a(this.f23a));
    }

    public e(r<? super T> rVar, boolean z) {
        this.f23a = rVar;
        this.b = z;
    }

    public void dispose() {
        this.c.dispose();
    }

    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // fg.r
    public void onComplete() {
        if (this.f) {
            return;
        }
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d) {
                this.f = true;
                this.d = true;
                this.f23a.onComplete();
            } else {
                yg.a<Object> aVar = this.e;
                if (aVar == null) {
                    aVar = new yg.a<>(4);
                    this.e = aVar;
                }
                aVar.c(NotificationLite.complete());
            }
        }
    }

    @Override // fg.r
    public void onError(Throwable th) {
        if (this.f) {
            bh.a.s(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f) {
                if (this.d) {
                    this.f = true;
                    yg.a<Object> aVar = this.e;
                    if (aVar == null) {
                        aVar = new yg.a<>(4);
                        this.e = aVar;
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
                this.d = true;
                z = false;
            }
            if (z) {
                bh.a.s(th);
            } else {
                this.f23a.onError(th);
            }
        }
    }

    @Override // fg.r
    public void onNext(T t) {
        if (this.f) {
            return;
        }
        if (t == null) {
            this.c.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d) {
                this.d = true;
                this.f23a.onNext(t);
                a();
            } else {
                yg.a<Object> aVar = this.e;
                if (aVar == null) {
                    aVar = new yg.a<>(4);
                    this.e = aVar;
                }
                aVar.c(NotificationLite.next(t));
            }
        }
    }

    @Override // fg.r
    public void onSubscribe(jg.b bVar) {
        if (DisposableHelper.validate(this.c, bVar)) {
            this.c = bVar;
            this.f23a.onSubscribe(this);
        }
    }
}
