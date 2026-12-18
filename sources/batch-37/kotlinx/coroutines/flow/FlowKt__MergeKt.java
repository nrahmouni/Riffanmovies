package kotlinx.coroutines.flow;

import ih.s;
import ki.b;
import ki.d;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import mh.c;
import mi.e0;
import vh.p;
import vh.q;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class FlowKt__MergeKt {
    public static final int a = e0.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    public static final <T, R> b<R> a(b<? extends T> bVar, p<? super T, ? super c<? super R>, ? extends Object> pVar) {
        return d.F(bVar, new FlowKt__MergeKt$mapLatest$1(pVar, null));
    }

    public static final <T, R> b<R> b(b<? extends T> bVar, q<? super ki.c<? super R>, ? super T, ? super c<? super s>, ? extends Object> qVar) {
        return new ChannelFlowTransformLatest(qVar, bVar, null, 0, null, 28, null);
    }
}
