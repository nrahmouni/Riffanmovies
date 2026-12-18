package rg;

import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableError.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c<T> extends fg.e<T> {
    public final Callable<? extends Throwable> b;

    public void n(mm.b<? super T> bVar) {
        Throwable th;
        try {
            th = (Throwable) ng.a.e(this.b.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            kg.a.b(th);
        }
        EmptySubscription.error(th, bVar);
    }

    public c(Callable<? extends Throwable> callable) {
        this.b = callable;
    }
}
