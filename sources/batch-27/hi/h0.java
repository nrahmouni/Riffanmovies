package hi;

/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class h0 {
    public static final void a(kotlin.coroutines.d dVar, Throwable th) {
        try {
            g0 g0Var = (g0) dVar.get(g0.W7);
            if (g0Var != null) {
                g0Var.handleException(dVar, th);
            } else {
                mi.h.a(dVar, th);
            }
        } catch (Throwable th2) {
            mi.h.a(dVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        ih.d.a(runtimeException, th);
        return runtimeException;
    }
}
