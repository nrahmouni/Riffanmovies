package vg;

import fg.t;
import fg.u;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: SingleError.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a<T> extends t<T> {
    public final Callable<? extends Throwable> a;

    public void m(u<? super T> uVar) {
        Throwable th;
        try {
            th = (Throwable) ng.a.e(this.a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            kg.a.b(th);
        }
        EmptyDisposable.error(th, uVar);
    }

    public a(Callable<? extends Throwable> callable) {
        this.a = callable;
    }
}
