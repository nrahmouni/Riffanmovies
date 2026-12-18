package kotlinx.coroutines.flow;

import ih.s;
import ki.c;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Errors.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class FlowKt__ErrorsKt$catchImpl$2<T> implements c {
    public final /* synthetic */ c<T> a;
    public final /* synthetic */ Ref.ObjectRef<Throwable> b;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ErrorsKt$catchImpl$2(c<? super T> cVar, Ref.ObjectRef<Throwable> objectRef) {
        this.a = cVar;
        this.b = objectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object emit(T t, mh.c<? super s> cVar) throws Throwable {
        FlowKt__ErrorsKt$catchImpl$2$emit$1 flowKt__ErrorsKt$catchImpl$2$emit$1;
        Throwable th;
        FlowKt__ErrorsKt$catchImpl$2<T> flowKt__ErrorsKt$catchImpl$2;
        if (cVar instanceof FlowKt__ErrorsKt$catchImpl$2$emit$1) {
            flowKt__ErrorsKt$catchImpl$2$emit$1 = (FlowKt__ErrorsKt$catchImpl$2$emit$1) cVar;
            int i = flowKt__ErrorsKt$catchImpl$2$emit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ErrorsKt$catchImpl$2$emit$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ErrorsKt$catchImpl$2$emit$1 = new FlowKt__ErrorsKt$catchImpl$2$emit$1(this, cVar);
            }
        } else {
            flowKt__ErrorsKt$catchImpl$2$emit$1 = new FlowKt__ErrorsKt$catchImpl$2$emit$1(this, cVar);
        }
        Object obj = flowKt__ErrorsKt$catchImpl$2$emit$1.result;
        Object objF = nh.a.f();
        int i2 = flowKt__ErrorsKt$catchImpl$2$emit$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__ErrorsKt$catchImpl$2 = (FlowKt__ErrorsKt$catchImpl$2) flowKt__ErrorsKt$catchImpl$2$emit$1.L$0;
            try {
                kotlin.c.b(obj);
                return s.a;
            } catch (Throwable th2) {
                th = th2;
                flowKt__ErrorsKt$catchImpl$2.b.element = th;
                throw th;
            }
        }
        kotlin.c.b(obj);
        try {
            c<T> cVar2 = this.a;
            flowKt__ErrorsKt$catchImpl$2$emit$1.L$0 = this;
            flowKt__ErrorsKt$catchImpl$2$emit$1.label = 1;
            if (cVar2.emit(t, flowKt__ErrorsKt$catchImpl$2$emit$1) == objF) {
                return objF;
            }
            return s.a;
        } catch (Throwable th3) {
            th = th3;
            flowKt__ErrorsKt$catchImpl$2 = this;
            flowKt__ErrorsKt$catchImpl$2.b.element = th;
            throw th;
        }
    }
}
