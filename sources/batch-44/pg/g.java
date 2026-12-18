package pg;

import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: DisposableLambdaObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g<T> implements r<T>, jg.b {
    public final r<? super T> a;
    public final lg.g<? super jg.b> b;
    public final lg.a c;
    public jg.b d;

    public void dispose() {
        try {
            this.c.run();
        } catch (Throwable th) {
            kg.a.b(th);
            bh.a.s(th);
        }
        this.d.dispose();
    }

    public boolean isDisposed() {
        return this.d.isDisposed();
    }

    public void onComplete() {
        if (this.d != DisposableHelper.DISPOSED) {
            this.a.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (this.d != DisposableHelper.DISPOSED) {
            this.a.onError(th);
        } else {
            bh.a.s(th);
        }
    }

    public void onNext(T t) {
        this.a.onNext(t);
    }

    public void onSubscribe(jg.b bVar) {
        try {
            this.b.accept(bVar);
            if (DisposableHelper.validate(this.d, bVar)) {
                this.d = bVar;
                this.a.onSubscribe(this);
            }
        } catch (Throwable th) {
            kg.a.b(th);
            bVar.dispose();
            this.d = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th, this.a);
        }
    }

    public g(r<? super T> rVar, lg.g<? super jg.b> gVar, lg.a aVar) {
        this.a = rVar;
        this.b = gVar;
        this.c = aVar;
    }
}
