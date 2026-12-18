package kotlinx.coroutines.flow;

import ih.s;
import ki.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import li.h;
import mh.c;
import oh.d;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class FlowKt__LimitKt$take$$inlined$unsafeFlow$1<T> implements b<T> {
    public final /* synthetic */ b a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @d(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", f = "Limit.kt", l = {115}, m = "collect")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__LimitKt$take$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__LimitKt$take$$inlined$unsafeFlow$1(b bVar, int i) {
        this.a = bVar;
        this.b = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, ki.c, ki.c<? super T>] */
    /* JADX WARN: Type inference failed for: r7v1, types: [ki.c] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public Object collect(ki.c<? super T> cVar, c<? super s> cVar2) {
        AnonymousClass1 anonymousClass1;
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
        try {
            if (i2 == 0) {
                kotlin.c.b(obj);
                Ref.IntRef intRef = new Ref.IntRef();
                b bVar = this.a;
                FlowKt__LimitKt$take$2$1 flowKt__LimitKt$take$2$1 = new FlowKt__LimitKt$take$2$1(intRef, this.b, cVar);
                anonymousClass1.L$0 = cVar;
                anonymousClass1.label = 1;
                Object objCollect = bVar.collect(flowKt__LimitKt$take$2$1, anonymousClass1);
                cVar = objCollect;
                if (objCollect == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z = (ki.c<? super T>) ((ki.c) anonymousClass1.L$0);
                kotlin.c.b(obj);
                cVar = z;
            }
        } catch (AbortFlowException e) {
            h.a(e, cVar);
        }
        return s.a;
    }
}
