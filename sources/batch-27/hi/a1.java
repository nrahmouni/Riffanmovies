package hi;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class a1 extends CoroutineDispatcher {
    public long a;
    public boolean b;
    public jh.i<r0<?>> c;

    public boolean J() {
        return false;
    }

    public void shutdown() {
    }

    public final long w(boolean z) {
        return z ? 4294967296L : 1L;
    }

    public static /* synthetic */ void A(a1 a1Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        a1Var.z(z);
    }

    public static /* synthetic */ void v(a1 a1Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        a1Var.r(z);
    }

    public final boolean B() {
        return this.a >= w(true);
    }

    public final boolean E() {
        jh.i<r0<?>> iVar = this.c;
        if (iVar != null) {
            return iVar.isEmpty();
        }
        return true;
    }

    public final boolean I() {
        r0 r0Var;
        jh.i<r0<?>> iVar = this.c;
        if (iVar == null || (r0Var = (r0) iVar.s()) == null) {
            return false;
        }
        r0Var.run();
        return true;
    }

    public final void r(boolean z) {
        long jW = this.a - w(z);
        this.a = jW;
        if (jW <= 0 && this.b) {
            shutdown();
        }
    }

    public final void x(r0<?> r0Var) {
        jh.i<r0<?>> iVar = this.c;
        if (iVar == null) {
            iVar = new jh.i<>();
            this.c = iVar;
        }
        iVar.addLast(r0Var);
    }

    public long y() {
        jh.i<r0<?>> iVar = this.c;
        return (iVar == null || iVar.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void z(boolean z) {
        this.a += w(z);
        if (z) {
            return;
        }
        this.b = true;
    }

    public long F() {
        if (!I()) {
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public final CoroutineDispatcher limitedParallelism(int i) {
        mi.o.a(i);
        return this;
    }
}
