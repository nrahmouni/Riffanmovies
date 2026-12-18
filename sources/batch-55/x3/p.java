package x3;

import com.google.android.exoplayer2.Format;
import java.util.Collections;

/* JADX INFO: compiled from: H265Reader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class p implements m {
    public final b0 a;
    public String b;
    public o3.u c;
    public a d;
    public boolean e;
    public long l;
    public long m;
    public final boolean[] f = new boolean[3];
    public final t g = new t(32, 128);
    public final t h = new t(33, 128);
    public final t i = new t(34, 128);
    public final t j = new t(39, 128);
    public final t k = new t(40, 128);
    public final e5.r n = new e5.r();

    /* JADX INFO: compiled from: H265Reader.java */
    public static final class a {
        public final o3.u a;
        public long b;
        public boolean c;
        public int d;
        public long e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public long k;
        public long l;
        public boolean m;

        public static boolean b(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        public static boolean c(int i) {
            return i < 32 || i == 40;
        }

        public void f() {
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public void g(long j, int i, int i2, long j2, boolean z2) {
            this.g = false;
            this.h = false;
            this.e = j2;
            this.d = 0;
            this.b = j;
            if (!c(i2)) {
                if (this.i && !this.j) {
                    if (z2) {
                        d(i);
                    }
                    this.i = false;
                }
                if (b(i2)) {
                    this.h = !this.j;
                    this.j = true;
                }
            }
            boolean z3 = i2 >= 16 && i2 <= 21;
            this.c = z3;
            this.f = z3 || i2 <= 9;
        }

        public void a(long j, int i, boolean z2) {
            if (this.j && this.g) {
                this.m = this.c;
                this.j = false;
            } else if (this.h || this.g) {
                if (z2 && this.i) {
                    d(i + ((int) (j - this.b)));
                }
                this.k = this.b;
                this.l = this.e;
                this.m = this.c;
                this.i = true;
            }
        }

        public final void d(int i) {
            boolean z2 = this.m;
            this.a.c(this.l, z2 ? 1 : 0, (int) (this.b - this.k), i, null);
        }

        public void e(byte[] bArr, int i, int i2) {
            if (this.f) {
                int i3 = this.d;
                int i4 = (i + 2) - i3;
                if (i4 >= i2) {
                    this.d = i3 + (i2 - i);
                } else {
                    this.g = (bArr[i4] & 128) != 0;
                    this.f = false;
                }
            }
        }

        public a(o3.u uVar) {
            this.a = uVar;
        }
    }

    public static void f(e5.s sVar) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                int i3 = 1;
                if (sVar.d()) {
                    int iMin = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        sVar.g();
                    }
                    for (int i4 = 0; i4 < iMin; i4++) {
                        sVar.g();
                    }
                } else {
                    sVar.h();
                }
                if (i == 3) {
                    i3 = 3;
                }
                i2 += i3;
            }
        }
    }

    public void packetFinished() {
    }

    public static Format e(String str, t tVar, t tVar2, t tVar3) {
        float f;
        int i = tVar.e;
        byte[] bArr = new byte[tVar2.e + i + tVar3.e];
        System.arraycopy(tVar.d, 0, bArr, 0, i);
        System.arraycopy(tVar2.d, 0, bArr, tVar.e, tVar2.e);
        System.arraycopy(tVar3.d, 0, bArr, tVar.e + tVar2.e, tVar3.e);
        e5.s sVar = new e5.s(tVar2.d, 0, tVar2.e);
        sVar.l(44);
        int iE = sVar.e(3);
        sVar.k();
        sVar.l(88);
        sVar.l(8);
        int i2 = 0;
        for (int i3 = 0; i3 < iE; i3++) {
            if (sVar.d()) {
                i2 += 89;
            }
            if (sVar.d()) {
                i2 += 8;
            }
        }
        sVar.l(i2);
        if (iE > 0) {
            sVar.l((8 - iE) * 2);
        }
        sVar.h();
        int iH = sVar.h();
        if (iH == 3) {
            sVar.k();
        }
        int iH2 = sVar.h();
        int iH3 = sVar.h();
        if (sVar.d()) {
            int iH4 = sVar.h();
            int iH5 = sVar.h();
            int iH6 = sVar.h();
            int iH7 = sVar.h();
            iH2 -= ((iH == 1 || iH == 2) ? 2 : 1) * (iH4 + iH5);
            iH3 -= (iH == 1 ? 2 : 1) * (iH6 + iH7);
        }
        int i4 = iH2;
        int i5 = iH3;
        sVar.h();
        sVar.h();
        int iH8 = sVar.h();
        for (int i6 = sVar.d() ? 0 : iE; i6 <= iE; i6++) {
            sVar.h();
            sVar.h();
            sVar.h();
        }
        sVar.h();
        sVar.h();
        sVar.h();
        sVar.h();
        sVar.h();
        sVar.h();
        if (sVar.d() && sVar.d()) {
            f(sVar);
        }
        sVar.l(2);
        if (sVar.d()) {
            sVar.l(8);
            sVar.h();
            sVar.h();
            sVar.k();
        }
        g(sVar);
        if (sVar.d()) {
            for (int i7 = 0; i7 < sVar.h(); i7++) {
                sVar.l(iH8 + 4 + 1);
            }
        }
        sVar.l(2);
        float f2 = 1.0f;
        if (sVar.d() && sVar.d()) {
            int iE2 = sVar.e(8);
            if (iE2 == 255) {
                int iE3 = sVar.e(16);
                int iE4 = sVar.e(16);
                if (iE3 != 0 && iE4 != 0) {
                    f2 = iE3 / iE4;
                }
            } else {
                float[] fArr = e5.o.b;
                if (iE2 < fArr.length) {
                    f = fArr[iE2];
                } else {
                    e5.k.h("H265Reader", "Unexpected aspect_ratio_idc value: " + iE2);
                }
            }
            f = f2;
        } else {
            f = f2;
        }
        return Format.B(str, "video/hevc", null, -1, -1, i4, i5, -1.0f, Collections.singletonList(bArr), -1, f, null);
    }

    public void a(e5.r rVar) {
        while (rVar.a() > 0) {
            int iC = rVar.c();
            int iD = rVar.d();
            byte[] bArr = rVar.a;
            this.l += (long) rVar.a();
            this.c.d(rVar, rVar.a());
            while (iC < iD) {
                int iC2 = e5.o.c(bArr, iC, iD, this.f);
                if (iC2 == iD) {
                    d(bArr, iC, iD);
                    return;
                }
                int iE = e5.o.e(bArr, iC2);
                int i = iC2 - iC;
                if (i > 0) {
                    d(bArr, iC, iC2);
                }
                int i2 = iD - iC2;
                long j = this.l - ((long) i2);
                c(j, i2, i < 0 ? -i : 0, this.m);
                h(j, i2, iE, this.m);
                iC = iC2 + 3;
            }
        }
    }

    public final void c(long j, int i, int i2, long j2) {
        this.d.a(j, i, this.e);
        if (!this.e) {
            this.g.b(i2);
            this.h.b(i2);
            this.i.b(i2);
            if (this.g.c() && this.h.c() && this.i.c()) {
                this.c.a(e(this.b, this.g, this.h, this.i));
                this.e = true;
            }
        }
        if (this.j.b(i2)) {
            t tVar = this.j;
            this.n.J(this.j.d, e5.o.k(tVar.d, tVar.e));
            this.n.M(5);
            this.a.a(j2, this.n);
        }
        if (this.k.b(i2)) {
            t tVar2 = this.k;
            this.n.J(this.k.d, e5.o.k(tVar2.d, tVar2.e));
            this.n.M(5);
            this.a.a(j2, this.n);
        }
    }

    public final void d(byte[] bArr, int i, int i2) {
        this.d.e(bArr, i, i2);
        if (!this.e) {
            this.g.a(bArr, i, i2);
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
        }
        this.j.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    public final void h(long j, int i, int i2, long j2) {
        this.d.g(j, i, i2, j2, this.e);
        if (!this.e) {
            this.g.e(i2);
            this.h.e(i2);
            this.i.e(i2);
        }
        this.j.e(i2);
        this.k.e(i2);
    }

    public void packetStarted(long j, int i) {
        this.m = j;
    }

    public void seek() {
        e5.o.a(this.f);
        this.g.d();
        this.h.d();
        this.i.d();
        this.j.d();
        this.k.d();
        this.d.f();
        this.l = 0L;
    }

    public p(b0 b0Var) {
        this.a = b0Var;
    }

    public static void g(e5.s sVar) {
        int iH = sVar.h();
        boolean zD = false;
        int i = 0;
        for (int i2 = 0; i2 < iH; i2++) {
            if (i2 != 0) {
                zD = sVar.d();
            }
            if (zD) {
                sVar.k();
                sVar.h();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (sVar.d()) {
                        sVar.k();
                    }
                }
            } else {
                int iH2 = sVar.h();
                int iH3 = sVar.h();
                int i4 = iH2 + iH3;
                for (int i5 = 0; i5 < iH2; i5++) {
                    sVar.h();
                    sVar.k();
                }
                for (int i6 = 0; i6 < iH3; i6++) {
                    sVar.h();
                    sVar.k();
                }
                i = i4;
            }
        }
    }

    public void b(o3.i iVar, h0.d dVar) {
        dVar.a();
        this.b = dVar.b();
        o3.u uVarTrack = iVar.track(dVar.c(), 2);
        this.c = uVarTrack;
        this.d = new a(uVarTrack);
        this.a.b(iVar, dVar);
    }
}
