package kotlinx.coroutines.flow;

import ih.s;
import ki.b;
import ki.c;
import ki.d;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import vh.p;
import vh.q;

/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class FlowKt__LimitKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class a<T> implements b<T> {
        public final /* synthetic */ b a;
        public final /* synthetic */ p b;

        public a(b bVar, p pVar) {
            this.a = bVar;
            this.b = pVar;
        }

        public Object collect(c<? super T> cVar, mh.c<? super s> cVar2) {
            Object objCollect = this.a.collect(new FlowKt__LimitKt$dropWhile$1$1(new Ref.BooleanRef(), cVar, this.b), cVar2);
            return objCollect == nh.a.f() ? objCollect : s.a;
        }
    }

    public static final <T> b<T> b(b<? extends T> bVar, p<? super T, ? super mh.c<? super Boolean>, ? extends Object> pVar) {
        return new a(bVar, pVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final <T> Object c(c<? super T> cVar, T t, mh.c<? super s> cVar2) {
        FlowKt__LimitKt$emitAbort$1 flowKt__LimitKt$emitAbort$1;
        if (cVar2 instanceof FlowKt__LimitKt$emitAbort$1) {
            flowKt__LimitKt$emitAbort$1 = (FlowKt__LimitKt$emitAbort$1) cVar2;
            int i = flowKt__LimitKt$emitAbort$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$emitAbort$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$emitAbort$1 = new FlowKt__LimitKt$emitAbort$1(cVar2);
            }
        } else {
            flowKt__LimitKt$emitAbort$1 = new FlowKt__LimitKt$emitAbort$1(cVar2);
        }
        Object obj = flowKt__LimitKt$emitAbort$1.result;
        Object objF = nh.a.f();
        int i2 = flowKt__LimitKt$emitAbort$1.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            flowKt__LimitKt$emitAbort$1.L$0 = cVar;
            flowKt__LimitKt$emitAbort$1.label = 1;
            if (cVar.emit(t, flowKt__LimitKt$emitAbort$1) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (c) flowKt__LimitKt$emitAbort$1.L$0;
            kotlin.c.b(obj);
        }
        throw new AbortFlowException(cVar);
    }

    public static final <T> b<T> d(b<? extends T> bVar, int i) {
        if (i > 0) {
            return new FlowKt__LimitKt$take$$inlined$unsafeFlow$1(bVar, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " should be positive").toString());
    }

    public static final <T, R> b<R> e(b<? extends T> bVar, q<? super c<? super R>, ? super T, ? super mh.c<? super Boolean>, ? extends Object> qVar) {
        return d.t(new FlowKt__LimitKt$transformWhile$1(bVar, qVar, null));
    }
}
