package kotlinx.coroutines.flow;

import ih.s;
import ki.c;
import kotlin.jvm.internal.Ref;
import vh.p;

/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class FlowKt__LimitKt$dropWhile$1$1<T> implements c {
    public final /* synthetic */ Ref.BooleanRef a;
    public final /* synthetic */ c<T> b;
    public final /* synthetic */ p<T, mh.c<? super Boolean>, Object> c;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$dropWhile$1$1(Ref.BooleanRef booleanRef, c<? super T> cVar, p<? super T, ? super mh.c<? super Boolean>, ? extends Object> pVar) {
        this.a = booleanRef;
        this.b = cVar;
        this.c = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0074 */
    /* JADX WARN: Code duplicated, block: B:33:0x0087 */
    /* JADX WARN: Code duplicated, block: B:36:0x008b */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object emit(T t, mh.c<? super s> cVar) {
        FlowKt__LimitKt$dropWhile$1$1$emit$1 flowKt__LimitKt$dropWhile$1$1$emit$1;
        FlowKt__LimitKt$dropWhile$1$1<T> flowKt__LimitKt$dropWhile$1$1;
        c<T> cVar2;
        if (cVar instanceof FlowKt__LimitKt$dropWhile$1$1$emit$1) {
            flowKt__LimitKt$dropWhile$1$1$emit$1 = (FlowKt__LimitKt$dropWhile$1$1$emit$1) cVar;
            int i = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$dropWhile$1$1$emit$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, cVar);
            }
        } else {
            flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, cVar);
        }
        Object objInvoke = flowKt__LimitKt$dropWhile$1$1$emit$1.result;
        Object objF = nh.a.f();
        int i2 = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
        if (i2 == 0) {
            kotlin.c.b(objInvoke);
            if (this.a.element) {
                c<T> cVar3 = this.b;
                flowKt__LimitKt$dropWhile$1$1$emit$1.label = 1;
                if (cVar3.emit(t, flowKt__LimitKt$dropWhile$1$1$emit$1) == objF) {
                    return objF;
                }
                return s.a;
            }
            p<T, mh.c<? super Boolean>, Object> pVar = this.c;
            flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = this;
            flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = t;
            flowKt__LimitKt$dropWhile$1$1$emit$1.label = 2;
            objInvoke = pVar.invoke(t, flowKt__LimitKt$dropWhile$1$1$emit$1);
            if (objInvoke == objF) {
                return objF;
            }
            flowKt__LimitKt$dropWhile$1$1 = this;
            if (!((Boolean) objInvoke).booleanValue()) {
                return s.a;
            }
            flowKt__LimitKt$dropWhile$1$1.a.element = true;
            cVar2 = flowKt__LimitKt$dropWhile$1$1.b;
            flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = null;
            flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = null;
            flowKt__LimitKt$dropWhile$1$1$emit$1.label = 3;
            if (cVar2.emit(t, flowKt__LimitKt$dropWhile$1$1$emit$1) == objF) {
                return objF;
            }
        } else {
            if (i2 == 1) {
                kotlin.c.b(objInvoke);
                return s.a;
            }
            if (i2 == 2) {
                t = (T) flowKt__LimitKt$dropWhile$1$1$emit$1.L$1;
                flowKt__LimitKt$dropWhile$1$1 = (FlowKt__LimitKt$dropWhile$1$1) flowKt__LimitKt$dropWhile$1$1$emit$1.L$0;
                kotlin.c.b(objInvoke);
                if (!((Boolean) objInvoke).booleanValue()) {
                    return s.a;
                }
                flowKt__LimitKt$dropWhile$1$1.a.element = true;
                cVar2 = flowKt__LimitKt$dropWhile$1$1.b;
                flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = null;
                flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = null;
                flowKt__LimitKt$dropWhile$1$1$emit$1.label = 3;
                if (cVar2.emit(t, flowKt__LimitKt$dropWhile$1$1$emit$1) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(objInvoke);
            }
        }
        return s.a;
    }
}
