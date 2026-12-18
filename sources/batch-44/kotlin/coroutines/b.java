package kotlin.coroutines;

import kotlin.coroutines.d.b;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class b<B extends d.b, E extends B> implements d.c<E> {
    public final l<d.b, E> a;
    public final d.c<?> b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.d$c<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, vh.l<? super kotlin.coroutines.d$b, ? extends E extends B>, vh.l<kotlin.coroutines.d$b, E extends B>] */
    public b(d.c<B> cVar, l<? super d.b, ? extends E> lVar) {
        p.g(cVar, "baseKey");
        p.g(lVar, "safeCast");
        this.a = lVar;
        this.b = cVar instanceof b ? (d.c<B>) ((b) cVar).b : cVar;
    }

    public final boolean a(d.c<?> cVar) {
        p.g(cVar, "key");
        return cVar == this || this.b == cVar;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lkotlin/coroutines/d$b;)TE; */
    public final d.b b(d.b bVar) {
        p.g(bVar, "element");
        return (d.b) this.a.invoke(bVar);
    }
}
