package kotlinx.coroutines.flow.internal;

import hi.i0;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;
import vh.q;

/* JADX INFO: compiled from: FlowCoroutine.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@d(c = "kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$1$1", f = "FlowCoroutine.kt", l = {51}, m = "invokeSuspend")
public final class FlowCoroutineKt$scopedFlow$1$1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
    public final /* synthetic */ q<i0, ki.c<? super R>, c<? super s>, Object> $block;
    public final /* synthetic */ ki.c<R> $this_unsafeFlow;
    private /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowCoroutineKt$scopedFlow$1$1(q<? super i0, ? super ki.c<? super R>, ? super c<? super s>, ? extends Object> qVar, ki.c<? super R> cVar, c<? super FlowCoroutineKt$scopedFlow$1$1> cVar2) {
        super(2, cVar2);
        this.$block = qVar;
        this.$this_unsafeFlow = cVar;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        FlowCoroutineKt$scopedFlow$1$1 flowCoroutineKt$scopedFlow$1$1 = new FlowCoroutineKt$scopedFlow$1$1(this.$block, this.$this_unsafeFlow, cVar);
        flowCoroutineKt$scopedFlow$1$1.L$0 = obj;
        return flowCoroutineKt$scopedFlow$1$1;
    }

    public final Object invoke(i0 i0Var, c<? super s> cVar) {
        return ((FlowCoroutineKt$scopedFlow$1$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = a.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            Object obj2 = (i0) this.L$0;
            q<i0, ki.c<? super R>, c<? super s>, Object> qVar = this.$block;
            Object obj3 = this.$this_unsafeFlow;
            this.label = 1;
            if (qVar.invoke(obj2, obj3, this) == objF) {
                return objF;
            }
        }
        return s.a;
    }
}
