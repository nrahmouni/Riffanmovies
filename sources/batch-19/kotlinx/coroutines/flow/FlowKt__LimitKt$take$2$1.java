package kotlinx.coroutines.flow;

import ih.s;
import ki.c;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class FlowKt__LimitKt$take$2$1<T> implements c {
    public final /* synthetic */ Ref.IntRef a;
    public final /* synthetic */ int b;
    public final /* synthetic */ c<T> c;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$take$2$1(Ref.IntRef intRef, int i, c<? super T> cVar) {
        this.a = intRef;
        this.b = i;
        this.c = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object emit(T t, mh.c<? super s> cVar) {
        FlowKt__LimitKt$take$2$1$emit$1 flowKt__LimitKt$take$2$1$emit$1;
        if (cVar instanceof FlowKt__LimitKt$take$2$1$emit$1) {
            flowKt__LimitKt$take$2$1$emit$1 = (FlowKt__LimitKt$take$2$1$emit$1) cVar;
            int i = flowKt__LimitKt$take$2$1$emit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$take$2$1$emit$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$take$2$1$emit$1 = new FlowKt__LimitKt$take$2$1$emit$1(this, cVar);
            }
        } else {
            flowKt__LimitKt$take$2$1$emit$1 = new FlowKt__LimitKt$take$2$1$emit$1(this, cVar);
        }
        Object obj = flowKt__LimitKt$take$2$1$emit$1.result;
        Object objF = nh.a.f();
        int i2 = flowKt__LimitKt$take$2$1$emit$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.c.b(obj);
                return s.a;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            return s.a;
        }
        kotlin.c.b(obj);
        Ref.IntRef intRef = this.a;
        int i3 = intRef.element + 1;
        intRef.element = i3;
        if (i3 < this.b) {
            c<T> cVar2 = this.c;
            flowKt__LimitKt$take$2$1$emit$1.label = 1;
            if (cVar2.emit(t, flowKt__LimitKt$take$2$1$emit$1) == objF) {
                return objF;
            }
            return s.a;
        }
        c<T> cVar3 = this.c;
        flowKt__LimitKt$take$2$1$emit$1.label = 2;
        if (FlowKt__LimitKt.c(cVar3, t, flowKt__LimitKt$take$2$1$emit$1) == objF) {
            return objF;
        }
        return s.a;
    }
}
