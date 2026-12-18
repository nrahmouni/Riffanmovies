package hi;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class r1 {
    public static final z a(m1 m1Var) {
        return new o1(m1Var);
    }

    public static /* synthetic */ z b(m1 m1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            m1Var = null;
        }
        return p1.a(m1Var);
    }

    public static final void c(kotlin.coroutines.d dVar, CancellationException cancellationException) {
        m1 m1Var = (m1) dVar.get(m1.X7);
        if (m1Var != null) {
            m1Var.a(cancellationException);
        }
    }

    public static /* synthetic */ void d(kotlin.coroutines.d dVar, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        p1.c(dVar, cancellationException);
    }

    public static final w0 e(m1 m1Var, w0 w0Var) {
        return m1Var.s(new y0(w0Var));
    }

    public static final void g(kotlin.coroutines.d dVar) {
        m1 m1Var = (m1) dVar.get(m1.X7);
        if (m1Var != null) {
            p1.g(m1Var);
        }
    }

    public static final m1 h(kotlin.coroutines.d dVar) {
        m1 m1Var = (m1) dVar.get(m1.X7);
        if (m1Var != null) {
            return m1Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + dVar).toString());
    }

    public static final void f(m1 m1Var) {
        if (m1Var.isActive()) {
        } else {
            throw m1Var.D();
        }
    }
}
