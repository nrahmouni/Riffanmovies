package kotlinx.coroutines.flow.internal;

import hi.m1;
import io.bidmachine.media3.common.text.Cue;
import kotlin.coroutines.d;
import mi.z;
import vh.p;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class SafeCollector_commonKt {
    public static final void a(final SafeCollector<?> safeCollector, d dVar) {
        if (((Number) dVar.fold(0, new p<Integer, d.b, Integer>() { // from class: kotlinx.coroutines.flow.internal.SafeCollector_commonKt$checkContext$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (d.b) obj2);
            }

            public final Integer invoke(int i, d.b bVar) {
                d.c key = bVar.getKey();
                d.b bVar2 = safeCollector.collectContext.get(key);
                if (key != m1.X7) {
                    return Integer.valueOf(bVar != bVar2 ? Cue.TYPE_UNSET : i + 1);
                }
                m1 m1Var = (m1) bVar2;
                wh.p.e(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
                m1 m1VarB = SafeCollector_commonKt.b((m1) bVar, m1Var);
                if (m1VarB == m1Var) {
                    if (m1Var != null) {
                        i++;
                    }
                    return Integer.valueOf(i);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + m1VarB + ", expected child of " + m1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
            }
        })).intValue() == safeCollector.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + safeCollector.collectContext + ",\n\t\tbut emission happened in " + dVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    public static final m1 b(m1 m1Var, m1 m1Var2) {
        while (m1Var != null) {
            if (m1Var == m1Var2) {
                return m1Var;
            }
            if (!(m1Var instanceof z)) {
                return m1Var;
            }
            m1Var = m1Var.getParent();
        }
        return null;
    }
}
