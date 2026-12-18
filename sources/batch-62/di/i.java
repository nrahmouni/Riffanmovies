package di;

import ih.s;

/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface i<V> extends l<V>, h<V> {

    /* JADX INFO: compiled from: KProperty.kt */
    public interface a<V> extends h.a<V>, vh.l<V, s> {
        @Override // di.h.a, di.g, di.b
        /* synthetic */ Object call(Object... objArr);
    }

    @Override // di.l, di.b
    /* synthetic */ Object call(Object... objArr);

    a<V> getSetter();

    void set(V v);
}
