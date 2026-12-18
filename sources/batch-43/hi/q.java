package hi;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q {
    public static final void a(n<?> nVar, w0 w0Var) {
        nVar.z(new x0(w0Var));
    }

    public static final <T> o<T> b(mh.c<? super T> cVar) {
        if (!(cVar instanceof mi.i)) {
            return new o<>(cVar, 1);
        }
        o<T> oVarM = ((mi.i) cVar).m();
        if (oVarM != null) {
            if (!oVarM.Q()) {
                oVarM = null;
            }
            if (oVarM != null) {
                return oVarM;
            }
        }
        return new o<>(cVar, 2);
    }
}
