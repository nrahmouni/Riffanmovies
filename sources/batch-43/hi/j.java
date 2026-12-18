package hi;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class j {
    public static /* synthetic */ m0 b(i0 i0Var, kotlin.coroutines.d dVar, CoroutineStart coroutineStart, vh.p pVar, int i, Object obj) {
        if ((i & 1) != 0) {
            dVar = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return h.a(i0Var, dVar, coroutineStart, pVar);
    }

    public static /* synthetic */ m1 d(i0 i0Var, kotlin.coroutines.d dVar, CoroutineStart coroutineStart, vh.p pVar, int i, Object obj) {
        if ((i & 1) != 0) {
            dVar = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return h.c(i0Var, dVar, coroutineStart, pVar);
    }

    public static final <T> m0<T> a(i0 i0Var, kotlin.coroutines.d dVar, CoroutineStart coroutineStart, vh.p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar) {
        n0 n0Var;
        kotlin.coroutines.d dVarD = CoroutineContextKt.d(i0Var, dVar);
        if (coroutineStart.isLazy()) {
            n0Var = new v1(dVarD, pVar);
        } else {
            n0Var = new n0(dVarD, true);
        }
        ((a) n0Var).V0(coroutineStart, n0Var, pVar);
        return (m0<T>) n0Var;
    }

    public static final m1 c(i0 i0Var, kotlin.coroutines.d dVar, CoroutineStart coroutineStart, vh.p<? super i0, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        a g2Var;
        kotlin.coroutines.d dVarD = CoroutineContextKt.d(i0Var, dVar);
        if (coroutineStart.isLazy()) {
            g2Var = new w1(dVarD, pVar);
        } else {
            g2Var = new g2(dVarD, true);
        }
        g2Var.V0(coroutineStart, g2Var, pVar);
        return g2Var;
    }

    public static final <T> Object e(kotlin.coroutines.d dVar, vh.p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        Object objW0;
        kotlin.coroutines.d context = cVar.getContext();
        kotlin.coroutines.d dVarE = CoroutineContextKt.e(context, dVar);
        p1.h(dVarE);
        if (dVarE == context) {
            mi.z zVar = new mi.z(dVarE, cVar);
            objW0 = ni.b.c(zVar, zVar, pVar);
        } else {
            kotlin.coroutines.c.b bVar = kotlin.coroutines.c.Z7;
            if (wh.p.b(dVarE.get(bVar), context.get(bVar))) {
                m2 m2Var = new m2(dVarE, cVar);
                kotlin.coroutines.d context2 = m2Var.getContext();
                Object objC = ThreadContextKt.c(context2, null);
                try {
                    Object objC2 = ni.b.c(m2Var, m2Var, pVar);
                    ThreadContextKt.a(context2, objC);
                    objW0 = objC2;
                } catch (Throwable th) {
                    ThreadContextKt.a(context2, objC);
                    throw th;
                }
            } else {
                q0 q0Var = new q0(dVarE, cVar);
                ni.a.e(pVar, q0Var, q0Var, null, 4, null);
                objW0 = q0Var.W0();
            }
        }
        if (objW0 == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objW0;
    }
}
