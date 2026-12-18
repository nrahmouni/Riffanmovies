package hi;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class i {
    public static /* synthetic */ Object b(kotlin.coroutines.d dVar, vh.p pVar, int i, Object obj) throws InterruptedException {
        if ((i & 1) != 0) {
            dVar = EmptyCoroutineContext.INSTANCE;
        }
        return h.e(dVar, pVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 */
    public static final <T> T a(kotlin.coroutines.d dVar, vh.p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar) throws InterruptedException {
        a1 a1Var;
        a1 a1VarA;
        kotlin.coroutines.d dVarD;
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.coroutines.c cVar = (kotlin.coroutines.c) dVar.get(kotlin.coroutines.c.Z7);
        if (cVar == null) {
            a1VarA = k2.a.b();
            dVarD = CoroutineContextKt.d(f1.a, dVar.plus(a1VarA));
        } else {
            a1 a1Var2 = null;
            if (cVar instanceof a1) {
                a1Var = (a1) cVar;
            } else {
                a1Var = null;
            }
            if (a1Var != null) {
                if (a1Var.J()) {
                    a1Var2 = a1Var;
                }
                if (a1Var2 != null) {
                    a1VarA = a1Var2;
                } else {
                    a1VarA = k2.a.a();
                }
            } else {
                a1VarA = k2.a.a();
            }
            dVarD = CoroutineContextKt.d(f1.a, dVar);
        }
        g gVar = new g(dVarD, threadCurrentThread, a1VarA);
        gVar.V0(CoroutineStart.DEFAULT, gVar, pVar);
        return (T) gVar.W0();
    }
}
