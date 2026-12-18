package hi;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class n2 implements kotlin.coroutines.d.b, kotlin.coroutines.d.c<n2> {
    public static final n2 a = new n2();

    public kotlin.coroutines.d.c<?> getKey() {
        return this;
    }

    public <R> R fold(R r, vh.p<? super R, ? super kotlin.coroutines.d.b, ? extends R> pVar) {
        return (R) kotlin.coroutines.d.b.a.a(this, r, pVar);
    }

    public <E extends kotlin.coroutines.d.b> E get(kotlin.coroutines.d.c<E> cVar) {
        return (E) kotlin.coroutines.d.b.a.b(this, cVar);
    }

    public kotlin.coroutines.d minusKey(kotlin.coroutines.d.c<?> cVar) {
        return kotlin.coroutines.d.b.a.c(this, cVar);
    }

    public kotlin.coroutines.d plus(kotlin.coroutines.d dVar) {
        return kotlin.coroutines.d.b.a.d(this, dVar);
    }
}
