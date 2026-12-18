package ug;

import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: ObservableEmpty.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class e0 extends fg.k<Object> implements og.f<Object> {
    public static final fg.k<Object> a = new e0();

    @Override // java.util.concurrent.Callable
    public Object call() {
        return null;
    }

    public void subscribeActual(fg.r<? super Object> rVar) {
        EmptyDisposable.complete(rVar);
    }
}
