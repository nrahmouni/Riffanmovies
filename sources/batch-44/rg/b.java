package rg;

import io.reactivex.internal.subscriptions.EmptySubscription;

/* JADX INFO: compiled from: FlowableEmpty.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b extends fg.e<Object> implements og.f<Object> {
    public static final fg.e<Object> b = new b();

    @Override // java.util.concurrent.Callable
    public Object call() {
        return null;
    }

    public void n(mm.b<? super Object> bVar) {
        EmptySubscription.complete(bVar);
    }
}
