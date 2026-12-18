package ki;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlow;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a<T> extends ChannelFlow<T> {
    public final vh.p<ji.j<? super T>, mh.c<? super ih.s>, Object> d;

    public /* synthetic */ a(vh.p pVar, kotlin.coroutines.d dVar, int i, BufferOverflow bufferOverflow, int i2, wh.i iVar) {
        this(pVar, (i2 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : dVar, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public Object h(ji.j<? super T> jVar, mh.c<? super ih.s> cVar) {
        return n(this, jVar, cVar);
    }

    public static /* synthetic */ <T> Object n(a<T> aVar, ji.j<? super T> jVar, mh.c<? super ih.s> cVar) {
        Object objInvoke = aVar.d.invoke(jVar, cVar);
        return objInvoke == nh.a.f() ? objInvoke : ih.s.a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public ChannelFlow<T> i(kotlin.coroutines.d dVar, int i, BufferOverflow bufferOverflow) {
        return new a(this.d, dVar, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(vh.p<? super ji.j<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar, kotlin.coroutines.d dVar, int i, BufferOverflow bufferOverflow) {
        super(dVar, i, bufferOverflow);
        this.d = pVar;
    }
}
