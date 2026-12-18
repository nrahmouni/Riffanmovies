package ki;

import hi.m1;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j<T> implements q<T>, b, li.i<T> {
    public final m1 a;
    public final /* synthetic */ q<T> b;

    @Override // ki.l
    public Object collect(c<? super T> cVar, mh.c<?> cVar2) {
        return this.b.collect(cVar, cVar2);
    }

    @Override // ki.q
    public T getValue() {
        return this.b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(q<? extends T> qVar, m1 m1Var) {
        this.a = m1Var;
        this.b = qVar;
    }

    public b<T> d(kotlin.coroutines.d dVar, int i, BufferOverflow bufferOverflow) {
        return r.d(this, dVar, i, bufferOverflow);
    }
}
