package hi;

/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface g0 extends kotlin.coroutines.d.b {
    public static final b W7 = b.a;

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    public static final class b implements kotlin.coroutines.d.c<g0> {
        public static final /* synthetic */ b a = new b();
    }

    void handleException(kotlin.coroutines.d dVar, Throwable th);

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    public static final class a {
        public static <R> R a(g0 g0Var, R r, vh.p<? super R, ? super kotlin.coroutines.d.b, ? extends R> pVar) {
            return (R) kotlin.coroutines.d.b.a.a(g0Var, r, pVar);
        }

        public static <E extends kotlin.coroutines.d.b> E b(g0 g0Var, kotlin.coroutines.d.c<E> cVar) {
            return (E) kotlin.coroutines.d.b.a.b(g0Var, cVar);
        }

        public static kotlin.coroutines.d c(g0 g0Var, kotlin.coroutines.d.c<?> cVar) {
            return kotlin.coroutines.d.b.a.c(g0Var, cVar);
        }

        public static kotlin.coroutines.d d(g0 g0Var, kotlin.coroutines.d dVar) {
            return kotlin.coroutines.d.b.a.d(g0Var, dVar);
        }
    }
}
