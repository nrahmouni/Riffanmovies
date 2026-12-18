package kotlinx.coroutines.flow;

import ih.s;
import ki.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.internal.SafeCollector;
import mh.c;
import oh.d;
import vh.p;
import wh.n;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1<T> implements b<T> {
    public final /* synthetic */ p a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @d(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {116, 120}, m = "collect")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1(p pVar, b bVar) {
        this.a = pVar;
        this.b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0082 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object collect(ki.c<? super T> cVar, c<? super s> cVar2) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        SafeCollector safeCollector;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1<T> flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        ki.c<? super T> cVar3;
        b bVar;
        if (cVar2 instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar2;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar2);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar2);
        }
        Object obj = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            SafeCollector safeCollector2 = new SafeCollector(cVar, anonymousClass1.getContext());
            try {
                p pVar = this.a;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = cVar;
                anonymousClass1.L$2 = safeCollector2;
                anonymousClass1.label = 1;
                n.c(6);
                Object objInvoke = pVar.invoke(safeCollector2, anonymousClass1);
                n.c(7);
                if (objInvoke == objF) {
                    return objF;
                }
                flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = this;
                cVar3 = cVar;
                safeCollector = safeCollector2;
                safeCollector.releaseIntercepted();
                bVar = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.b;
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                if (bVar.collect(cVar3, anonymousClass1) == objF) {
                    return objF;
                }
            } catch (Throwable th2) {
                th = th2;
                safeCollector = safeCollector2;
                safeCollector.releaseIntercepted();
                throw th;
            }
        } else if (i2 == 1) {
            safeCollector = (SafeCollector) anonymousClass1.L$2;
            cVar3 = (ki.c) anonymousClass1.L$1;
            flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1) anonymousClass1.L$0;
            try {
                kotlin.c.b(obj);
                safeCollector.releaseIntercepted();
                bVar = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.b;
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                if (bVar.collect(cVar3, anonymousClass1) == objF) {
                    return objF;
                }
            } catch (Throwable th3) {
                th = th3;
                safeCollector.releaseIntercepted();
                throw th;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
        }
        return s.a;
    }
}
