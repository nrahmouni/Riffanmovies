package li;

import ih.s;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowOperator;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class e<T> extends ChannelFlowOperator<T, T> {
    public /* synthetic */ e(ki.b bVar, kotlin.coroutines.d dVar, int i, BufferOverflow bufferOverflow, int i2, wh.i iVar) {
        this(bVar, (i2 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : dVar, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    public ChannelFlow<T> i(kotlin.coroutines.d dVar, int i, BufferOverflow bufferOverflow) {
        return new e(((ChannelFlowOperator) this).d, dVar, i, bufferOverflow);
    }

    public ki.b<T> j() {
        return ((ChannelFlowOperator) this).d;
    }

    public Object q(ki.c<? super T> cVar, mh.c<? super s> cVar2) {
        Object objCollect = ((ChannelFlowOperator) this).d.collect(cVar, cVar2);
        return objCollect == nh.a.f() ? objCollect : s.a;
    }

    public e(ki.b<? extends T> bVar, kotlin.coroutines.d dVar, int i, BufferOverflow bufferOverflow) {
        super(bVar, dVar, i, bufferOverflow);
    }
}
