package hi;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: CoroutineScope.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class j0 {
    public static final i0 a(kotlin.coroutines.d dVar) {
        if (dVar.get(m1.X7) == null) {
            dVar = dVar.plus(p1.b(null, 1, null));
        }
        return new mi.f(dVar);
    }

    public static final i0 b() {
        return new mi.f(i2.b(null, 1, null).plus(u0.c()));
    }

    public static /* synthetic */ void d(i0 i0Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        c(i0Var, cancellationException);
    }

    public static final <R> Object e(vh.p<? super i0, ? super mh.c<? super R>, ? extends Object> pVar, mh.c<? super R> cVar) {
        mi.z zVar = new mi.z(cVar.getContext(), cVar);
        Object objC = ni.b.c(zVar, zVar, pVar);
        if (objC == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objC;
    }

    public static final i0 h(i0 i0Var, kotlin.coroutines.d dVar) {
        return new mi.f(i0Var.getCoroutineContext().plus(dVar));
    }

    public static final void c(i0 i0Var, CancellationException cancellationException) {
        m1 m1Var = (m1) i0Var.getCoroutineContext().get(m1.X7);
        if (m1Var != null) {
            m1Var.a(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + i0Var).toString());
    }

    public static final void f(i0 i0Var) {
        p1.h(i0Var.getCoroutineContext());
    }

    public static final boolean g(i0 i0Var) {
        m1 m1Var = (m1) i0Var.getCoroutineContext().get(m1.X7);
        if (m1Var != null) {
            return m1Var.isActive();
        }
        return true;
    }
}
