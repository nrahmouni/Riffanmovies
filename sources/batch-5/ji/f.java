package ji;

import hi.o2;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannelKt;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import mi.a0;
import wh.p;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f<E> extends a0<f<E>> {
    public final BufferedChannel<E> e;
    public final AtomicReferenceArray f;

    public final void s(int i) {
        z(i, null);
    }

    public final void A(int i, Object obj) {
        this.f.set((i * 2) + 1, obj);
    }

    public int n() {
        return BufferedChannelKt.b;
    }

    public void o(int i, Throwable th, kotlin.coroutines.d dVar) {
        vh.l lVar;
        vh.l lVar2;
        int i2 = BufferedChannelKt.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        E eV = v(i);
        while (true) {
            Object objW = w(i);
            if ((objW instanceof o2) || (objW instanceof n)) {
                if (r(i, objW, z ? BufferedChannelKt.j() : BufferedChannelKt.i())) {
                    s(i);
                    x(i, !z);
                    if (!z || (lVar = u().b) == null) {
                        return;
                    }
                    OnUndeliveredElementKt.b(lVar, eV, dVar);
                    return;
                }
            } else {
                if (objW == BufferedChannelKt.j() || objW == BufferedChannelKt.i()) {
                    break;
                }
                if (objW != BufferedChannelKt.p() && objW != BufferedChannelKt.q()) {
                    if (objW == BufferedChannelKt.f() || objW == BufferedChannelKt.d || objW == BufferedChannelKt.z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objW).toString());
                }
            }
        }
        s(i);
        if (!z || (lVar2 = u().b) == null) {
            return;
        }
        OnUndeliveredElementKt.b(lVar2, eV, dVar);
    }

    public final boolean r(int i, Object obj, Object obj2) {
        return e.a(this.f, (i * 2) + 1, obj, obj2);
    }

    public final Object t(int i, Object obj) {
        return this.f.getAndSet((i * 2) + 1, obj);
    }

    public final BufferedChannel<E> u() {
        BufferedChannel<E> bufferedChannel = this.e;
        p.d(bufferedChannel);
        return bufferedChannel;
    }

    public final E v(int i) {
        return (E) this.f.get(i * 2);
    }

    public final Object w(int i) {
        return this.f.get((i * 2) + 1);
    }

    public final void x(int i, boolean z) {
        if (z) {
            u().S0((((a0) this).c * ((long) BufferedChannelKt.b)) + ((long) i));
        }
        p();
    }

    public final void z(int i, Object obj) {
        this.f.lazySet(i * 2, obj);
    }

    public f(long j, f<E> fVar, BufferedChannel<E> bufferedChannel, int i) {
        super(j, fVar, i);
        this.e = bufferedChannel;
        this.f = new AtomicReferenceArray(BufferedChannelKt.b * 2);
    }

    public final void B(int i, E e) {
        z(i, e);
    }

    public final E y(int i) {
        E eV = v(i);
        s(i);
        return eV;
    }
}
