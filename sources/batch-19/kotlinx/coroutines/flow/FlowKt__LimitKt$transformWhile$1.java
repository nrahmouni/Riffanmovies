package kotlinx.coroutines.flow;

import ih.s;
import ki.b;
import ki.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import li.h;
import oh.d;
import vh.p;
import vh.q;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@d(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", f = "Limit.kt", l = {152}, m = "invokeSuspend")
public final class FlowKt__LimitKt$transformWhile$1<R> extends SuspendLambda implements p<c<? super R>, mh.c<? super s>, Object> {
    public final /* synthetic */ b<T> $this_transformWhile;
    public final /* synthetic */ q<c<? super R>, T, mh.c<? super Boolean>, Object> $transform;
    private /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$transformWhile$1(b<? extends T> bVar, q<? super c<? super R>, ? super T, ? super mh.c<? super Boolean>, ? extends Object> qVar, mh.c<? super FlowKt__LimitKt$transformWhile$1> cVar) {
        super(2, cVar);
        this.$this_transformWhile = bVar;
        this.$transform = qVar;
    }

    public final mh.c<s> create(Object obj, mh.c<?> cVar) {
        FlowKt__LimitKt$transformWhile$1 flowKt__LimitKt$transformWhile$1 = new FlowKt__LimitKt$transformWhile$1(this.$this_transformWhile, this.$transform, cVar);
        flowKt__LimitKt$transformWhile$1.L$0 = obj;
        return flowKt__LimitKt$transformWhile$1;
    }

    public final Object invoke(c<? super R> cVar, mh.c<? super s> cVar2) {
        return ((FlowKt__LimitKt$transformWhile$1) create(cVar, cVar2)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        AbortFlowException e;
        c cVar;
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                cVar = (FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1) this.L$0;
                try {
                    kotlin.c.b(obj);
                } catch (AbortFlowException e2) {
                    e = e2;
                    h.a(e, cVar);
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            c cVar2 = (c) this.L$0;
            b<T> bVar = this.$this_transformWhile;
            c flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1 = new FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1(this.$transform, cVar2);
            try {
                this.L$0 = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1;
                this.label = 1;
                if (bVar.collect(flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1, this) == objF) {
                    return objF;
                }
            } catch (AbortFlowException e3) {
                e = e3;
                cVar = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1;
                h.a(e, cVar);
            }
        }
        return s.a;
    }
}
