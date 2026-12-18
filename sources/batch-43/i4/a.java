package i4;

import android.util.Pair;
import j3.u0;

/* JADX INFO: compiled from: AbstractConcatenatedTimeline.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class a extends u0 {
    public final int b;
    public final k0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f130d;

    public abstract int A(int i);

    public abstract u0 D(int i);

    public abstract int s(Object obj);

    public abstract int t(int i);

    public abstract int u(int i);

    public abstract Object x(int i);

    public abstract int z(int i);

    public static Object v(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object w(Object obj) {
        return ((Pair) obj).first;
    }

    public final int B(int i, boolean z) {
        if (z) {
            return this.c.getNextIndex(i);
        }
        if (i < this.b - 1) {
            return i + 1;
        }
        return -1;
    }

    public final int C(int i, boolean z) {
        if (z) {
            return this.c.getPreviousIndex(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    @Override // j3.u0
    public int a(boolean z) {
        if (this.b == 0) {
            return -1;
        }
        if (this.f130d) {
            z = false;
        }
        int firstIndex = z ? this.c.getFirstIndex() : 0;
        while (D(firstIndex).q()) {
            firstIndex = B(firstIndex, z);
            if (firstIndex == -1) {
                return -1;
            }
        }
        return A(firstIndex) + D(firstIndex).a(z);
    }

    @Override // j3.u0
    public final int b(Object obj) {
        int iB;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objW = w(obj);
        Object objV = v(obj);
        int iS = s(objW);
        if (iS == -1 || (iB = D(iS).b(objV)) == -1) {
            return -1;
        }
        return z(iS) + iB;
    }

    @Override // j3.u0
    public int c(boolean z) {
        int i = this.b;
        if (i == 0) {
            return -1;
        }
        if (this.f130d) {
            z = false;
        }
        int lastIndex = z ? this.c.getLastIndex() : i - 1;
        while (D(lastIndex).q()) {
            lastIndex = C(lastIndex, z);
            if (lastIndex == -1) {
                return -1;
            }
        }
        return A(lastIndex) + D(lastIndex).c(z);
    }

    @Override // j3.u0
    public int e(int i, int i2, boolean z) {
        if (this.f130d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iU = u(i);
        int iA = A(iU);
        int iE = D(iU).e(i - iA, i2 != 2 ? i2 : 0, z);
        if (iE != -1) {
            return iA + iE;
        }
        int iB = B(iU, z);
        while (iB != -1 && D(iB).q()) {
            iB = B(iB, z);
        }
        if (iB != -1) {
            return A(iB) + D(iB).a(z);
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // j3.u0
    public int l(int i, int i2, boolean z) {
        if (this.f130d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iU = u(i);
        int iA = A(iU);
        int iL = D(iU).l(i - iA, i2 != 2 ? i2 : 0, z);
        if (iL != -1) {
            return iA + iL;
        }
        int iC = C(iU, z);
        while (iC != -1 && D(iC).q()) {
            iC = C(iC, z);
        }
        if (iC != -1) {
            return A(iC) + D(iC).c(z);
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    public a(boolean z, k0 k0Var) {
        this.f130d = z;
        this.c = k0Var;
        this.b = k0Var.getLength();
    }

    public static Object y(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    @Override // j3.u0
    public final u0.b g(int i, u0.b bVar, boolean z) {
        int iT = t(i);
        int iA = A(iT);
        D(iT).g(i - z(iT), bVar, z);
        bVar.c += iA;
        if (z) {
            bVar.b = y(x(iT), e5.a.e(bVar.b));
        }
        return bVar;
    }

    @Override // j3.u0
    public final u0.b h(Object obj, u0.b bVar) {
        Object objW = w(obj);
        Object objV = v(obj);
        int iS = s(objW);
        int iA = A(iS);
        D(iS).h(objV, bVar);
        bVar.c += iA;
        bVar.b = obj;
        return bVar;
    }

    @Override // j3.u0
    public final Object m(int i) {
        int iT = t(i);
        return y(x(iT), D(iT).m(i - z(iT)));
    }

    @Override // j3.u0
    public final u0.c o(int i, u0.c cVar, long j) {
        int iU = u(i);
        int iA = A(iU);
        int iZ = z(iU);
        D(iU).o(i - iA, cVar, j);
        Object objX = x(iU);
        if (!u0.c.n.equals(cVar.a)) {
            objX = y(objX, cVar.a);
        }
        cVar.a = objX;
        cVar.i += iZ;
        cVar.j += iZ;
        return cVar;
    }
}
