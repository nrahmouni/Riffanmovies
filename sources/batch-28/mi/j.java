package mi;

import hi.a1;
import hi.k2;
import hi.m1;
import hi.m2;
import hi.r0;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class j {
    public static final d0 a = new d0("UNDEFINED");
    public static final d0 b = new d0("REUSABLE_CLAIMED");

    public static final <T> void b(mh.c<? super T> cVar, Object obj, vh.l<? super Throwable, ih.s> lVar) {
        boolean z;
        if (!(cVar instanceof i)) {
            cVar.resumeWith(obj);
            return;
        }
        i iVar = (i) cVar;
        Object objC = hi.e0.c(obj, lVar);
        if (iVar.d.isDispatchNeeded(iVar.getContext())) {
            iVar.f = objC;
            ((r0) iVar).c = 1;
            iVar.d.dispatch(iVar.getContext(), iVar);
            return;
        }
        a1 a1VarB = k2.a.b();
        if (a1VarB.B()) {
            iVar.f = objC;
            ((r0) iVar).c = 1;
            a1VarB.x(iVar);
            return;
        }
        a1VarB.z(true);
        try {
            m1 m1Var = (m1) iVar.getContext().get(m1.X7);
            if (m1Var == null || m1Var.isActive()) {
                z = false;
            } else {
                CancellationException cancellationExceptionD = m1Var.D();
                iVar.a(objC, cancellationExceptionD);
                Result.a aVar = Result.Companion;
                iVar.resumeWith(Result.constructor-impl(kotlin.c.a(cancellationExceptionD)));
                z = true;
            }
            if (!z) {
                mh.c<T> cVar2 = iVar.e;
                Object obj2 = iVar.g;
                kotlin.coroutines.d context = cVar2.getContext();
                Object objC2 = ThreadContextKt.c(context, obj2);
                m2 m2VarG = objC2 != ThreadContextKt.a ? CoroutineContextKt.g(cVar2, context, objC2) : null;
                try {
                    iVar.e.resumeWith(obj);
                    ih.s sVar = ih.s.a;
                    if (m2VarG == null || m2VarG.W0()) {
                        ThreadContextKt.a(context, objC2);
                    }
                } catch (Throwable th) {
                    if (m2VarG == null || m2VarG.W0()) {
                        ThreadContextKt.a(context, objC2);
                    }
                    throw th;
                }
            }
            while (a1VarB.I()) {
            }
        } catch (Throwable th2) {
            try {
                iVar.h(th2, null);
            } finally {
                a1VarB.r(true);
            }
        }
    }

    public static /* synthetic */ void c(mh.c cVar, Object obj, vh.l lVar, int i, Object obj2) {
        if ((i & 2) != 0) {
            lVar = null;
        }
        b(cVar, obj, lVar);
    }

    public static final boolean d(i<? super ih.s> iVar) {
        ih.s sVar = ih.s.a;
        a1 a1VarB = k2.a.b();
        if (a1VarB.E()) {
            return false;
        }
        if (a1VarB.B()) {
            iVar.f = sVar;
            ((r0) iVar).c = 1;
            a1VarB.x(iVar);
            return true;
        }
        a1VarB.z(true);
        try {
            iVar.run();
            do {
            } while (a1VarB.I());
        } catch (Throwable th) {
            try {
                iVar.h(th, null);
            } finally {
                a1VarB.r(true);
            }
        }
        return false;
    }
}
