package kotlinx.coroutines.flow;

import ih.s;
import ji.j;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import mh.c;
import vh.p;
import wh.i;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class CallbackFlowBuilder<T> extends ki.a<T> {
    public final p<j<? super T>, c<? super s>, Object> e;

    public /* synthetic */ CallbackFlowBuilder(p pVar, d dVar, int i, BufferOverflow bufferOverflow, int i2, i iVar) {
        this(pVar, (i2 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : dVar, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object h(j<? super T> jVar, c<? super s> cVar) {
        CallbackFlowBuilder$collectTo$1 callbackFlowBuilder$collectTo$1;
        if (cVar instanceof CallbackFlowBuilder$collectTo$1) {
            callbackFlowBuilder$collectTo$1 = (CallbackFlowBuilder$collectTo$1) cVar;
            int i = callbackFlowBuilder$collectTo$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                callbackFlowBuilder$collectTo$1.label = i - Integer.MIN_VALUE;
            } else {
                callbackFlowBuilder$collectTo$1 = new CallbackFlowBuilder$collectTo$1(this, cVar);
            }
        } else {
            callbackFlowBuilder$collectTo$1 = new CallbackFlowBuilder$collectTo$1(this, cVar);
        }
        Object obj = callbackFlowBuilder$collectTo$1.result;
        Object objF = nh.a.f();
        int i2 = callbackFlowBuilder$collectTo$1.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            callbackFlowBuilder$collectTo$1.L$0 = jVar;
            callbackFlowBuilder$collectTo$1.label = 1;
            if (super.h(jVar, callbackFlowBuilder$collectTo$1) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = (j) callbackFlowBuilder$collectTo$1.L$0;
            kotlin.c.b(obj);
        }
        if (jVar.A()) {
            return s.a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    public ChannelFlow<T> i(d dVar, int i, BufferOverflow bufferOverflow) {
        return new CallbackFlowBuilder(this.e, dVar, i, bufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CallbackFlowBuilder(p<? super j<? super T>, ? super c<? super s>, ? extends Object> pVar, d dVar, int i, BufferOverflow bufferOverflow) {
        super(pVar, dVar, i, bufferOverflow);
        this.e = pVar;
    }
}
