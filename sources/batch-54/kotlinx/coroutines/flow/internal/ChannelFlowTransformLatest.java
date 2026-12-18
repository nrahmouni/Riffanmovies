package kotlinx.coroutines.flow.internal;

import hi.j0;
import ih.s;
import ki.b;
import ki.c;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlinx.coroutines.channels.BufferOverflow;
import nh.a;
import vh.q;
import wh.i;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ChannelFlowTransformLatest<T, R> extends ChannelFlowOperator<T, R> {
    public final q<c<? super R>, T, mh.c<? super s>, Object> e;

    public /* synthetic */ ChannelFlowTransformLatest(q qVar, b bVar, d dVar, int i, BufferOverflow bufferOverflow, int i2, i iVar) {
        this(qVar, bVar, (i2 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : dVar, (i2 & 8) != 0 ? -2 : i, (i2 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    public ChannelFlow<R> i(d dVar, int i, BufferOverflow bufferOverflow) {
        return new ChannelFlowTransformLatest(this.e, ((ChannelFlowOperator) this).d, dVar, i, bufferOverflow);
    }

    public Object q(c<? super R> cVar, mh.c<? super s> cVar2) {
        Object objE = j0.e(new ChannelFlowTransformLatest$flowCollect$3(this, cVar, null), cVar2);
        return objE == a.f() ? objE : s.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowTransformLatest(q<? super c<? super R>, ? super T, ? super mh.c<? super s>, ? extends Object> qVar, b<? extends T> bVar, d dVar, int i, BufferOverflow bufferOverflow) {
        super(bVar, dVar, i, bufferOverflow);
        this.e = qVar;
    }
}
