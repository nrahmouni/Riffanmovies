package kotlinx.coroutines.flow;

import ih.s;
import ji.j;
import ki.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import li.l;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@d(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", f = "Delay.kt", l = {210}, m = "invokeSuspend")
public final class FlowKt__DelayKt$debounceInternal$1$values$1 extends SuspendLambda implements p<j<? super Object>, c<? super s>, Object> {
    public final /* synthetic */ b<T> $this_debounceInternal;
    private /* synthetic */ Object L$0;
    public int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Delay.kt */
    public static final class AnonymousClass1<T> implements ki.c {
        public final /* synthetic */ j<Object> a;

        public AnonymousClass1(j<Object> jVar) {
            this.a = jVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013 */
        public final Object emit(T t, c<? super s> cVar) {
            FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1;
            if (cVar instanceof FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1) {
                flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 = (FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1) cVar;
                int i = flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 = new FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1(this, cVar);
                }
            } else {
                flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 = new FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1(this, cVar);
            }
            Object obj = flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.result;
            Object objF = nh.a.f();
            int i2 = flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.label;
            if (i2 == 0) {
                kotlin.c.b(obj);
                j<Object> jVar = this.a;
                if (t == null) {
                    t = (T) l.a;
                }
                flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.label = 1;
                if (jVar.w(t, flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__DelayKt$debounceInternal$1$values$1(b<? extends T> bVar, c<? super FlowKt__DelayKt$debounceInternal$1$values$1> cVar) {
        super(2, cVar);
        this.$this_debounceInternal = bVar;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        FlowKt__DelayKt$debounceInternal$1$values$1 flowKt__DelayKt$debounceInternal$1$values$1 = new FlowKt__DelayKt$debounceInternal$1$values$1(this.$this_debounceInternal, cVar);
        flowKt__DelayKt$debounceInternal$1$values$1.L$0 = obj;
        return flowKt__DelayKt$debounceInternal$1$values$1;
    }

    public final Object invoke(j<Object> jVar, c<? super s> cVar) {
        return ((FlowKt__DelayKt$debounceInternal$1$values$1) create(jVar, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            j jVar = (j) this.L$0;
            b<T> bVar = this.$this_debounceInternal;
            ki.c anonymousClass1 = new AnonymousClass1(jVar);
            this.label = 1;
            if (bVar.collect(anonymousClass1, this) == objF) {
                return objF;
            }
        }
        return s.a;
    }
}
