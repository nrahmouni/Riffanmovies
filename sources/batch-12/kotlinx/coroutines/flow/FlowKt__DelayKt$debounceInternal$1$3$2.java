package kotlinx.coroutines.flow;

import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;
import li.l;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@d(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", l = {242}, m = "invokeSuspend")
public final class FlowKt__DelayKt$debounceInternal$1$3$2 extends SuspendLambda implements p<kotlinx.coroutines.channels.a<? extends Object>, c<? super s>, Object> {
    public final /* synthetic */ ki.c<T> $downstream;
    public final /* synthetic */ Ref.ObjectRef<Object> $lastValue;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__DelayKt$debounceInternal$1$3$2(Ref.ObjectRef<Object> objectRef, ki.c<? super T> cVar, c<? super FlowKt__DelayKt$debounceInternal$1$3$2> cVar2) {
        super(2, cVar2);
        this.$lastValue = objectRef;
        this.$downstream = cVar;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        FlowKt__DelayKt$debounceInternal$1$3$2 flowKt__DelayKt$debounceInternal$1$3$2 = new FlowKt__DelayKt$debounceInternal$1$3$2(this.$lastValue, this.$downstream, cVar);
        flowKt__DelayKt$debounceInternal$1$3$2.L$0 = obj;
        return flowKt__DelayKt$debounceInternal$1$3$2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m784invokeWpGqRn0(((kotlinx.coroutines.channels.a) obj).k(), (c) obj2);
    }

    /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m784invokeWpGqRn0(Object obj, c<? super s> cVar) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$2) create(kotlinx.coroutines.channels.a.b(obj), cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.ObjectRef<Object> objectRef;
        Ref.ObjectRef<Object> objectRef2;
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef2 = (Ref.ObjectRef) this.L$1;
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            Object objK = ((kotlinx.coroutines.channels.a) this.L$0).k();
            objectRef = this.$lastValue;
            boolean z = objK instanceof kotlinx.coroutines.channels.a.c;
            if (!z) {
                objectRef.element = objK;
            }
            ki.c<T> cVar = this.$downstream;
            if (z) {
                Throwable thE = kotlinx.coroutines.channels.a.e(objK);
                if (thE == null) {
                    Object obj2 = objectRef.element;
                    if (obj2 != null) {
                        if (obj2 == l.a) {
                            obj2 = null;
                        }
                        this.L$0 = objK;
                        this.L$1 = objectRef;
                        this.label = 1;
                        if (cVar.emit(obj2, this) == objF) {
                            return objF;
                        }
                        objectRef2 = objectRef;
                    }
                    objectRef.element = l.c;
                } else {
                    throw thE;
                }
            }
            return s.a;
        }
        objectRef = objectRef2;
        objectRef.element = l.c;
        return s.a;
    }
}
