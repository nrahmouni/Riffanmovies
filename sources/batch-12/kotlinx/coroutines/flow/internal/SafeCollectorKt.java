package kotlinx.coroutines.flow.internal;

import ih.s;
import ki.c;
import vh.q;
import wh.p;
import wh.w;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SafeCollectorKt {
    public static final q<c<Object>, Object, mh.c<? super s>, Object> a;

    static {
        SafeCollectorKt$emitFun$1 safeCollectorKt$emitFun$1 = SafeCollectorKt$emitFun$1.INSTANCE;
        p.e(safeCollectorKt$emitFun$1, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        a = (q) w.d(safeCollectorKt$emitFun$1, 3);
    }
}
