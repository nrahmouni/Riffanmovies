package f7;

import fg.k;
import fg.r;

/* JADX INFO: compiled from: InitialValueObservable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class a<T> extends k<T> {
    public abstract T b();

    public abstract void c(r<? super T> rVar);

    public final void subscribeActual(r<? super T> rVar) {
        c(rVar);
        rVar.onNext(b());
    }
}
