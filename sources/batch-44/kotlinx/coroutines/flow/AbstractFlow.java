package kotlinx.coroutines.flow;

import ih.s;
import io.bidmachine.media3.common.text.Cue;
import ki.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.internal.SafeCollector;
import mh.c;
import oh.d;

/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class AbstractFlow<T> implements b<T> {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.AbstractFlow$collect$1, reason: invalid class name */
    /* JADX INFO: compiled from: Flow.kt */
    @d(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {230}, m = "collect")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ AbstractFlow<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AbstractFlow<T> abstractFlow, c<? super AnonymousClass1> cVar) {
            super(cVar);
            this.this$0 = abstractFlow;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return this.this$0.collect(null, this);
        }
    }

    public abstract Object f(ki.c<? super T> cVar, c<? super s> cVar2);

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object collect(ki.c<? super T> cVar, c<? super s> cVar2) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        SafeCollector safeCollector;
        if (cVar2 instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar2;
            int i = anonymousClass1.label;
            if ((i & Cue.TYPE_UNSET) != 0) {
                anonymousClass1.label = i - Cue.TYPE_UNSET;
            } else {
                anonymousClass1 = new AnonymousClass1(this, cVar2);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, cVar2);
        }
        Object obj = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            safeCollector = (SafeCollector) anonymousClass1.L$0;
            try {
                kotlin.c.b(obj);
                safeCollector.releaseIntercepted();
                return s.a;
            } catch (Throwable th2) {
                th = th2;
                safeCollector.releaseIntercepted();
                throw th;
            }
        }
        kotlin.c.b(obj);
        SafeCollector safeCollector2 = new SafeCollector(cVar, anonymousClass1.getContext());
        try {
            anonymousClass1.L$0 = safeCollector2;
            anonymousClass1.label = 1;
            if (f(safeCollector2, anonymousClass1) == objF) {
                return objF;
            }
            safeCollector = safeCollector2;
            safeCollector.releaseIntercepted();
            return s.a;
        } catch (Throwable th3) {
            th = th3;
            safeCollector = safeCollector2;
            safeCollector.releaseIntercepted();
            throw th;
        }
    }
}
