package jh;

import java.util.Iterator;

/* JADX INFO: compiled from: Iterables.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class e0<T> implements Iterable<d0<? extends T>>, xh.a {
    public final vh.a<Iterator<T>> a;

    /* JADX WARN: Multi-variable type inference failed */
    public e0(vh.a<? extends Iterator<? extends T>> aVar) {
        wh.p.g(aVar, "iteratorFactory");
        this.a = aVar;
    }

    @Override // java.lang.Iterable
    public Iterator<d0<T>> iterator() {
        return new f0((Iterator) this.a.invoke());
    }
}
