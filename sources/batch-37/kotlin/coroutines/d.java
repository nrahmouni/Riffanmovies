package kotlin.coroutines;

import mh.e;
import wh.p;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface d {

    /* JADX INFO: compiled from: CoroutineContext.kt */
    public static final class a {
        public static d b(d dVar, d dVar2) {
            p.g(dVar2, "context");
            return dVar2 == EmptyCoroutineContext.INSTANCE ? dVar : (d) dVar2.fold(dVar, new e());
        }

        public static d c(d dVar, b bVar) {
            CombinedContext combinedContext;
            p.g(dVar, "acc");
            p.g(bVar, "element");
            d dVarMinusKey = dVar.minusKey(bVar.getKey());
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
            if (dVarMinusKey == emptyCoroutineContext) {
                return bVar;
            }
            kotlin.coroutines.c.b bVar2 = kotlin.coroutines.c.Z7;
            kotlin.coroutines.c cVar = (kotlin.coroutines.c) dVarMinusKey.get(bVar2);
            if (cVar == null) {
                combinedContext = new CombinedContext(dVarMinusKey, bVar);
            } else {
                d dVarMinusKey2 = dVarMinusKey.minusKey(bVar2);
                if (dVarMinusKey2 == emptyCoroutineContext) {
                    return new CombinedContext(bVar, cVar);
                }
                combinedContext = new CombinedContext(new CombinedContext(dVarMinusKey2, bVar), cVar);
            }
            return combinedContext;
        }
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    public interface b extends d {

        /* JADX INFO: compiled from: CoroutineContext.kt */
        public static final class a {
            public static <R> R a(b bVar, R r, vh.p<? super R, ? super b, ? extends R> pVar) {
                p.g(pVar, "operation");
                return (R) pVar.invoke(r, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends b> E b(b bVar, c<E> cVar) {
                p.g(cVar, "key");
                if (!p.b(bVar.getKey(), cVar)) {
                    return null;
                }
                p.e(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static d c(b bVar, c<?> cVar) {
                p.g(cVar, "key");
                return p.b(bVar.getKey(), cVar) ? EmptyCoroutineContext.INSTANCE : bVar;
            }

            public static d d(b bVar, d dVar) {
                p.g(dVar, "context");
                return a.b(bVar, dVar);
            }
        }

        @Override // kotlin.coroutines.d
        <E extends b> E get(c<E> cVar);

        c<?> getKey();
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    public interface c<E extends b> {
    }

    <R> R fold(R r, vh.p<? super R, ? super b, ? extends R> pVar);

    <E extends b> E get(c<E> cVar);

    d minusKey(c<?> cVar);

    d plus(d dVar);
}
