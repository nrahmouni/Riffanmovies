package kotlinx.coroutines.flow;

import ih.s;
import ki.c;
import ki.l;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class SubscribedSharedFlow<T> implements l<T> {
    public final l<T> a;
    public final p<c<? super T>, mh.c<? super s>, Object> b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.SubscribedSharedFlow$collect$1, reason: invalid class name */
    /* JADX INFO: compiled from: Share.kt */
    @d(c = "kotlinx.coroutines.flow.SubscribedSharedFlow", f = "Share.kt", l = {409}, m = "collect")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ SubscribedSharedFlow<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SubscribedSharedFlow<T> subscribedSharedFlow, mh.c<? super AnonymousClass1> cVar) {
            super(cVar);
            this.this$0 = subscribedSharedFlow;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object collect(c<? super T> cVar, mh.c<?> cVar2) {
        AnonymousClass1 anonymousClass1;
        if (cVar2 instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar2;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, cVar2);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, cVar2);
        }
        Object obj = anonymousClass1.result;
        Object objF = nh.a.f();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            kotlin.c.b(obj);
            l<T> lVar = this.a;
            SubscribedFlowCollector subscribedFlowCollector = new SubscribedFlowCollector(cVar, this.b);
            anonymousClass1.label = 1;
            if (lVar.collect(subscribedFlowCollector, anonymousClass1) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubscribedSharedFlow(l<? extends T> lVar, p<? super c<? super T>, ? super mh.c<? super s>, ? extends Object> pVar) {
        this.a = lVar;
        this.b = pVar;
    }
}
