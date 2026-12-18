package kotlinx.coroutines.flow;

import ih.d;
import ih.s;
import ki.b;
import ki.c;
import ki.t;
import vh.p;
import vh.q;

/* JADX INFO: compiled from: Emitters.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class FlowKt__EmittersKt {
    public static final void b(c<?> cVar) throws Throwable {
        if (cVar instanceof t) {
            throw ((t) cVar).a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final <T> Object c(c<? super T> cVar, q<? super c<? super T>, ? super Throwable, ? super mh.c<? super s>, ? extends Object> qVar, Throwable th, mh.c<? super s> cVar2) {
        FlowKt__EmittersKt$invokeSafely$1 flowKt__EmittersKt$invokeSafely$1;
        if (cVar2 instanceof FlowKt__EmittersKt$invokeSafely$1) {
            flowKt__EmittersKt$invokeSafely$1 = (FlowKt__EmittersKt$invokeSafely$1) cVar2;
            int i = flowKt__EmittersKt$invokeSafely$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$invokeSafely$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(cVar2);
            }
        } else {
            flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(cVar2);
        }
        Object obj = flowKt__EmittersKt$invokeSafely$1.result;
        Object objF = nh.a.f();
        int i2 = flowKt__EmittersKt$invokeSafely$1.label;
        try {
            if (i2 == 0) {
                kotlin.c.b(obj);
                flowKt__EmittersKt$invokeSafely$1.L$0 = th;
                flowKt__EmittersKt$invokeSafely$1.label = 1;
                if (qVar.invoke(cVar, th, flowKt__EmittersKt$invokeSafely$1) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) flowKt__EmittersKt$invokeSafely$1.L$0;
                kotlin.c.b(obj);
            }
            return s.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                d.a(th2, th);
            }
            throw th2;
        }
    }

    public static final <T> b<T> d(b<? extends T> bVar, q<? super c<? super T>, ? super Throwable, ? super mh.c<? super s>, ? extends Object> qVar) {
        return new FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(bVar, qVar);
    }

    public static final <T> b<T> e(b<? extends T> bVar, p<? super c<? super T>, ? super mh.c<? super s>, ? extends Object> pVar) {
        return new FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1(pVar, bVar);
    }
}
