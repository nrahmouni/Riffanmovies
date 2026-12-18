package ug;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableReduceWithSingle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class e1<T, R> extends fg.t<R> {
    public final fg.p<T> a;
    public final Callable<R> b;
    public final lg.c<R, ? super T, R> c;

    public void m(fg.u<? super R> uVar) {
        try {
            this.a.subscribe(new d1.a(uVar, this.c, ng.a.e(this.b.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th) {
            kg.a.b(th);
            EmptyDisposable.error(th, uVar);
        }
    }

    public e1(fg.p<T> pVar, Callable<R> callable, lg.c<R, ? super T, R> cVar) {
        this.a = pVar;
        this.b = callable;
        this.c = cVar;
    }
}
