package j3;

import android.util.Pair;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: MediaPeriodQueue.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i0 {
    public long c;
    public int e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public g0 f93g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public g0 f94h;

    @Nullable
    public g0 i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f95j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public Object f96k;
    public long l;
    public final u0.b a = new u0.b();
    public final u0.c b = new u0.c();
    public u0 d = u0.a;

    public final boolean c(long j2, long j4) {
        return j2 == -9223372036854775807L || j2 == j4;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b */
    public g0 f(p0[] p0VarArr, a5.d dVar, c5.b bVar, i4.r rVar, h0 h0Var, a5.e eVar) {
        long jL;
        g0 g0Var = this.i;
        if (g0Var != null) {
            jL = (g0Var.l() + this.i.f.e) - h0Var.b;
        } else if (h0Var.a.b()) {
            jL = h0Var.c;
            if (jL == -9223372036854775807L) {
                jL = 0;
            }
        } else {
            jL = 0;
        }
        g0 g0Var2 = new g0(p0VarArr, jL, dVar, bVar, rVar, h0Var, eVar);
        g0 g0Var3 = this.i;
        if (g0Var3 != null) {
            g0Var3.w(g0Var2);
        } else {
            this.f93g = g0Var2;
            this.f94h = g0Var2;
        }
        this.f96k = null;
        this.i = g0Var2;
        this.f95j++;
        return g0Var2;
    }

    public final h0 l(Object obj, long j2, long j4) {
        int iD = this.a.d(j2);
        i4.r.a aVar = new i4.r.a(obj, j4, iD);
        boolean zQ = q(aVar);
        boolean zR = r(aVar, zQ);
        long jF = iD != -1 ? this.a.f(iD) : -9223372036854775807L;
        return new h0(aVar, j2, -9223372036854775807L, jF, (jF == -9223372036854775807L || jF == Long.MIN_VALUE) ? this.a.d : jF, zQ, zR);
    }

    public boolean u(g0 g0Var) {
        boolean z = false;
        e5.a.f(g0Var != null);
        this.i = g0Var;
        while (g0Var.j() != null) {
            g0Var = g0Var.j();
            if (g0Var == this.f94h) {
                this.f94h = this.f93g;
                z = true;
            }
            g0Var.t();
            this.f95j--;
        }
        this.i.w(null);
        return z;
    }

    public final boolean A() {
        g0 g0VarJ = this.f93g;
        if (g0VarJ == null) {
            return true;
        }
        int iB = this.d.b(g0VarJ.b);
        while (true) {
            iB = this.d.d(iB, this.a, this.b, this.e, this.f);
            while (g0VarJ.j() != null && !g0VarJ.f.f) {
                g0VarJ = g0VarJ.j();
            }
            g0 g0VarJ2 = g0VarJ.j();
            if (iB == -1 || g0VarJ2 == null || this.d.b(g0VarJ2.b) != iB) {
                break;
            }
            g0VarJ = g0VarJ2;
        }
        boolean zU = u(g0VarJ);
        g0VarJ.f = p(g0VarJ.f);
        return !zU;
    }

    public boolean B(long j2, long j4) {
        h0 h0VarP;
        g0 g0VarJ = this.f93g;
        g0 g0Var = null;
        while (g0VarJ != null) {
            h0 h0Var = g0VarJ.f;
            if (g0Var == null) {
                h0VarP = p(h0Var);
            } else {
                h0 h0VarH = h(g0Var, j2);
                if (h0VarH == null) {
                    return !u(g0Var);
                }
                if (!d(h0Var, h0VarH)) {
                    return !u(g0Var);
                }
                h0VarP = h0VarH;
            }
            g0VarJ.f = h0VarP.a(h0Var.c);
            if (!c(h0Var.e, h0VarP.e)) {
                long j5 = h0VarP.e;
                return (u(g0VarJ) || (g0VarJ == this.f94h && ((j4 > Long.MIN_VALUE ? 1 : (j4 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j4 > ((j5 > (-9223372036854775807L) ? 1 : (j5 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : g0VarJ.z(j5)) ? 1 : (j4 == ((j5 > (-9223372036854775807L) ? 1 : (j5 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : g0VarJ.z(j5)) ? 0 : -1)) >= 0))) ? false : true;
            }
            g0Var = g0VarJ;
            g0VarJ = g0VarJ.j();
        }
        return true;
    }

    public boolean C(int i) {
        this.e = i;
        return A();
    }

    public boolean D(boolean z) {
        this.f = z;
        return A();
    }

    @Nullable
    public g0 a() {
        g0 g0Var = this.f93g;
        if (g0Var == null) {
            return null;
        }
        if (g0Var == this.f94h) {
            this.f94h = g0Var.j();
        }
        this.f93g.t();
        int i = this.f95j - 1;
        this.f95j = i;
        if (i == 0) {
            this.i = null;
            g0 g0Var2 = this.f93g;
            this.f96k = g0Var2.b;
            this.l = g0Var2.f.a.d;
        }
        g0 g0VarJ = this.f93g.j();
        this.f93g = g0VarJ;
        return g0VarJ;
    }

    public g0 b() {
        g0 g0Var = this.f94h;
        e5.a.f((g0Var == null || g0Var.j() == null) ? false : true);
        g0 g0VarJ = this.f94h.j();
        this.f94h = g0VarJ;
        return g0VarJ;
    }

    public final boolean d(h0 h0Var, h0 h0Var2) {
        return h0Var.b == h0Var2.b && h0Var.a.equals(h0Var2.a);
    }

    public void e(boolean z) {
        g0 g0Var = this.f93g;
        if (g0Var != null) {
            this.f96k = z ? g0Var.b : null;
            this.l = g0Var.f.a.d;
            u(g0Var);
            g0Var.t();
        } else if (!z) {
            this.f96k = null;
        }
        this.f93g = null;
        this.i = null;
        this.f94h = null;
        this.f95j = 0;
    }

    public final h0 g(j0 j0Var) {
        return j(j0Var.b, j0Var.d, j0Var.c);
    }

    @Nullable
    public final h0 h(g0 g0Var, long j2) {
        long jLongValue;
        Object obj;
        long j4;
        long j5;
        long j6;
        h0 h0Var = g0Var.f;
        long jL = (g0Var.l() + h0Var.e) - j2;
        long j9 = 0;
        if (h0Var.f) {
            int iD = this.d.d(this.d.b(h0Var.a.a), this.a, this.b, this.e, this.f);
            if (iD == -1) {
                return null;
            }
            int i = this.d.g(iD, this.a, true).c;
            Object obj2 = this.a.b;
            long j10 = h0Var.a.d;
            if (this.d.n(i, this.b).i == iD) {
                Pair pairK = this.d.k(this.b, this.a, i, -9223372036854775807L, Math.max(0L, jL));
                if (pairK == null) {
                    return null;
                }
                Object obj3 = pairK.first;
                long jLongValue2 = ((Long) pairK.second).longValue();
                g0 g0VarJ = g0Var.j();
                if (g0VarJ == null || !g0VarJ.b.equals(obj3)) {
                    j6 = this.c;
                    this.c = 1 + j6;
                } else {
                    j6 = g0VarJ.f.a.d;
                }
                j5 = jLongValue2;
                j9 = -9223372036854775807L;
                j4 = j6;
                obj = obj3;
            } else {
                obj = obj2;
                j4 = j10;
                j5 = 0;
            }
            return j(w(obj, j5, j4), j9, j5);
        }
        i4.r.a aVar = h0Var.a;
        this.d.h(aVar.a, this.a);
        if (!aVar.b()) {
            int iE = this.a.e(h0Var.d);
            if (iE == -1) {
                return l(aVar.a, h0Var.e, aVar.d);
            }
            int i2 = this.a.i(iE);
            if (this.a.n(iE, i2)) {
                return k(aVar.a, iE, i2, h0Var.e, aVar.d);
            }
            return null;
        }
        int i3 = aVar.b;
        int iA = this.a.a(i3);
        if (iA == -1) {
            return null;
        }
        int iJ = this.a.j(i3, aVar.c);
        if (iJ < iA) {
            if (this.a.n(i3, iJ)) {
                return k(aVar.a, i3, iJ, h0Var.c, aVar.d);
            }
            return null;
        }
        long j11 = h0Var.c;
        if (j11 == -9223372036854775807L) {
            u0 u0Var = this.d;
            u0.c cVar = this.b;
            u0.b bVar = this.a;
            Pair pairK2 = u0Var.k(cVar, bVar, bVar.c, -9223372036854775807L, Math.max(0L, jL));
            if (pairK2 == null) {
                return null;
            }
            jLongValue = ((Long) pairK2.second).longValue();
        } else {
            jLongValue = j11;
        }
        return l(aVar.a, jLongValue, aVar.d);
    }

    @Nullable
    public g0 i() {
        return this.i;
    }

    public final h0 j(i4.r.a aVar, long j2, long j4) {
        this.d.h(aVar.a, this.a);
        if (!aVar.b()) {
            return l(aVar.a, j4, aVar.d);
        }
        if (this.a.n(aVar.b, aVar.c)) {
            return k(aVar.a, aVar.b, aVar.c, j2, aVar.d);
        }
        return null;
    }

    public final h0 k(Object obj, int i, int i2, long j2, long j4) {
        i4.r.a aVar = new i4.r.a(obj, i, i2, j4);
        return new h0(aVar, i2 == this.a.i(i) ? this.a.g() : 0L, j2, -9223372036854775807L, this.d.h(aVar.a, this.a).b(aVar.b, aVar.c), false, false);
    }

    @Nullable
    public h0 m(long j2, j0 j0Var) {
        g0 g0Var = this.i;
        return g0Var == null ? g(j0Var) : h(g0Var, j2);
    }

    @Nullable
    public g0 n() {
        return this.f93g;
    }

    @Nullable
    public g0 o() {
        return this.f94h;
    }

    public h0 p(h0 h0Var) {
        long jH;
        i4.r.a aVar = h0Var.a;
        boolean zQ = q(aVar);
        boolean zR = r(aVar, zQ);
        this.d.h(h0Var.a.a, this.a);
        if (aVar.b()) {
            jH = this.a.b(aVar.b, aVar.c);
        } else {
            jH = h0Var.d;
            if (jH == -9223372036854775807L || jH == Long.MIN_VALUE) {
                jH = this.a.h();
            }
        }
        return new h0(aVar, h0Var.b, h0Var.c, h0Var.d, jH, zQ, zR);
    }

    public final boolean r(i4.r.a aVar, boolean z) {
        int iB = this.d.b(aVar.a);
        return !this.d.n(this.d.f(iB, this.a).c, this.b).g && this.d.r(iB, this.a, this.b, this.e, this.f) && z;
    }

    public boolean s(i4.q qVar) {
        g0 g0Var = this.i;
        return g0Var != null && g0Var.a == qVar;
    }

    public void t(long j2) {
        g0 g0Var = this.i;
        if (g0Var != null) {
            g0Var.s(j2);
        }
    }

    public final i4.r.a w(Object obj, long j2, long j4) {
        this.d.h(obj, this.a);
        int iE = this.a.e(j2);
        return iE == -1 ? new i4.r.a(obj, j4, this.a.d(j2)) : new i4.r.a(obj, iE, this.a.i(iE), j4);
    }

    public final long x(Object obj) {
        int iB;
        int i = this.d.h(obj, this.a).c;
        Object obj2 = this.f96k;
        if (obj2 != null && (iB = this.d.b(obj2)) != -1 && this.d.f(iB, this.a).c == i) {
            return this.l;
        }
        for (g0 g0VarJ = this.f93g; g0VarJ != null; g0VarJ = g0VarJ.j()) {
            if (g0VarJ.b.equals(obj)) {
                return g0VarJ.f.a.d;
            }
        }
        for (g0 g0VarJ2 = this.f93g; g0VarJ2 != null; g0VarJ2 = g0VarJ2.j()) {
            int iB2 = this.d.b(g0VarJ2.b);
            if (iB2 != -1 && this.d.f(iB2, this.a).c == i) {
                return g0VarJ2.f.a.d;
            }
        }
        long j2 = this.c;
        this.c = 1 + j2;
        if (this.f93g == null) {
            this.f96k = obj;
            this.l = j2;
        }
        return j2;
    }

    public void y(u0 u0Var) {
        this.d = u0Var;
    }

    public boolean z() {
        g0 g0Var = this.i;
        return g0Var == null || (!g0Var.f.f92g && g0Var.q() && this.i.f.e != -9223372036854775807L && this.f95j < 100);
    }

    public final boolean q(i4.r.a aVar) {
        if (!aVar.b() && aVar.e == -1) {
            return true;
        }
        return false;
    }

    public i4.r.a v(Object obj, long j2) {
        return w(obj, j2, x(obj));
    }
}
