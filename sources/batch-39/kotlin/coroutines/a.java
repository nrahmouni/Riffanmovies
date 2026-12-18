package kotlin.coroutines;

import wh.p;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class a implements d.b {
    private final d.c<?> key;

    public a(d.c<?> cVar) {
        p.g(cVar, "key");
        this.key = cVar;
    }

    public d.c<?> getKey() {
        return this.key;
    }

    public <R> R fold(R r, vh.p<? super R, ? super d.b, ? extends R> pVar) {
        return (R) d.b.a.a(this, r, pVar);
    }

    public <E extends d.b> E get(d.c<E> cVar) {
        return (E) d.b.a.b(this, cVar);
    }

    public d minusKey(d.c<?> cVar) {
        return d.b.a.c(this, cVar);
    }

    public d plus(d dVar) {
        return d.b.a.d(this, dVar);
    }
}
