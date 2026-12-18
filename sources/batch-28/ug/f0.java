package ug;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableError.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class f0<T> extends fg.k<T> {
    public final Callable<? extends Throwable> a;

    public void subscribeActual(fg.r<? super T> rVar) {
        Throwable th;
        try {
            th = (Throwable) ng.a.e(this.a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            kg.a.b(th);
        }
        EmptyDisposable.error(th, rVar);
    }

    public f0(Callable<? extends Throwable> callable) {
        this.a = callable;
    }
}
