package ki;

import hi.m1;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i<T> implements l<T>, b, li.i<T> {
    public final m1 a;
    public final /* synthetic */ l<T> b;

    @Override // ki.l
    public Object collect(c<? super T> cVar, mh.c<?> cVar2) {
        return this.b.collect(cVar, cVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(l<? extends T> lVar, m1 m1Var) {
        this.a = m1Var;
        this.b = lVar;
    }

    public b<T> d(kotlin.coroutines.d dVar, int i, BufferOverflow bufferOverflow) {
        return m.e(this, dVar, i, bufferOverflow);
    }
}
