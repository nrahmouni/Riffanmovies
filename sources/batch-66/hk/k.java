package hk;

import java.io.IOException;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.io.Buffers;
import org.eclipse.jetty.io.EofException;

/* JADX INFO: compiled from: HttpParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class k implements q {
    public static final vk.c w = vk.b.a(k.class);
    public final a a;
    public final Buffers b;
    public final ik.k c;
    public ik.d d;
    public ik.d e;
    public ik.d f;
    public ik.e.a g;
    public String j;
    public int k;
    public boolean l;
    public boolean m;
    public byte p;
    public int q;
    public long r;
    public long s;
    public int t;
    public int u;
    public boolean v;
    public final ik.m n = new ik.m();
    public int o = -14;
    public final ik.m.a h = new ik.m.a();
    public final ik.m.a i = new ik.m.a();

    /* JADX INFO: compiled from: HttpParser.java */
    public static abstract class a {
        public abstract void a(ik.d dVar) throws IOException;

        public abstract void b();

        public abstract void c() throws IOException;

        public abstract void d(long j) throws IOException;

        public abstract void e(ik.d dVar, ik.d dVar2) throws IOException;

        public abstract void f(ik.d dVar, ik.d dVar2, ik.d dVar3) throws IOException;

        public abstract void g(ik.d dVar, int i, ik.d dVar2) throws IOException;
    }

    public String toString() {
        return String.format("%s{s=%d,l=%d,c=%d}", getClass().getSimpleName(), Integer.valueOf(this.o), Integer.valueOf(this.q), Long.valueOf(this.r));
    }

    public int b() throws IOException {
        ik.m mVar = this.n;
        if (mVar != null && mVar.length() > 0) {
            return this.n.length();
        }
        if (this.c.g()) {
            if (this.o <= 0) {
                return 0;
            }
            ik.k kVar = this.c;
            return (!(kVar instanceof jk.b) || ((jk.b) kVar).B().available() <= 0) ? 0 : 1;
        }
        k();
        ik.m mVar2 = this.n;
        if (mVar2 == null) {
            return 0;
        }
        return mVar2.length();
    }

    public ik.d c(long j) throws IOException {
        ik.k kVar;
        if (this.n.length() > 0) {
            return this.n;
        }
        if (g() <= 0 || j(7)) {
            return null;
        }
        try {
            k();
            while (this.n.length() == 0 && !j(0) && !j(7) && (kVar = this.c) != null && kVar.isOpen()) {
                if (!this.c.g()) {
                    if (k() <= 0) {
                        if (!this.c.m(j)) {
                            this.c.close();
                            throw new EofException("timeout");
                        }
                    }
                }
                k();
            }
            if (this.n.length() > 0) {
                return this.n;
            }
            return null;
        } catch (IOException e) {
            this.c.close();
            throw e;
        }
    }

    public int d() throws IOException {
        ik.d dVar;
        ik.d dVar2;
        if (this.f == null) {
            this.f = f();
        }
        if (this.o > 0) {
            ik.d dVar3 = this.f;
            ik.d dVar4 = this.d;
            if (dVar3 == dVar4 && dVar4 != null && !dVar4.hasContent() && (dVar2 = this.e) != null && dVar2.hasContent()) {
                ik.d dVar5 = this.e;
                this.f = dVar5;
                return dVar5.length();
            }
        }
        ik.d dVar6 = this.f;
        ik.d dVar7 = this.d;
        if (dVar6 == dVar7 && this.o > 0 && dVar7.length() == 0 && ((this.l || this.r - this.s > this.d.b0()) && ((dVar = this.e) != null || this.b != null))) {
            if (dVar == null) {
                this.e = this.b.getBuffer();
            }
            this.f = this.e;
        }
        if (this.c == null) {
            return -1;
        }
        ik.d dVar8 = this.f;
        if (dVar8 == this.e || this.o > 0) {
            dVar8.Y();
        }
        if (this.f.H() == 0) {
            w.g("HttpParser Full for {} ", new Object[]{this.c});
            this.f.clear();
            StringBuilder sb = new StringBuilder();
            sb.append("Request Entity Too Large: ");
            sb.append(this.f == this.e ? "body" : "head");
            throw new HttpException(413, sb.toString());
        }
        try {
            return this.c.v(this.f);
        } catch (IOException e) {
            w.a(e);
            if (e instanceof EofException) {
                throw e;
            }
            throw new EofException(e);
        }
    }

    public long e() {
        return this.r;
    }

    public ik.d f() {
        if (this.d == null) {
            ik.d dVarB = this.b.b();
            this.d = dVarB;
            this.h.update(dVarB);
            this.i.update(this.d);
        }
        return this.d;
    }

    public int g() {
        return this.o;
    }

    public boolean h() {
        return this.r == -2;
    }

    public boolean i() throws IOException {
        ik.d dVar;
        ik.d dVar2 = this.d;
        return (dVar2 != null && dVar2.hasContent()) || ((dVar = this.e) != null && dVar.hasContent());
    }

    public boolean isComplete() {
        if (this.k > 0) {
            return j(0) || j(7);
        }
        return j(0);
    }

    public boolean j(int i) {
        return this.o == i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:127:0x0278 */
    /* JADX WARN: Code duplicated, block: B:45:0x00be */
    /* JADX WARN: Code duplicated, block: B:75:0x0121 */
    /* JADX WARN: Code duplicated, block: B:91:0x0196 */
    /* JADX WARN: Multi-variable type inference failed */
    public int k() throws IOException {
        HttpException e;
        HttpException httpException;
        boolean z;
        IOException iOException;
        int iD;
        int i;
        int length;
        ik.d dVarG;
        long j;
        int i2;
        char c = 0;
        byte b = 0;
        try {
            if (this.o == 0) {
                return 0;
            }
            if (this.f == null) {
                this.f = f();
            }
            int i3 = 1;
            if (this.o == 2) {
                long j2 = this.s;
                if (j2 == this.r) {
                    this.o = 0;
                    this.a.d(j2);
                    return 1;
                }
            }
            int length2 = this.f.length();
            if (length2 == 0) {
                try {
                    iD = d();
                    try {
                        w.i("filled {}/{}", new Object[]{Integer.valueOf(iD), Integer.valueOf(this.f.length())});
                        iOException = null;
                    } catch (IOException e2) {
                        iOException = e2;
                        w.d(toString(), iOException);
                    }
                } catch (IOException e3) {
                    iOException = e3;
                    iD = -1;
                }
                if (iD > 0) {
                    i = 1;
                } else {
                    if (iD < 0) {
                        this.m = false;
                        if (this.o > 0 && this.f.length() > 0 && !this.v) {
                            ik.d dVar = this.f;
                            ik.d dVar2 = dVar.get(dVar.length());
                            this.s += (long) dVar2.length();
                            this.n.update(dVar2);
                            this.a.a(dVar2);
                        }
                        int i4 = this.o;
                        if (i4 == 0) {
                            this.o = 0;
                        } else if (i4 == 1) {
                            this.o = 0;
                            this.a.d(this.s);
                        } else if (i4 != 7) {
                            this.o = 0;
                            if (!this.v) {
                                this.a.b();
                            }
                            this.a.d(this.s);
                        } else {
                            this.o = 0;
                        }
                        if (iOException != null) {
                            throw iOException;
                        }
                        if (!isComplete() && !p()) {
                            throw new EofException();
                        }
                        return -1;
                    }
                    i = 0;
                }
                length = this.f.length();
            } else {
                length = length2;
                i = 0;
            }
            byte[] bArrS = this.f.S();
            int i5 = this.o;
            while (true) {
                int i6 = this.o;
                try {
                    if (i6 < 0) {
                        int i7 = length - 1;
                        if (length > 0) {
                            if (i5 != i6) {
                                i++;
                                i5 = i6;
                            }
                            byte b2 = this.f.get();
                            if (this.p != 13) {
                                this.p = b;
                                try {
                                    switch (this.o) {
                                        case -14:
                                            this.r = -3L;
                                            this.g = null;
                                            if (b2 > 32 || b2 < 0) {
                                                this.f.O();
                                                this.o = -13;
                                            }
                                            break;
                                        case -13:
                                            if (b2 == 32) {
                                                this.h.update(this.f.c0(), this.f.getIndex() - 1);
                                                this.k = o.a.b(this.h) == null ? -1 : 0;
                                                this.o = -12;
                                            } else if (b2 < 32 && b2 >= 0) {
                                                throw new HttpException(400);
                                            }
                                            break;
                                        case -12:
                                            if (b2 > 32 || b2 < 0) {
                                                this.f.O();
                                                if (this.k >= 0) {
                                                    this.o = -11;
                                                    this.k = b2 - 48;
                                                } else {
                                                    this.o = -10;
                                                }
                                            } else if (b2 < 32) {
                                                throw new HttpException(400);
                                            }
                                            break;
                                        case -11:
                                            if (b2 == 32) {
                                                this.i.update(this.f.c0(), this.f.getIndex() - 1);
                                                this.o = -9;
                                            } else if (b2 >= 48 && b2 <= 57) {
                                                this.k = (this.k * 10) + (b2 - 48);
                                            } else if (b2 >= 32 || b2 < 0) {
                                                this.o = -10;
                                                this.k = -1;
                                            } else {
                                                this.a.g(j.a.g(this.h), this.k, null);
                                                this.p = b2;
                                                this.o = -5;
                                                ik.m.a aVar = this.h;
                                                aVar.T(aVar.getIndex());
                                                ik.m.a aVar2 = this.i;
                                                aVar2.T(aVar2.getIndex());
                                                this.j = null;
                                            }
                                            break;
                                        case -10:
                                            if (b2 == 32) {
                                                this.i.update(this.f.c0(), this.f.getIndex() - 1);
                                                this.o = -9;
                                            } else if (b2 < 32 && b2 >= 0) {
                                                this.a.f(j.a.g(this.h), this.f.Z(), null);
                                                this.m = false;
                                                this.o = 7;
                                                this.a.c();
                                                this.a.d(this.s);
                                                return 1;
                                            }
                                            break;
                                        case -9:
                                            if (b2 > 32 || b2 < 0) {
                                                this.f.O();
                                                this.o = -6;
                                            } else if (b2 < 32) {
                                                if (this.k <= 0) {
                                                    this.a.f(j.a.g(this.h), this.i, null);
                                                    this.m = false;
                                                    this.o = 7;
                                                    this.a.c();
                                                    this.a.d(this.s);
                                                    return 1;
                                                }
                                                this.a.g(j.a.g(this.h), this.k, null);
                                                this.p = b2;
                                                this.o = -5;
                                                ik.m.a aVar3 = this.h;
                                                aVar3.T(aVar3.getIndex());
                                                ik.m.a aVar4 = this.i;
                                                aVar4.T(aVar4.getIndex());
                                                this.j = null;
                                            }
                                            break;
                                        case -8:
                                        case -7:
                                        default:
                                            break;
                                        case -6:
                                            if (b2 == 13 || b2 == 10) {
                                                if (this.k > 0) {
                                                    a aVar5 = this.a;
                                                    dVarG = o.a.g(this.h);
                                                    aVar5.g(dVarG, this.k, this.f.Z());
                                                } else {
                                                    a aVar6 = this.a;
                                                    ik.d dVarG2 = j.a.g(this.h);
                                                    ik.m.a aVar7 = this.i;
                                                    ik.d dVarG3 = o.a.g(this.f.Z());
                                                    aVar6.f(dVarG2, aVar7, dVarG3);
                                                    dVarG = dVarG3;
                                                }
                                                this.p = b2;
                                                this.m = o.a.e(dVarG) >= 11;
                                                this.o = -5;
                                                ik.m.a aVar8 = this.h;
                                                aVar8.T(aVar8.getIndex());
                                                ik.m.a aVar9 = this.i;
                                                aVar9.T(aVar9.getIndex());
                                                this.j = null;
                                            }
                                            break;
                                        case -5:
                                            if (b2 != 9 && b2 != 32 && b2 != 58) {
                                                if (this.g != null || this.h.length() > 0 || this.i.length() > 0 || this.j != null) {
                                                    ik.d dVarG4 = this.g;
                                                    if (dVarG4 == null) {
                                                        dVarG4 = i.d.g(this.h);
                                                    }
                                                    this.g = null;
                                                    ik.d hVar = this.j == null ? this.i : new ik.h(this.j);
                                                    int iE = i.d.e(dVarG4);
                                                    if (iE >= 0) {
                                                        if (iE == i3) {
                                                            int iE2 = h.d.e(hVar);
                                                            if (iE2 == -1) {
                                                                for (String str : hVar.toString().split(",")) {
                                                                    int iF = h.d.f(str.trim());
                                                                    if (iF == 1) {
                                                                        try {
                                                                            this.m = false;
                                                                        } catch (HttpException e4) {
                                                                            httpException = e4;
                                                                            z = 0;
                                                                        }
                                                                        break;
                                                                    } else if (iF == 5) {
                                                                        this.m = true;
                                                                    }
                                                                }
                                                            } else if (iE2 == 1) {
                                                                this.m = false;
                                                            } else if (iE2 == 5) {
                                                                this.m = true;
                                                            }
                                                        } else if (iE == 5) {
                                                            h hVar2 = h.d;
                                                            hVar = hVar2.g(hVar);
                                                            if (2 == hVar2.e(hVar)) {
                                                                this.r = -2L;
                                                            } else {
                                                                String string = hVar.toString("ISO-8859-1");
                                                                if (string.endsWith("chunked")) {
                                                                    this.r = -2L;
                                                                } else if (string.indexOf("chunked") >= 0) {
                                                                    throw new HttpException(400, null);
                                                                }
                                                            }
                                                        } else if (iE == 12 && this.r != -2) {
                                                            try {
                                                                long jI = ik.g.i(hVar);
                                                                this.r = jI;
                                                                if (jI <= 0) {
                                                                    this.r = 0L;
                                                                }
                                                            } catch (NumberFormatException e5) {
                                                                w.h(e5);
                                                                throw new HttpException(400);
                                                            }
                                                        }
                                                    }
                                                    this.a.e(dVarG4, hVar);
                                                    ik.m.a aVar10 = this.h;
                                                    aVar10.T(aVar10.getIndex());
                                                    ik.m.a aVar11 = this.i;
                                                    aVar11.T(aVar11.getIndex());
                                                    this.j = null;
                                                }
                                                this.f.Q(-1);
                                                if (b2 != 13 && b2 != 10) {
                                                    this.q = 1;
                                                    this.f.O();
                                                    this.o = -4;
                                                    if (bArrS != null) {
                                                        ik.e.a aVarD = i.d.d(bArrS, this.f.c0(), i7 + 1);
                                                        this.g = aVarD;
                                                        if (aVarD != null) {
                                                            this.q = aVarD.length();
                                                            ik.d dVar3 = this.f;
                                                            dVar3.e0(dVar3.c0() + this.q);
                                                            length = this.f.length();
                                                        }
                                                    }
                                                    b = 0;
                                                    i3 = 1;
                                                    break;
                                                }
                                                int i8 = this.k;
                                                if (i8 > 0 && (i8 == 304 || i8 == 204 || i8 < 200)) {
                                                    this.r = 0L;
                                                    j = 0;
                                                } else if (this.r != -3) {
                                                    j = 0;
                                                } else if (i8 == 0 || i8 == 304 || i8 == 204 || i8 < 200) {
                                                    j = 0;
                                                    this.r = 0L;
                                                } else {
                                                    this.r = -1L;
                                                    j = 0;
                                                }
                                                this.s = j;
                                                this.p = b2;
                                                if (b2 == 13 && this.f.hasContent() && this.f.peek() == 10) {
                                                    this.p = this.f.get();
                                                }
                                                long j3 = this.r;
                                                int i9 = j3 > 2147483647L ? Integer.MAX_VALUE : (int) j3;
                                                if (i9 == -2) {
                                                    this.o = 3;
                                                    this.a.c();
                                                } else if (i9 == -1) {
                                                    this.o = 1;
                                                    this.a.c();
                                                } else {
                                                    if (i9 == 0) {
                                                        this.o = (this.m || ((i2 = this.k) >= 100 && i2 < 200)) ? 0 : 7;
                                                        this.a.c();
                                                        this.a.d(this.s);
                                                        return 1;
                                                    }
                                                    this.o = 2;
                                                    this.a.c();
                                                }
                                                return 1;
                                            }
                                            this.q = -1;
                                            this.o = -2;
                                            break;
                                        case -4:
                                            if (b2 != 9) {
                                                if (b2 == 10 || b2 == 13) {
                                                    if (this.q > 0) {
                                                        this.h.update(this.f.c0(), this.f.c0() + this.q);
                                                    }
                                                    this.p = b2;
                                                    this.o = -5;
                                                } else if (b2 != 32) {
                                                    if (b2 != 58) {
                                                        this.g = null;
                                                        if (this.q == -1) {
                                                            this.f.O();
                                                        }
                                                        this.q = this.f.getIndex() - this.f.c0();
                                                        this.o = -3;
                                                    } else {
                                                        if (this.q > 0 && this.g == null) {
                                                            this.h.update(this.f.c0(), this.f.c0() + this.q);
                                                        }
                                                        this.q = -1;
                                                        this.o = -2;
                                                    }
                                                }
                                            }
                                            break;
                                        case -3:
                                            if (b2 == 9) {
                                                this.o = -4;
                                            } else if (b2 == 10 || b2 == 13) {
                                                if (this.q > 0) {
                                                    this.h.update(this.f.c0(), this.f.c0() + this.q);
                                                }
                                                this.p = b2;
                                                this.o = -5;
                                            } else if (b2 == 32) {
                                                this.o = -4;
                                            } else if (b2 != 58) {
                                                this.g = null;
                                                this.q += i3;
                                            } else {
                                                if (this.q > 0 && this.g == null) {
                                                    this.h.update(this.f.c0(), this.f.c0() + this.q);
                                                }
                                                this.q = -1;
                                                this.o = -2;
                                            }
                                            break;
                                        case -2:
                                            if (b2 != 9) {
                                                if (b2 == 10 || b2 == 13) {
                                                    if (this.q > 0) {
                                                        if (this.i.length() == 0) {
                                                            this.i.update(this.f.c0(), this.f.c0() + this.q);
                                                        } else {
                                                            if (this.j == null) {
                                                                this.j = this.i.toString("ISO-8859-1");
                                                            }
                                                            this.i.update(this.f.c0(), this.f.c0() + this.q);
                                                            this.j += " " + this.i.toString("ISO-8859-1");
                                                        }
                                                    }
                                                    this.p = b2;
                                                    this.o = -5;
                                                } else if (b2 != 32) {
                                                    if (this.q == -1) {
                                                        this.f.O();
                                                    }
                                                    this.q = this.f.getIndex() - this.f.c0();
                                                    this.o = -1;
                                                }
                                            }
                                            break;
                                        case -1:
                                            if (b2 == 9) {
                                                this.o = -2;
                                            } else if (b2 == 10 || b2 == 13) {
                                                if (this.q > 0) {
                                                    if (this.i.length() == 0) {
                                                        this.i.update(this.f.c0(), this.f.c0() + this.q);
                                                    } else {
                                                        if (this.j == null) {
                                                            this.j = this.i.toString("ISO-8859-1");
                                                        }
                                                        this.i.update(this.f.c0(), this.f.c0() + this.q);
                                                        this.j += " " + this.i.toString("ISO-8859-1");
                                                    }
                                                }
                                                this.p = b2;
                                                this.o = -5;
                                            } else if (b2 != 32) {
                                                this.q += i3;
                                            } else {
                                                this.o = -2;
                                            }
                                            break;
                                    }
                                } catch (HttpException e6) {
                                    e = e6;
                                    c = '\r';
                                    httpException = e;
                                    z = c;
                                }
                            } else {
                                if (b2 != 10) {
                                    throw new HttpException(400);
                                }
                                this.p = (byte) 10;
                            }
                            length = i7;
                            b = 0;
                            i3 = 1;
                        }
                        this.m = z;
                        this.o = 7;
                        throw httpException;
                    }
                } catch (HttpException e7) {
                    httpException = e7;
                    z = 0;
                }
            }
            int i10 = this.k;
            if (i10 > 0 && this.v) {
                this.o = (this.m || (i10 >= 100 && i10 < 200)) ? 0 : 7;
                this.a.d(this.r);
            }
            int length3 = this.f.length();
            int i11 = this.o;
            while (true) {
                int i12 = this.o;
                if (i12 > 0 && length3 > 0) {
                    if (i11 != i12) {
                        i++;
                        i11 = i12;
                    }
                    if (this.p == 13 && this.f.peek() == 10) {
                        this.p = this.f.get();
                        length3 = this.f.length();
                    } else {
                        try {
                            this.p = (byte) 0;
                            switch (this.o) {
                                case 1:
                                    ik.d dVar4 = this.f;
                                    ik.d dVar5 = dVar4.get(dVar4.length());
                                    this.s += (long) dVar5.length();
                                    this.n.update(dVar5);
                                    this.a.a(dVar5);
                                    return 1;
                                case 2:
                                    long j4 = this.r;
                                    long j5 = this.s;
                                    long j6 = j4 - j5;
                                    if (j6 == 0) {
                                        this.o = this.m ? 0 : 7;
                                        this.a.d(j5);
                                        return 1;
                                    }
                                    if (length3 > j6) {
                                        length3 = (int) j6;
                                    }
                                    ik.d dVar6 = this.f.get(length3);
                                    this.s += (long) dVar6.length();
                                    this.n.update(dVar6);
                                    this.a.a(dVar6);
                                    long j7 = this.s;
                                    if (j7 != this.r) {
                                        return 1;
                                    }
                                    this.o = this.m ? 0 : 7;
                                    this.a.d(j7);
                                    return 1;
                                case 3:
                                    byte bPeek = this.f.peek();
                                    if (bPeek == 13 || bPeek == 10) {
                                        this.p = this.f.get();
                                    } else if (bPeek <= 32) {
                                        this.f.get();
                                    } else {
                                        this.t = 0;
                                        this.u = 0;
                                        this.o = 4;
                                    }
                                    length3 = this.f.length();
                                    break;
                                case 4:
                                    byte b3 = this.f.get();
                                    if (b3 == 13 || b3 == 10) {
                                        this.p = b3;
                                        if (this.t == 0) {
                                            if (b3 == 13 && this.f.hasContent() && this.f.peek() == 10) {
                                                this.p = this.f.get();
                                            }
                                            this.o = this.m ? 0 : 7;
                                            this.a.d(this.s);
                                            return 1;
                                        }
                                        this.o = 6;
                                    } else {
                                        if (b3 > 32 && b3 != 59) {
                                            if (b3 >= 48 && b3 <= 57) {
                                                this.t = (this.t * 16) + (b3 - 48);
                                            } else if (b3 >= 97 && b3 <= 102) {
                                                this.t = (this.t * 16) + ((b3 + 10) - 97);
                                            } else {
                                                if (b3 < 65 || b3 > 70) {
                                                    throw new IOException("bad chunk char: " + ((int) b3));
                                                }
                                                this.t = (this.t * 16) + ((b3 + 10) - 65);
                                            }
                                            length3 = this.f.length();
                                        }
                                        this.o = 5;
                                    }
                                    length3 = this.f.length();
                                    break;
                                case 5:
                                    byte b4 = this.f.get();
                                    if (b4 == 13 || b4 == 10) {
                                        this.p = b4;
                                        if (this.t == 0) {
                                            if (b4 == 13 && this.f.hasContent() && this.f.peek() == 10) {
                                                this.p = this.f.get();
                                            }
                                            this.o = this.m ? 0 : 7;
                                            this.a.d(this.s);
                                            return 1;
                                        }
                                        this.o = 6;
                                    }
                                    length3 = this.f.length();
                                    break;
                                case 6:
                                    int i13 = this.t - this.u;
                                    if (i13 != 0) {
                                        if (length3 > i13) {
                                            length3 = i13;
                                        }
                                        ik.d dVar7 = this.f.get(length3);
                                        this.s += (long) dVar7.length();
                                        this.u += dVar7.length();
                                        this.n.update(dVar7);
                                        this.a.a(dVar7);
                                        return 1;
                                    }
                                    this.o = 3;
                                    length3 = this.f.length();
                                    break;
                                    break;
                                case 7:
                                    if (this.f.length() > 2) {
                                        this.o = 0;
                                        this.c.close();
                                    } else {
                                        while (this.f.length() > 0) {
                                            if (!Character.isWhitespace(this.f.get())) {
                                                this.o = 0;
                                                this.c.close();
                                                this.f.clear();
                                            }
                                        }
                                    }
                                    this.f.clear();
                                    length3 = this.f.length();
                                    break;
                                default:
                                    length3 = this.f.length();
                                    break;
                            }
                        } catch (HttpException e8) {
                            httpException = e8;
                            z = 0;
                        }
                    }
                }
            }
            return i;
        } catch (HttpException e9) {
            e = e9;
        }
    }

    public void l(boolean z) {
        this.v = z;
    }

    public void m(int i) {
        this.o = i;
        this.r = -3L;
    }

    public boolean p() {
        return j(-14);
    }

    public void q() {
        Buffers buffers;
        Buffers buffers2;
        ik.d dVar = this.e;
        if (dVar != null && !dVar.hasContent() && this.e.c0() == -1 && (buffers2 = this.b) != null) {
            ik.d dVar2 = this.f;
            ik.d dVar3 = this.e;
            if (dVar2 == dVar3) {
                this.f = this.d;
            }
            if (buffers2 != null) {
                buffers2.a(dVar3);
            }
            this.e = null;
        }
        ik.d dVar4 = this.d;
        if (dVar4 == null || dVar4.hasContent() || this.d.c0() != -1 || (buffers = this.b) == null) {
            return;
        }
        ik.d dVar5 = this.f;
        ik.d dVar6 = this.d;
        if (dVar5 == dVar6) {
            this.f = null;
        }
        buffers.a(dVar6);
        this.d = null;
    }

    public void r(boolean z) {
        this.m = z;
        if (z) {
            return;
        }
        int i = this.o;
        if (i == 0 || i == -14) {
            this.o = 7;
        }
    }

    public void reset() {
        int i;
        ik.d dVar;
        ik.m mVar = this.n;
        mVar.e0(mVar.P());
        if (this.m) {
            i = -14;
        } else {
            i = this.c.z() ? 0 : 7;
        }
        this.o = i;
        this.r = -3L;
        this.s = 0L;
        this.q = 0;
        this.k = 0;
        if (this.p == 13 && (dVar = this.f) != null && dVar.hasContent() && this.f.peek() == 10) {
            this.p = this.f.get();
        }
        ik.d dVar2 = this.e;
        if (dVar2 != null && dVar2.hasContent()) {
            ik.d dVar3 = this.d;
            if (dVar3 == null) {
                f();
            } else {
                dVar3.Q(-1);
                this.d.Y();
            }
            int iH = this.d.H();
            if (iH > this.e.length()) {
                iH = this.e.length();
            }
            ik.d dVar4 = this.e;
            dVar4.K(dVar4.getIndex(), iH);
            ik.d dVar5 = this.e;
            dVar5.skip(this.d.R(dVar5.K(dVar5.getIndex(), iH)));
        }
        ik.d dVar6 = this.d;
        if (dVar6 != null) {
            dVar6.Q(-1);
            this.d.Y();
        }
        ik.d dVar7 = this.e;
        if (dVar7 != null) {
            dVar7.Q(-1);
        }
        this.f = this.d;
        q();
    }

    public boolean s() {
        return this.m;
    }

    public k(Buffers buffers, ik.k kVar, a aVar) {
        this.b = buffers;
        this.c = kVar;
        this.a = aVar;
    }

    public boolean a() throws IOException {
        boolean z;
        ik.d dVar;
        boolean z2;
        if (k() > 0) {
            z = true;
        } else {
            z = false;
        }
        while (!isComplete() && (dVar = this.f) != null && dVar.length() > 0 && !this.n.hasContent()) {
            if (k() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            z |= z2;
        }
        return z;
    }
}
