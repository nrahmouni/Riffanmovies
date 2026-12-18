package io.reactivex.internal.operators.observable;

import fg.k;
import fg.r;
import og.f;

/* JADX INFO: compiled from: ObservableJust.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a<T> extends k<T> implements f<T> {
    public final T a;

    @Override // java.util.concurrent.Callable
    public T call() {
        return this.a;
    }

    public void subscribeActual(r<? super T> rVar) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(rVar, this.a);
        rVar.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }

    public a(T t) {
        this.a = t;
    }
}
