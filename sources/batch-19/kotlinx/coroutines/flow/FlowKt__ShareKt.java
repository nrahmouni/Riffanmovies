package kotlinx.coroutines.flow;

import hi.i0;
import hi.m1;
import ih.s;
import ki.b;
import ki.c;
import ki.g;
import ki.h;
import ki.i;
import ki.j;
import ki.l;
import ki.m;
import ki.o;
import ki.q;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import wh.p;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class FlowKt__ShareKt {
    public static final <T> l<T> a(g<T> gVar) {
        return new i(gVar, null);
    }

    public static final <T> q<T> b(h<T> hVar) {
        return new j(hVar, null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034 */
    public static final <T> o<T> c(b<? extends T> bVar, int i) {
        ChannelFlow channelFlow;
        b bVarJ;
        int iB = ci.i.b(i, ji.a.Y7.a()) - i;
        if (!(bVar instanceof ChannelFlow) || (bVarJ = (channelFlow = (ChannelFlow) bVar).j()) == null) {
            return new o<>(bVar, iB, BufferOverflow.SUSPEND, EmptyCoroutineContext.INSTANCE);
        }
        int i2 = channelFlow.b;
        if (i2 != -3 && i2 != -2 && i2 != 0) {
            iB = i2;
        } else if (channelFlow.c == BufferOverflow.SUSPEND) {
            if (i2 == 0) {
                iB = 0;
            }
        } else if (i == 0) {
            iB = 1;
        } else {
            iB = 0;
        }
        return new o<>(bVarJ, iB, channelFlow.c, channelFlow.a);
    }

    public static final <T> m1 d(i0 i0Var, d dVar, b<? extends T> bVar, g<T> gVar, a aVar, T t) {
        return hi.h.c(i0Var, dVar, p.b(aVar, a.a.a()) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new FlowKt__ShareKt$launchSharing$1(aVar, bVar, gVar, t, null));
    }

    public static final <T> l<T> e(l<? extends T> lVar, vh.p<? super c<? super T>, ? super mh.c<? super s>, ? extends Object> pVar) {
        return new SubscribedSharedFlow(lVar, pVar);
    }

    public static final <T> l<T> f(b<? extends T> bVar, i0 i0Var, a aVar, int i) {
        o oVarC = c(bVar, i);
        g gVarA = m.a(i, oVarC.b, oVarC.c);
        return new i(gVarA, d(i0Var, oVarC.d, oVarC.a, gVarA, aVar, m.a));
    }
}
