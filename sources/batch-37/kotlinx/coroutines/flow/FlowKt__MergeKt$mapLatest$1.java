package kotlinx.coroutines.flow;

import ih.s;
import ki.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import oh.d;
import vh.p;
import vh.q;

/* JADX INFO: Add missing generic type declarations: [R, T] */
/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@d(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", f = "Merge.kt", l = {217, 217}, m = "invokeSuspend")
public final class FlowKt__MergeKt$mapLatest$1<R, T> extends SuspendLambda implements q<c<? super R>, T, mh.c<? super s>, Object> {
    public final /* synthetic */ p<T, mh.c<? super R>, Object> $transform;
    private /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__MergeKt$mapLatest$1(p<? super T, ? super mh.c<? super R>, ? extends Object> pVar, mh.c<? super FlowKt__MergeKt$mapLatest$1> cVar) {
        super(3, cVar);
        this.$transform = pVar;
    }

    public final Object invoke(c<? super R> cVar, T t3, mh.c<? super s> cVar2) {
        FlowKt__MergeKt$mapLatest$1 flowKt__MergeKt$mapLatest$1 = new FlowKt__MergeKt$mapLatest$1(this.$transform, cVar2);
        flowKt__MergeKt$mapLatest$1.L$0 = cVar;
        flowKt__MergeKt$mapLatest$1.L$1 = t3;
        return flowKt__MergeKt$mapLatest$1.invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        c cVar;
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                cVar = (c) this.L$0;
                kotlin.c.b(obj);
            }
            return s.a;
        }
        kotlin.c.b(obj);
        cVar = (c) this.L$0;
        Object obj2 = this.L$1;
        p<T, mh.c<? super R>, Object> pVar = this.$transform;
        this.L$0 = cVar;
        this.label = 1;
        obj = pVar.invoke(obj2, this);
        if (obj == objF) {
            return objF;
        }
        this.L$0 = null;
        this.label = 2;
        if (cVar.emit(obj, this) == objF) {
            return objF;
        }
        return s.a;
    }
}
