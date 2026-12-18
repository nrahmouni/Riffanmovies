package kotlinx.coroutines.flow;

import ih.s;
import ki.b;
import ki.t;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.internal.SafeCollector;
import mh.c;
import oh.d;
import vh.q;
import wh.n;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1<T> implements b<T> {
    public final /* synthetic */ b a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @d(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {114, 121, 128}, m = "collect")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(b bVar, q qVar) {
        this.a = bVar;
        this.b = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0086 */
    /* JADX WARN: Code duplicated, block: B:35:0x0087 */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab */
    /* JADX WARN: Code duplicated, block: B:56:? */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object collect(ki.c<? super T> cVar, c<? super s> cVar2) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1<T> flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
        t tVar;
        q qVar;
        SafeCollector safeCollector;
        Throwable th2;
        SafeCollector safeCollector2;
        Object objInvoke;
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
            try {
                b bVar = this.a;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = cVar;
                anonymousClass1.label = 1;
                if (bVar.collect(cVar, anonymousClass1) == objF) {
                    return objF;
                }
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                safeCollector = new SafeCollector(cVar, anonymousClass1.getContext());
                try {
                    q qVar2 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.b;
                    anonymousClass1.L$0 = safeCollector;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    n.c(6);
                    objInvoke = qVar2.invoke(safeCollector, null, anonymousClass1);
                    n.c(7);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    safeCollector2 = safeCollector;
                    safeCollector2.releaseIntercepted();
                    return s.a;
                } catch (Throwable th3) {
                    th2 = th3;
                    safeCollector2 = safeCollector;
                    safeCollector2.releaseIntercepted();
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                tVar = new t(th);
                qVar = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.b;
                anonymousClass1.L$0 = th;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                if (FlowKt__EmittersKt.c(tVar, qVar, th, anonymousClass1) == objF) {
                    return objF;
                }
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Throwable th5 = (Throwable) anonymousClass1.L$0;
                kotlin.c.b(obj);
                throw th5;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            safeCollector2 = (SafeCollector) anonymousClass1.L$0;
            try {
                kotlin.c.b(obj);
                safeCollector2.releaseIntercepted();
                return s.a;
            } catch (Throwable th6) {
                th2 = th6;
                safeCollector2.releaseIntercepted();
                throw th2;
            }
        }
        cVar = (ki.c) anonymousClass1.L$1;
        flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) anonymousClass1.L$0;
        try {
            kotlin.c.b(obj);
            safeCollector = new SafeCollector(cVar, anonymousClass1.getContext());
            try {
                q qVar3 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.b;
                anonymousClass1.L$0 = safeCollector;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                n.c(6);
                objInvoke = qVar3.invoke(safeCollector, null, anonymousClass1);
                n.c(7);
                if (objInvoke == objF) {
                    return objF;
                }
                safeCollector2 = safeCollector;
                safeCollector2.releaseIntercepted();
                return s.a;
            } catch (Throwable th7) {
                th2 = th7;
                safeCollector2 = safeCollector;
                safeCollector2.releaseIntercepted();
                throw th2;
            }
        } catch (Throwable th8) {
            th = th8;
            tVar = new t(th);
            qVar = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.b;
            anonymousClass1.L$0 = th;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 2;
            if (FlowKt__EmittersKt.c(tVar, qVar, th, anonymousClass1) == objF) {
                return objF;
            }
            throw th;
        }
    }
}
