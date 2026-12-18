package kotlinx.coroutines.internal;

import hi.j2;
import kotlin.coroutines.d;
import mi.d0;
import mi.k0;
import vh.p;

/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ThreadContextKt {
    public static final d0 a = new d0("NO_THREAD_ELEMENTS");
    public static final p<Object, d.b, Object> b = new p<Object, d.b, Object>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$countAll$1
        public final Object invoke(Object obj, d.b bVar) {
            if (!(bVar instanceof j2)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
        }
    };
    public static final p<j2<?>, d.b, j2<?>> c = new p<j2<?>, d.b, j2<?>>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$findOne$1
        public final j2<?> invoke(j2<?> j2Var, d.b bVar) {
            if (j2Var != null) {
                return j2Var;
            }
            if (bVar instanceof j2) {
                return (j2) bVar;
            }
            return null;
        }
    };
    public static final p<k0, d.b, k0> d = new p<k0, d.b, k0>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$updateState$1
        public final k0 invoke(k0 k0Var, d.b bVar) {
            if (bVar instanceof j2) {
                j2 j2Var = (j2) bVar;
                k0Var.a(j2Var, j2Var.L(k0Var.a));
            }
            return k0Var;
        }
    };

    public static final Object b(d dVar) {
        Object objFold = dVar.fold(0, b);
        wh.p.d(objFold);
        return objFold;
    }

    public static final void a(d dVar, Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof k0) {
            ((k0) obj).b(dVar);
            return;
        }
        Object objFold = dVar.fold(null, c);
        wh.p.e(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((j2) objFold).g(dVar, obj);
    }

    public static final Object c(d dVar, Object obj) {
        if (obj == null) {
            obj = b(dVar);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return dVar.fold(new k0(dVar, ((Number) obj).intValue()), d);
        }
        wh.p.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((j2) obj).L(dVar);
    }
}
