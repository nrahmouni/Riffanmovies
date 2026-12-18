package hi;

import kotlin.Result;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class s0 {
    public static final boolean b(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean c(int i) {
        return i == 2;
    }

    public static final void e(r0<?> r0Var) {
        a1 a1VarB = k2.a.b();
        if (a1VarB.B()) {
            a1VarB.x(r0Var);
            return;
        }
        a1VarB.z(true);
        try {
            d(r0Var, r0Var.c(), true);
            do {
            } while (a1VarB.I());
        } catch (Throwable th) {
            try {
                r0Var.h(th, null);
            } finally {
                a1VarB.r(true);
            }
        }
    }

    public static final <T> void a(r0<? super T> r0Var, int i) {
        boolean z;
        mh.c cVarC = r0Var.c();
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (cVarC instanceof mi.i) && b(i) == b(r0Var.c)) {
            CoroutineDispatcher coroutineDispatcher = ((mi.i) cVarC).d;
            kotlin.coroutines.d context = cVarC.getContext();
            if (coroutineDispatcher.isDispatchNeeded(context)) {
                coroutineDispatcher.dispatch(context, r0Var);
                return;
            } else {
                e(r0Var);
                return;
            }
        }
        d(r0Var, cVarC, z);
    }

    public static final <T> void d(r0<? super T> r0Var, mh.c<? super T> cVar, boolean z) {
        Object objG;
        m2 m2VarG;
        boolean zW0;
        Object objI = r0Var.i();
        Throwable thF = r0Var.f(objI);
        if (thF != null) {
            Result.a aVar = Result.Companion;
            objG = kotlin.c.a(thF);
        } else {
            Result.a aVar2 = Result.Companion;
            objG = r0Var.g(objI);
        }
        Object obj = Result.constructor-impl(objG);
        if (z) {
            wh.p.e(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            mi.i iVar = (mi.i) cVar;
            mh.c cVar2 = iVar.e;
            Object obj2 = iVar.g;
            kotlin.coroutines.d context = cVar2.getContext();
            Object objC = ThreadContextKt.c(context, obj2);
            if (objC != ThreadContextKt.a) {
                m2VarG = CoroutineContextKt.g(cVar2, context, objC);
            } else {
                m2VarG = null;
            }
            try {
                iVar.e.resumeWith(obj);
                ih.s sVar = ih.s.a;
                if (m2VarG != null) {
                    if (!zW0) {
                        return;
                    }
                }
                return;
            } finally {
                if (m2VarG == null || m2VarG.W0()) {
                    ThreadContextKt.a(context, objC);
                }
            }
        }
        cVar.resumeWith(obj);
    }
}
