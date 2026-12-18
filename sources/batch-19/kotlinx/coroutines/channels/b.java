package kotlinx.coroutines.channels;

import hi.o2;
import ih.d;
import ih.s;
import ji.f;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import mh.c;
import vh.l;

/* JADX INFO: compiled from: ConflatedBufferedChannel.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b<E> extends BufferedChannel<E> {
    public final int m;
    public final BufferOverflow n;

    public static /* synthetic */ <E> Object T0(b<E> bVar, E e, c<? super s> cVar) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionD;
        Object objW0 = bVar.W0(e, true);
        if (!(objW0 instanceof a.a)) {
            return s.a;
        }
        a.e(objW0);
        l lVar = ((BufferedChannel) bVar).b;
        if (lVar == null || (undeliveredElementExceptionD = OnUndeliveredElementKt.d(lVar, e, null, 2, null)) == null) {
            throw bVar.T();
        }
        d.a(undeliveredElementExceptionD, bVar.T());
        throw undeliveredElementExceptionD;
    }

    public Object o(E e) {
        return W0(e, false);
    }

    public Object w(E e, c<? super s> cVar) {
        return T0(this, e, cVar);
    }

    public final Object V0(E e) {
        f fVar;
        Object obj = BufferedChannelKt.d;
        f fVar2 = (f) BufferedChannel.g().get(this);
        while (true) {
            long andIncrement = BufferedChannel.h().getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zI = BufferedChannel.i(this, andIncrement);
            int i = BufferedChannelKt.b;
            long j4 = j2 / ((long) i);
            int i2 = (int) (j2 % ((long) i));
            if (fVar2.c != j4) {
                f fVarC = BufferedChannel.c(this, j4, fVar2);
                if (fVarC != null) {
                    fVar = fVarC;
                } else if (zI) {
                    return a.b.a(T());
                }
            } else {
                fVar = fVar2;
            }
            int iU = BufferedChannel.u(this, fVar, i2, e, j2, obj, zI);
            if (iU == 0) {
                fVar.b();
                return a.b.c(s.a);
            }
            if (iU == 1) {
                return a.b.c(s.a);
            }
            if (iU == 2) {
                if (zI) {
                    fVar.p();
                    return a.b.a(T());
                }
                o2 o2Var = obj instanceof o2 ? (o2) obj : null;
                if (o2Var != null) {
                    BufferedChannel.n(this, o2Var, fVar, i2);
                }
                K((fVar.c * ((long) i)) + ((long) i2));
                return a.b.c(s.a);
            }
            if (iU == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (iU == 4) {
                if (j2 < S()) {
                    fVar.b();
                }
                return a.b.a(T());
            }
            if (iU == 5) {
                fVar.b();
            }
            fVar2 = fVar;
        }
    }

    public final Object W0(E e, boolean z) {
        return this.n == BufferOverflow.DROP_LATEST ? U0(e, z) : V0(e);
    }

    public boolean e0() {
        return this.n == BufferOverflow.DROP_OLDEST;
    }

    public b(int i, BufferOverflow bufferOverflow, l<? super E, s> lVar) {
        boolean z;
        super(i, lVar);
        this.m = i;
        this.n = bufferOverflow;
        if (bufferOverflow != BufferOverflow.SUSPEND) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i >= 1) {
                return;
            }
            throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i + " was specified").toString());
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + wh.s.b(BufferedChannel.class).f() + " instead").toString());
    }

    public final Object U0(E e, boolean z) {
        l lVar;
        UndeliveredElementException undeliveredElementExceptionD;
        Object objO = super.o(e);
        if (!a.i(objO) && !a.h(objO)) {
            if (z && (lVar = ((BufferedChannel) this).b) != null && (undeliveredElementExceptionD = OnUndeliveredElementKt.d(lVar, e, null, 2, null)) != null) {
                throw undeliveredElementExceptionD;
            }
            return a.b.c(s.a);
        }
        return objO;
    }
}
