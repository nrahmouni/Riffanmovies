package ug;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableDefer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r<T> extends fg.k<T> {
    public final Callable<? extends fg.p<? extends T>> a;

    public void subscribeActual(fg.r<? super T> rVar) {
        try {
            ((fg.p) ng.a.e(this.a.call(), "null ObservableSource supplied")).subscribe(rVar);
        } catch (Throwable th) {
            kg.a.b(th);
            EmptyDisposable.error(th, rVar);
        }
    }

    public r(Callable<? extends fg.p<? extends T>> callable) {
        this.a = callable;
    }
}
