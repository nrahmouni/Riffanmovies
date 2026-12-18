package kotlinx.coroutines.flow;

import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;
import mh.c;
import oh.d;
import vh.l;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@d(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", l = {232}, m = "invokeSuspend")
public final class FlowKt__DelayKt$debounceInternal$1$3$1 extends SuspendLambda implements l<c<? super s>, Object> {
    public final /* synthetic */ ki.c<T> $downstream;
    public final /* synthetic */ Ref.ObjectRef<Object> $lastValue;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__DelayKt$debounceInternal$1$3$1(ki.c<? super T> cVar, Ref.ObjectRef<Object> objectRef, c<? super FlowKt__DelayKt$debounceInternal$1$3$1> cVar2) {
        super(1, cVar2);
        this.$downstream = cVar;
        this.$lastValue = objectRef;
    }

    public final c<s> create(c<?> cVar) {
        return new FlowKt__DelayKt$debounceInternal$1$3$1(this.$downstream, this.$lastValue, cVar);
    }

    public final Object invoke(c<? super s> cVar) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$1) create(cVar)).invokeSuspend(s.a);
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
            ki.c<T> cVar = this.$downstream;
            Object obj2 = li.l.a;
            Object obj3 = this.$lastValue.element;
            if (obj3 == obj2) {
                obj3 = null;
            }
            this.label = 1;
            if (cVar.emit(obj3, this) == objF) {
                return objF;
            }
        }
        this.$lastValue.element = null;
        return s.a;
    }
}
