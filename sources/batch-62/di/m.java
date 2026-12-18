package di;

/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface m<T, V> extends k<V>, vh.l<T, V> {

    /* JADX INFO: compiled from: KProperty.kt */
    public interface a<T, V> extends k.a<V>, vh.l<T, V> {
        @Override // di.g, di.b
        /* synthetic */ Object call(Object... objArr);
    }

    @Override // di.b
    /* synthetic */ Object call(Object... objArr);

    Object getDelegate(T t);

    a<T, V> getGetter();
}
