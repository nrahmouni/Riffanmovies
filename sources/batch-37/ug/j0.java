package ug;

import io.reactivex.internal.observers.DeferredScalarDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableFromCallable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j0<T> extends fg.k<T> implements Callable<T> {
    public final Callable<? extends T> a;

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        return (T) ng.a.e(this.a.call(), "The callable returned a null value");
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(rVar);
        rVar.onSubscribe(deferredScalarDisposable);
        if (deferredScalarDisposable.isDisposed()) {
            return;
        }
        try {
            deferredScalarDisposable.complete(ng.a.e(this.a.call(), "Callable returned null"));
        } catch (Throwable th2) {
            kg.a.b(th2);
            if (deferredScalarDisposable.isDisposed()) {
                bh.a.s(th2);
            } else {
                rVar.onError(th2);
            }
        }
    }

    public j0(Callable<? extends T> callable) {
        this.a = callable;
    }
}
