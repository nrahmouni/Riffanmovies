package kotlinx.coroutines.flow;

import ki.b;
import kotlinx.coroutines.flow.internal.FlowCoroutineKt;
import vh.l;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class FlowKt__DelayKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> b<T> a(b<? extends T> bVar, final long j2) {
        if (j2 >= 0) {
            return j2 == 0 ? bVar : b(bVar, new l<T, Long>() { // from class: kotlinx.coroutines.flow.FlowKt__DelayKt$debounce$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                public final Long m783invoke(T t) {
                    return Long.valueOf(j2);
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
    }

    public static final <T> b<T> b(b<? extends T> bVar, l<? super T, Long> lVar) {
        return FlowCoroutineKt.b(new FlowKt__DelayKt$debounceInternal$1(lVar, bVar, null));
    }
}
