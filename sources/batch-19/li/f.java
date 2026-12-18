package li;

import vh.p;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class f implements kotlin.coroutines.d {
    public final Throwable a;
    public final /* synthetic */ kotlin.coroutines.d b;

    public <R> R fold(R r, p<? super R, ? super kotlin.coroutines.d.b, ? extends R> pVar) {
        return (R) this.b.fold(r, pVar);
    }

    public <E extends kotlin.coroutines.d.b> E get(kotlin.coroutines.d.c<E> cVar) {
        return (E) this.b.get(cVar);
    }

    public kotlin.coroutines.d minusKey(kotlin.coroutines.d.c<?> cVar) {
        return this.b.minusKey(cVar);
    }

    public kotlin.coroutines.d plus(kotlin.coroutines.d dVar) {
        return this.b.plus(dVar);
    }

    public f(Throwable th, kotlin.coroutines.d dVar) {
        this.a = th;
        this.b = dVar;
    }
}
