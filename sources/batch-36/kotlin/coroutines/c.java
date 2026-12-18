package kotlin.coroutines;

import wh.p;

/* JADX INFO: compiled from: ContinuationInterceptor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface c extends d.b {
    public static final b Z7 = b.a;

    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    public static final class a {
        public static <E extends d.b> E a(c cVar, d.c<E> cVar2) {
            p.g(cVar2, "key");
            if (!(cVar2 instanceof kotlin.coroutines.b)) {
                if (c.Z7 != cVar2) {
                    return null;
                }
                p.e(cVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return cVar;
            }
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) cVar2;
            if (!bVar.a(cVar.getKey())) {
                return null;
            }
            E e = (E) bVar.b(cVar);
            if (e instanceof d.b) {
                return e;
            }
            return null;
        }

        public static d b(c cVar, d.c<?> cVar2) {
            p.g(cVar2, "key");
            if (!(cVar2 instanceof kotlin.coroutines.b)) {
                return c.Z7 == cVar2 ? EmptyCoroutineContext.INSTANCE : cVar;
            }
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) cVar2;
            return (!bVar.a(cVar.getKey()) || bVar.b(cVar) == null) ? cVar : EmptyCoroutineContext.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    public static final class b implements d.c<c> {
        public static final /* synthetic */ b a = new b();
    }

    <T> mh.c<T> interceptContinuation(mh.c<? super T> cVar);

    void releaseInterceptedContinuation(mh.c<?> cVar);
}
