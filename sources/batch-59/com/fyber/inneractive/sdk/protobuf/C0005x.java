package com.fyber.inneractive.sdk.protobuf;

import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.protobuf.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0005x implements T0 {
    public final AbstractC0004w a;
    public int b;
    public int c;
    public int d = 0;

    public static void c(int i) throws o0 {
        if ((i & 3) != 0) {
            throw new o0("Failed to parse the message.");
        }
    }

    public final Object a(Class cls, H h) throws n0 {
        b(3);
        return c(Q0.c.a(cls), h);
    }

    public final void b(int i) throws n0 {
        if ((this.b & 7) == i) {
            return;
        }
        int i2 = o0.a;
        throw new n0();
    }

    public final int d() throws n0 {
        b(0);
        return this.a.k();
    }

    public final int e() {
        return this.b;
    }

    public final long f() throws n0 {
        b(0);
        return this.a.v();
    }

    public final long g() throws n0 {
        b(1);
        return this.a.i();
    }

    public final double h() throws n0 {
        b(1);
        return this.a.f();
    }

    public final boolean i() {
        int i;
        if (this.a.c() || (i = this.b) == this.c) {
            return false;
        }
        return this.a.e(i);
    }

    public final int j() throws n0 {
        b(0);
        return this.a.p();
    }

    public final float k() throws n0 {
        b(5);
        return this.a.j();
    }

    public final long l() throws n0 {
        b(0);
        return this.a.q();
    }

    public final int m() throws n0 {
        b(5);
        return this.a.n();
    }

    public final String n() throws n0 {
        b(2);
        return this.a.r();
    }

    public final long o() throws n0 {
        b(0);
        return this.a.l();
    }

    public final String p() throws n0 {
        b(2);
        return this.a.s();
    }

    public final int q() throws n0 {
        b(5);
        return this.a.h();
    }

    public final boolean r() throws n0 {
        b(0);
        return this.a.d();
    }

    public final long t() throws n0 {
        b(1);
        return this.a.o();
    }

    public final void e(List list) throws o0 {
        int iT;
        int iT2;
        if (!(list instanceof b0)) {
            int i = this.b & 7;
            if (i == 2) {
                int iU = this.a.u();
                c(iU);
                int iB = this.a.b() + iU;
                do {
                    list.add(Integer.valueOf(this.a.h()));
                } while (this.a.b() < iB);
                return;
            }
            if (i != 5) {
                int i2 = o0.a;
                throw new n0();
            }
            do {
                list.add(Integer.valueOf(this.a.h()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        b0 b0Var = (b0) list;
        int i3 = this.b & 7;
        if (i3 == 2) {
            int iU2 = this.a.u();
            c(iU2);
            int iB2 = this.a.b() + iU2;
            do {
                b0Var.c(this.a.h());
            } while (this.a.b() < iB2);
            return;
        }
        if (i3 != 5) {
            int i4 = o0.a;
            throw new n0();
        }
        do {
            b0Var.c(this.a.h());
            if (this.a.c()) {
                return;
            } else {
                iT2 = this.a.t();
            }
        } while (iT2 == this.b);
        this.d = iT2;
    }

    public final int s() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.t();
        }
        int i2 = this.b;
        if (i2 == 0 || i2 == this.c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    public C0005x(AbstractC0004w abstractC0004w) {
        Charset charset = m0.a;
        if (abstractC0004w != null) {
            this.a = abstractC0004w;
            abstractC0004w.d = this;
            return;
        }
        throw new NullPointerException("input");
    }

    public static void d(int i) throws o0 {
        if ((i & 7) != 0) {
            throw new o0("Failed to parse the message.");
        }
    }

    public final Object c(U0 u0, H h) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            Object objA = u0.a();
            u0.a(objA, this, h);
            u0.c(objA);
            if (this.b == this.c) {
                this.c = i;
                return objA;
            }
            throw new o0("Failed to parse the message.");
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public final void f(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof b0) {
            b0 b0Var = (b0) list;
            int i = this.b & 7;
            if (i == 2) {
                int iU = this.a.u();
                c(iU);
                int iB = this.a.b() + iU;
                do {
                    b0Var.c(this.a.n());
                } while (this.a.b() < iB);
                return;
            }
            if (i == 5) {
                do {
                    b0Var.c(this.a.n());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 2) {
            int iU2 = this.a.u();
            c(iU2);
            int iB2 = this.a.b() + iU2;
            do {
                list.add(Integer.valueOf(this.a.n()));
            } while (this.a.b() < iB2);
            return;
        }
        if (i3 == 5) {
            do {
                list.add(Integer.valueOf(this.a.n()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void g(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof v0) {
            v0 v0Var = (v0) list;
            int i = this.b & 7;
            if (i == 0) {
                do {
                    v0Var.a(this.a.q());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            if (i == 2) {
                int iB = this.a.b() + this.a.u();
                do {
                    v0Var.a(this.a.q());
                } while (this.a.b() < iB);
                a(iB);
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                list.add(Long.valueOf(this.a.q()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        if (i3 == 2) {
            int iB2 = this.a.b() + this.a.u();
            do {
                list.add(Long.valueOf(this.a.q()));
            } while (this.a.b() < iB2);
            a(iB2);
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void h(List list) throws n0 {
        int iT;
        if ((this.b & 7) == 2) {
            do {
                b(2);
                list.add(this.a.e());
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        int i = o0.a;
        throw new n0();
    }

    public final void i(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof b0) {
            b0 b0Var = (b0) list;
            int i = this.b & 7;
            if (i == 0) {
                do {
                    b0Var.c(this.a.u());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            if (i == 2) {
                int iB = this.a.b() + this.a.u();
                do {
                    b0Var.c(this.a.u());
                } while (this.a.b() < iB);
                a(iB);
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                list.add(Integer.valueOf(this.a.u()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        if (i3 == 2) {
            int iB2 = this.a.b() + this.a.u();
            do {
                list.add(Integer.valueOf(this.a.u()));
            } while (this.a.b() < iB2);
            a(iB2);
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void j(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof D) {
            D d = (D) list;
            int i = this.b & 7;
            if (i == 1) {
                do {
                    d.a(this.a.f());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            if (i == 2) {
                int iU = this.a.u();
                d(iU);
                int iB = this.a.b() + iU;
                do {
                    d.a(this.a.f());
                } while (this.a.b() < iB);
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 1) {
            do {
                list.add(Double.valueOf(this.a.f()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        if (i3 == 2) {
            int iU2 = this.a.u();
            d(iU2);
            int iB2 = this.a.b() + iU2;
            do {
                list.add(Double.valueOf(this.a.f()));
            } while (this.a.b() < iB2);
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void k(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof v0) {
            v0 v0Var = (v0) list;
            int i = this.b & 7;
            if (i == 0) {
                do {
                    v0Var.a(this.a.l());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            if (i == 2) {
                int iB = this.a.b() + this.a.u();
                do {
                    v0Var.a(this.a.l());
                } while (this.a.b() < iB);
                a(iB);
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                list.add(Long.valueOf(this.a.l()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        if (i3 == 2) {
            int iB2 = this.a.b() + this.a.u();
            do {
                list.add(Long.valueOf(this.a.l()));
            } while (this.a.b() < iB2);
            a(iB2);
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void l(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof j) {
            j jVar = (j) list;
            int i = this.b & 7;
            if (i == 0) {
                do {
                    jVar.a(this.a.d());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            if (i == 2) {
                int iB = this.a.b() + this.a.u();
                do {
                    jVar.a(this.a.d());
                } while (this.a.b() < iB);
                a(iB);
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                list.add(Boolean.valueOf(this.a.d()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        if (i3 == 2) {
            int iB2 = this.a.b() + this.a.u();
            do {
                list.add(Boolean.valueOf(this.a.d()));
            } while (this.a.b() < iB2);
            a(iB2);
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void m(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof v0) {
            v0 v0Var = (v0) list;
            int i = this.b & 7;
            if (i == 1) {
                do {
                    v0Var.a(this.a.o());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            if (i == 2) {
                int iU = this.a.u();
                d(iU);
                int iB = this.a.b() + iU;
                do {
                    v0Var.a(this.a.o());
                } while (this.a.b() < iB);
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 1) {
            do {
                list.add(Long.valueOf(this.a.o()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        if (i3 == 2) {
            int iU2 = this.a.u();
            d(iU2);
            int iB2 = this.a.b() + iU2;
            do {
                list.add(Long.valueOf(this.a.o()));
            } while (this.a.b() < iB2);
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void n(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof v0) {
            v0 v0Var = (v0) list;
            int i = this.b & 7;
            if (i == 1) {
                do {
                    v0Var.a(this.a.i());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            if (i == 2) {
                int iU = this.a.u();
                d(iU);
                int iB = this.a.b() + iU;
                do {
                    v0Var.a(this.a.i());
                } while (this.a.b() < iB);
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 1) {
            do {
                list.add(Long.valueOf(this.a.i()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        if (i3 == 2) {
            int iU2 = this.a.u();
            d(iU2);
            int iB2 = this.a.b() + iU2;
            do {
                list.add(Long.valueOf(this.a.i()));
            } while (this.a.b() < iB2);
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void o(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof b0) {
            b0 b0Var = (b0) list;
            int i = this.b & 7;
            if (i == 0) {
                do {
                    b0Var.c(this.a.k());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            if (i == 2) {
                int iB = this.a.b() + this.a.u();
                do {
                    b0Var.c(this.a.k());
                } while (this.a.b() < iB);
                a(iB);
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                list.add(Integer.valueOf(this.a.k()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        if (i3 == 2) {
            int iB2 = this.a.b() + this.a.u();
            do {
                list.add(Integer.valueOf(this.a.k()));
            } while (this.a.b() < iB2);
            a(iB2);
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void p(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof b0) {
            b0 b0Var = (b0) list;
            int i = this.b & 7;
            if (i == 0) {
                do {
                    b0Var.c(this.a.g());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            if (i == 2) {
                int iB = this.a.b() + this.a.u();
                do {
                    b0Var.c(this.a.g());
                } while (this.a.b() < iB);
                a(iB);
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                list.add(Integer.valueOf(this.a.g()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        if (i3 == 2) {
            int iB2 = this.a.b() + this.a.u();
            do {
                list.add(Integer.valueOf(this.a.g()));
            } while (this.a.b() < iB2);
            a(iB2);
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void q(List list) throws n0 {
        a(list, false);
    }

    public final Object a(U0 u0, H h) throws n0 {
        b(3);
        return c(u0, h);
    }

    public final Object b(Class cls, H h) throws n0 {
        b(2);
        return d(Q0.c.a(cls), h);
    }

    public final Object d(U0 u0, H h) throws o0 {
        int iU = this.a.u();
        AbstractC0004w abstractC0004w = this.a;
        if (abstractC0004w.a < abstractC0004w.b) {
            int iD = abstractC0004w.d(iU);
            Object objA = u0.a();
            this.a.a++;
            u0.a(objA, this, h);
            u0.c(objA);
            this.a.a(0);
            AbstractC0004w abstractC0004w2 = this.a;
            abstractC0004w2.a--;
            abstractC0004w2.c(iD);
            return objA;
        }
        throw new o0("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public final AbstractC0001s a() throws n0 {
        b(2);
        return this.a.e();
    }

    public final void a(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof v0) {
            v0 v0Var = (v0) list;
            int i = this.b & 7;
            if (i == 0) {
                do {
                    v0Var.a(this.a.v());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            if (i == 2) {
                int iB = this.a.b() + this.a.u();
                do {
                    v0Var.a(this.a.v());
                } while (this.a.b() < iB);
                a(iB);
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                list.add(Long.valueOf(this.a.v()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        if (i3 == 2) {
            int iB2 = this.a.b() + this.a.u();
            do {
                list.add(Long.valueOf(this.a.v()));
            } while (this.a.b() < iB2);
            a(iB2);
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final Object b(U0 u0, H h) throws n0 {
        b(2);
        return d(u0, h);
    }

    public final int b() throws n0 {
        b(0);
        return this.a.g();
    }

    public final void b(List list) throws n0 {
        a(list, true);
    }

    public final void b(List list, U0 u0, H h) throws n0 {
        int iT;
        int i = this.b;
        if ((i & 7) == 2) {
            do {
                list.add(d(u0, h));
                if (this.a.c() || this.d != 0) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == i);
            this.d = iT;
            return;
        }
        int i2 = o0.a;
        throw new n0();
    }

    public final int c() throws n0 {
        b(0);
        return this.a.u();
    }

    public final void c(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof b0) {
            b0 b0Var = (b0) list;
            int i = this.b & 7;
            if (i == 0) {
                do {
                    b0Var.c(this.a.p());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            if (i == 2) {
                int iB = this.a.b() + this.a.u();
                do {
                    b0Var.c(this.a.p());
                } while (this.a.b() < iB);
                a(iB);
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                list.add(Integer.valueOf(this.a.p()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        if (i3 == 2) {
            int iB2 = this.a.b() + this.a.u();
            do {
                list.add(Integer.valueOf(this.a.p()));
            } while (this.a.b() < iB2);
            a(iB2);
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void d(List list) throws o0 {
        int iT;
        int iT2;
        if (list instanceof Q) {
            Q q = (Q) list;
            int i = this.b & 7;
            if (i == 2) {
                int iU = this.a.u();
                c(iU);
                int iB = this.a.b() + iU;
                do {
                    q.a(this.a.j());
                } while (this.a.b() < iB);
                return;
            }
            if (i == 5) {
                do {
                    q.a(this.a.j());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            int i2 = o0.a;
            throw new n0();
        }
        int i3 = this.b & 7;
        if (i3 == 2) {
            int iU2 = this.a.u();
            c(iU2);
            int iB2 = this.a.b() + iU2;
            do {
                list.add(Float.valueOf(this.a.j()));
            } while (this.a.b() < iB2);
            return;
        }
        if (i3 == 5) {
            do {
                list.add(Float.valueOf(this.a.j()));
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        int i4 = o0.a;
        throw new n0();
    }

    public final void a(List list, boolean z) throws n0 {
        String strR;
        int iT;
        int iT2;
        if ((this.b & 7) == 2) {
            if ((list instanceof r0) && !z) {
                r0 r0Var = (r0) list;
                do {
                    b(2);
                    r0Var.a(this.a.e());
                    if (this.a.c()) {
                        return;
                    } else {
                        iT2 = this.a.t();
                    }
                } while (iT2 == this.b);
                this.d = iT2;
                return;
            }
            do {
                if (z) {
                    b(2);
                    strR = this.a.s();
                } else {
                    b(2);
                    strR = this.a.r();
                }
                list.add(strR);
                if (this.a.c()) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == this.b);
            this.d = iT;
            return;
        }
        int i = o0.a;
        throw new n0();
    }

    public final void a(List list, U0 u0, H h) throws n0 {
        int iT;
        int i = this.b;
        if ((i & 7) == 3) {
            do {
                list.add(c(u0, h));
                if (this.a.c() || this.d != 0) {
                    return;
                } else {
                    iT = this.a.t();
                }
            } while (iT == i);
            this.d = iT;
            return;
        }
        int i2 = o0.a;
        throw new n0();
    }

    public final void a(int i) throws o0 {
        if (this.a.b() != i) {
            throw new o0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
