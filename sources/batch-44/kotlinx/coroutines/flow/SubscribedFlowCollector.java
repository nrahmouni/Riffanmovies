package kotlinx.coroutines.flow;

import ih.s;
import io.bidmachine.media3.common.text.Cue;
import ki.c;
import kotlinx.coroutines.flow.internal.SafeCollector;
import vh.p;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class SubscribedFlowCollector<T> implements c<T> {
    public final c<T> a;
    public final p<c<? super T>, mh.c<? super s>, Object> b;

    public Object emit(T t, mh.c<? super s> cVar) {
        return this.a.emit(t, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    public final Object d(mh.c<? super s> cVar) {
        SubscribedFlowCollector$onSubscription$1 subscribedFlowCollector$onSubscription$1;
        SafeCollector safeCollector;
        SubscribedFlowCollector<T> subscribedFlowCollector;
        if (cVar instanceof SubscribedFlowCollector$onSubscription$1) {
            subscribedFlowCollector$onSubscription$1 = (SubscribedFlowCollector$onSubscription$1) cVar;
            int i = subscribedFlowCollector$onSubscription$1.label;
            if ((i & Cue.TYPE_UNSET) != 0) {
                subscribedFlowCollector$onSubscription$1.label = i - Cue.TYPE_UNSET;
            } else {
                subscribedFlowCollector$onSubscription$1 = new SubscribedFlowCollector$onSubscription$1(this, cVar);
            }
        } else {
            subscribedFlowCollector$onSubscription$1 = new SubscribedFlowCollector$onSubscription$1(this, cVar);
        }
        Object obj = subscribedFlowCollector$onSubscription$1.result;
        Object objF = nh.a.f();
        SafeCollector safeCollector2 = subscribedFlowCollector$onSubscription$1.label;
        try {
            if (safeCollector2 != 0) {
                if (safeCollector2 == 1) {
                    safeCollector = (SafeCollector) subscribedFlowCollector$onSubscription$1.L$1;
                    subscribedFlowCollector = (SubscribedFlowCollector) subscribedFlowCollector$onSubscription$1.L$0;
                    kotlin.c.b(obj);
                } else {
                    if (safeCollector2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.c.b(obj);
                }
                return s.a;
            }
            kotlin.c.b(obj);
            safeCollector = new SafeCollector(this.a, subscribedFlowCollector$onSubscription$1.getContext());
            p<c<? super T>, mh.c<? super s>, Object> pVar = this.b;
            subscribedFlowCollector$onSubscription$1.L$0 = this;
            subscribedFlowCollector$onSubscription$1.L$1 = safeCollector;
            subscribedFlowCollector$onSubscription$1.label = 1;
            if (pVar.invoke(safeCollector, subscribedFlowCollector$onSubscription$1) == objF) {
                return objF;
            }
            subscribedFlowCollector = this;
            safeCollector.releaseIntercepted();
            c<T> cVar2 = subscribedFlowCollector.a;
            safeCollector2 = cVar2 instanceof SubscribedFlowCollector;
            if (safeCollector2 == 0) {
                return s.a;
            }
            subscribedFlowCollector$onSubscription$1.L$0 = null;
            subscribedFlowCollector$onSubscription$1.L$1 = null;
            subscribedFlowCollector$onSubscription$1.label = 2;
            if (((SubscribedFlowCollector) cVar2).d(subscribedFlowCollector$onSubscription$1) == objF) {
                return objF;
            }
            return s.a;
        } catch (Throwable th) {
            safeCollector2.releaseIntercepted();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubscribedFlowCollector(c<? super T> cVar, p<? super c<? super T>, ? super mh.c<? super s>, ? extends Object> pVar) {
        this.a = cVar;
        this.b = pVar;
    }
}
