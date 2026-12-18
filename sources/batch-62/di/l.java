package di;

/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface l<V> extends k<V>, vh.a<V> {

    /* JADX INFO: compiled from: KProperty.kt */
    public interface a<V> extends k.a<V>, vh.a<V> {
        @Override // di.g, di.b
        /* synthetic */ Object call(Object... objArr);
    }

    @Override // di.b
    /* synthetic */ Object call(Object... objArr);

    Object getDelegate();

    a<V> getGetter();
}
