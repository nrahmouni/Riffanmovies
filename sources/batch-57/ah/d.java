package ah;

import fg.r;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: SafeObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d<T> implements r<T>, jg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r<? super T> f22a;
    public jg.b b;
    public boolean c;

    public void b() {
        this.c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f22a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f22a.onError(nullPointerException);
            } catch (Throwable th) {
                kg.a.b(th);
                bh.a.s(new CompositeException(new Throwable[]{nullPointerException, th}));
            }
        } catch (Throwable th2) {
            kg.a.b(th2);
            bh.a.s(new CompositeException(new Throwable[]{nullPointerException, th2}));
        }
    }

    public void a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f22a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f22a.onError(nullPointerException);
            } catch (Throwable th) {
                kg.a.b(th);
                bh.a.s(new CompositeException(new Throwable[]{nullPointerException, th}));
            }
        } catch (Throwable th2) {
            kg.a.b(th2);
            bh.a.s(new CompositeException(new Throwable[]{nullPointerException, th2}));
        }
    }

    public void dispose() {
        this.b.dispose();
    }

    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // fg.r
    public void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        if (this.b == null) {
            a();
            return;
        }
        try {
            this.f22a.onComplete();
        } catch (Throwable th) {
            kg.a.b(th);
            bh.a.s(th);
        }
    }

    @Override // fg.r
    public void onError(Throwable th) {
        if (this.c) {
            bh.a.s(th);
            return;
        }
        this.c = true;
        if (this.b != null) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f22a.onError(th);
                return;
            } catch (Throwable th2) {
                kg.a.b(th2);
                bh.a.s(new CompositeException(new Throwable[]{th, th2}));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f22a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f22a.onError(new CompositeException(new Throwable[]{th, nullPointerException}));
            } catch (Throwable th3) {
                kg.a.b(th3);
                bh.a.s(new CompositeException(new Throwable[]{th, nullPointerException, th3}));
            }
        } catch (Throwable th4) {
            kg.a.b(th4);
            bh.a.s(new CompositeException(new Throwable[]{th, nullPointerException, th4}));
        }
    }

    @Override // fg.r
    public void onNext(T t) {
        if (this.c) {
            return;
        }
        if (this.b == null) {
            b();
            return;
        }
        if (t == null) {
            NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.b.dispose();
                onError(nullPointerException);
                return;
            } catch (Throwable th) {
                kg.a.b(th);
                onError(new CompositeException(new Throwable[]{nullPointerException, th}));
                return;
            }
        }
        try {
            this.f22a.onNext(t);
        } catch (Throwable th2) {
            kg.a.b(th2);
            try {
                this.b.dispose();
                onError(th2);
            } catch (Throwable th3) {
                kg.a.b(th3);
                onError(new CompositeException(new Throwable[]{th2, th3}));
            }
        }
    }

    @Override // fg.r
    public void onSubscribe(jg.b bVar) {
        if (DisposableHelper.validate(this.b, bVar)) {
            this.b = bVar;
            try {
                this.f22a.onSubscribe(this);
            } catch (Throwable th) {
                kg.a.b(th);
                this.c = true;
                try {
                    bVar.dispose();
                    bh.a.s(th);
                } catch (Throwable th2) {
                    kg.a.b(th2);
                    bh.a.s(new CompositeException(new Throwable[]{th, th2}));
                }
            }
        }
    }

    public d(r<? super T> rVar) {
        this.f22a = rVar;
    }
}
