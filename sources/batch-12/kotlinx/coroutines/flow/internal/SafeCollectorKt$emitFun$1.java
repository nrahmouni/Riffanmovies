package kotlinx.coroutines.flow.internal;

import ih.s;
import ki.c;
import kotlin.jvm.internal.FunctionReferenceImpl;
import vh.q;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public /* synthetic */ class SafeCollectorKt$emitFun$1 extends FunctionReferenceImpl implements q<c<? super Object>, Object, mh.c<? super s>, Object> {
    public static final SafeCollectorKt$emitFun$1 INSTANCE = new SafeCollectorKt$emitFun$1();

    public SafeCollectorKt$emitFun$1() {
        super(3, c.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    public final Object invoke(c<Object> cVar, Object obj, mh.c<? super s> cVar2) {
        return cVar.emit(obj, cVar2);
    }
}
