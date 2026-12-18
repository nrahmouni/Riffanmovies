package kotlinx.coroutines.flow;

import hi.m1;
import ih.d;
import ih.s;
import java.util.concurrent.CancellationException;
import ki.b;
import ki.c;
import kotlin.jvm.internal.Ref;
import vh.q;
import wh.p;

/* JADX INFO: compiled from: Errors.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class FlowKt__ErrorsKt {
    public static final <T> b<T> a(b<? extends T> bVar, q<? super c<? super T>, ? super Throwable, ? super mh.c<? super s>, ? extends Object> qVar) {
        return new FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1(bVar, qVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final <T> Object b(b<? extends T> bVar, c<? super T> cVar, mh.c<? super Throwable> cVar2) throws Throwable {
        FlowKt__ErrorsKt$catchImpl$1 flowKt__ErrorsKt$catchImpl$1;
        Throwable th;
        Ref.ObjectRef objectRef;
        if (cVar2 instanceof FlowKt__ErrorsKt$catchImpl$1) {
            flowKt__ErrorsKt$catchImpl$1 = (FlowKt__ErrorsKt$catchImpl$1) cVar2;
            int i = flowKt__ErrorsKt$catchImpl$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ErrorsKt$catchImpl$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(cVar2);
            }
        } else {
            flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(cVar2);
        }
        Object obj = flowKt__ErrorsKt$catchImpl$1.result;
        Object objF = nh.a.f();
        int i2 = flowKt__ErrorsKt$catchImpl$1.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                c flowKt__ErrorsKt$catchImpl$2 = new FlowKt__ErrorsKt$catchImpl$2(cVar, objectRef2);
                flowKt__ErrorsKt$catchImpl$1.L$0 = objectRef2;
                flowKt__ErrorsKt$catchImpl$1.label = 1;
                if (bVar.collect(flowKt__ErrorsKt$catchImpl$2, flowKt__ErrorsKt$catchImpl$1) == objF) {
                    return objF;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                objectRef = objectRef2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ErrorsKt$catchImpl$1.L$0;
            try {
                kotlin.c.b(obj);
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        Throwable th4 = (Throwable) objectRef.element;
        if (d(th, th4) || c(th, flowKt__ErrorsKt$catchImpl$1.getContext())) {
            throw th;
        }
        if (th4 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            d.a(th4, th);
            throw th4;
        }
        d.a(th, th4);
        throw th;
    }

    public static final boolean c(Throwable th, kotlin.coroutines.d dVar) {
        m1 m1Var = (m1) dVar.get(m1.X7);
        if (m1Var == null || !m1Var.isCancelled()) {
            return false;
        }
        return d(th, m1Var.D());
    }

    public static final boolean d(Throwable th, Throwable th2) {
        return th2 != null && p.b(th2, th);
    }
}
