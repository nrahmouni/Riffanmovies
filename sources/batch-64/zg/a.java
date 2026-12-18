package zg;

import fg.k;
import io.reactivex.internal.operators.observable.ObservableRefCount;
import lg.g;

/* JADX INFO: compiled from: ConnectableObservable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a<T> extends k<T> {
    public abstract void b(g<? super jg.b> gVar);

    public k<T> c() {
        return bh.a.n(new ObservableRefCount(this));
    }
}
