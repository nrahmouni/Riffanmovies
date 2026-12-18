package kotlinx.coroutines.flow.internal;

import ih.s;
import ji.j;
import ki.b;
import ki.c;
import kotlin.coroutines.d;
import kotlinx.coroutines.channels.BufferOverflow;
import li.m;
import nh.a;
import wh.p;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class ChannelFlowOperator<S, T> extends ChannelFlow<T> {
    public final b<S> d;

    public Object collect(c<? super T> cVar, mh.c<? super s> cVar2) {
        return n(this, cVar, cVar2);
    }

    public Object h(j<? super T> jVar, mh.c<? super s> cVar) {
        return o(this, jVar, cVar);
    }

    public abstract Object q(c<? super T> cVar, mh.c<? super s> cVar2);

    public static /* synthetic */ <S, T> Object n(ChannelFlowOperator<S, T> channelFlowOperator, c<? super T> cVar, mh.c<? super s> cVar2) {
        if (((ChannelFlow) channelFlowOperator).b == -3) {
            d context = cVar2.getContext();
            d dVarPlus = context.plus(((ChannelFlow) channelFlowOperator).a);
            if (p.b(dVarPlus, context)) {
                Object objQ = channelFlowOperator.q(cVar, cVar2);
                return objQ == a.f() ? objQ : s.a;
            }
            kotlin.coroutines.c.b bVar = kotlin.coroutines.c.Z7;
            if (p.b(dVarPlus.get(bVar), context.get(bVar))) {
                Object objP = channelFlowOperator.p(cVar, dVarPlus, cVar2);
                return objP == a.f() ? objP : s.a;
            }
        }
        Object objCollect = super.collect(cVar, cVar2);
        return objCollect == a.f() ? objCollect : s.a;
    }

    public static /* synthetic */ <S, T> Object o(ChannelFlowOperator<S, T> channelFlowOperator, j<? super T> jVar, mh.c<? super s> cVar) {
        Object objQ = channelFlowOperator.q(new m(jVar), cVar);
        return objQ == a.f() ? objQ : s.a;
    }

    public String toString() {
        return this.d + " -> " + super.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowOperator(b<? extends S> bVar, d dVar, int i, BufferOverflow bufferOverflow) {
        super(dVar, i, bufferOverflow);
        this.d = bVar;
    }

    public final Object p(c<? super T> cVar, d dVar, mh.c<? super s> cVar2) {
        Object objC = li.d.c(dVar, li.d.a(cVar, cVar2.getContext()), null, new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), cVar2, 4, null);
        if (objC == a.f()) {
            return objC;
        }
        return s.a;
    }
}
