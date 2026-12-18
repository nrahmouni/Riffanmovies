package hi;

import kotlin.Result;

/* JADX INFO: compiled from: CompletableDeferred.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y {
    public static final <T> w<T> a(m1 m1Var) {
        return new x(m1Var);
    }

    public static /* synthetic */ w b(m1 m1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            m1Var = null;
        }
        return a(m1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean c(w<T> wVar, Object obj) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th == null) {
            return wVar.m(obj);
        }
        return wVar.i(th);
    }
}
