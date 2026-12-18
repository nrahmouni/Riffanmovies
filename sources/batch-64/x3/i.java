package x3;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: AdtsReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class i implements m {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f0v = {73, 68, 51};
    public final boolean a;
    public final e5.q b;
    public final e5.r c;
    public final String d;
    public String e;
    public o3.u f;
    public o3.u g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public long q;
    public int r;
    public long s;
    public o3.u t;
    public long u;

    public i(boolean z) {
        this(z, null);
    }

    public static boolean i(int i) {
        return (i & 65526) == 65520;
    }

    public final void m() {
        this.l = false;
        o();
    }

    public final void n() {
        this.h = 1;
        this.i = 0;
    }

    public final void o() {
        this.h = 0;
        this.i = 0;
        this.j = 256;
    }

    public final void p() {
        this.h = 3;
        this.i = 0;
    }

    @Override // x3.m
    public void packetFinished() {
    }

    public final void q() {
        this.h = 2;
        this.i = f0v.length;
        this.r = 0;
        this.c.L(0);
    }

    public final void r(o3.u uVar, long j, int i, int i2) {
        this.h = 4;
        this.i = i;
        this.t = uVar;
        this.u = j;
        this.r = i2;
    }

    public i(boolean z, String str) {
        this.b = new e5.q(new byte[7]);
        this.c = new e5.r(Arrays.copyOf(f0v, 10));
        o();
        this.m = -1;
        this.n = -1;
        this.q = -9223372036854775807L;
        this.a = z;
        this.d = str;
    }

    public final boolean d(e5.r rVar, int i) {
        rVar.L(i + 1);
        if (!s(rVar, this.b.a, 1)) {
            return false;
        }
        this.b.o(4);
        int iH = this.b.h(1);
        int i2 = this.m;
        if (i2 != -1 && iH != i2) {
            return false;
        }
        if (this.n != -1) {
            if (!s(rVar, this.b.a, 1)) {
                return true;
            }
            this.b.o(2);
            if (this.b.h(4) != this.n) {
                return false;
            }
            rVar.L(i + 2);
        }
        if (!s(rVar, this.b.a, 4)) {
            return true;
        }
        this.b.o(14);
        int iH2 = this.b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArr = rVar.a;
        int iD = rVar.d();
        int i3 = i + iH2;
        if (i3 >= iD) {
            return true;
        }
        byte b = bArr[i3];
        if (b == -1) {
            int i4 = i3 + 1;
            if (i4 == iD) {
                return true;
            }
            return h((byte) -1, bArr[i4]) && ((bArr[i4] & 8) >> 3) == iH;
        }
        if (b != 73) {
            return false;
        }
        int i5 = i3 + 1;
        if (i5 == iD) {
            return true;
        }
        if (bArr[i5] != 68) {
            return false;
        }
        int i6 = i3 + 2;
        return i6 == iD || bArr[i6] == 51;
    }

    public final void f(e5.r rVar) {
        byte[] bArr = rVar.a;
        int iC = rVar.c();
        int iD = rVar.d();
        while (iC < iD) {
            int i = iC + 1;
            int i2 = bArr[iC] & 255;
            if (this.j == 512 && h((byte) -1, (byte) i2) && (this.l || d(rVar, i - 2))) {
                this.o = (i2 & 8) >> 3;
                this.k = (i2 & 1) == 0;
                if (this.l) {
                    p();
                } else {
                    n();
                }
                rVar.L(i);
                return;
            }
            int i3 = this.j;
            int i4 = i2 | i3;
            if (i4 == 329) {
                this.j = 768;
            } else if (i4 == 511) {
                this.j = 512;
            } else if (i4 == 836) {
                this.j = 1024;
            } else if (i4 == 1075) {
                q();
                rVar.L(i);
                return;
            } else if (i3 != 256) {
                this.j = 256;
                i--;
            }
            iC = i;
        }
        rVar.L(iC);
    }

    public long g() {
        return this.q;
    }

    public final boolean h(byte b, byte b2) {
        return i(((b & 255) << 8) | (b2 & 255));
    }

    public final void j() throws ParserException {
        this.b.o(0);
        if (this.p) {
            this.b.q(10);
        } else {
            int iH = this.b.h(2) + 1;
            if (iH != 2) {
                e5.k.h("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
                iH = 2;
            }
            this.b.q(5);
            byte[] bArrA = e5.c.a(iH, this.n, this.b.h(3));
            Pair pairJ = e5.c.j(bArrA);
            Format formatP = Format.p(this.e, "audio/mp4a-latm", null, -1, -1, ((Integer) pairJ.second).intValue(), ((Integer) pairJ.first).intValue(), Collections.singletonList(bArrA), null, 0, this.d);
            this.q = 1024000000 / ((long) formatP.w);
            this.f.a(formatP);
            this.p = true;
        }
        this.b.q(4);
        int iH2 = (this.b.h(13) - 2) - 5;
        if (this.k) {
            iH2 -= 2;
        }
        r(this.f, this.q, 0, iH2);
    }

    public final void k() {
        this.g.d(this.c, 10);
        this.c.L(6);
        r(this.g, 0L, 10, this.c.x() + 10);
    }

    @Override // x3.m
    public void packetStarted(long j, int i) {
        this.s = j;
    }

    @Override // x3.m
    public void a(e5.r rVar) throws ParserException {
        int i;
        while (rVar.a() > 0) {
            int i2 = this.h;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                l(rVar);
                            } else {
                                throw new IllegalStateException();
                            }
                        } else {
                            if (this.k) {
                                i = 7;
                            } else {
                                i = 5;
                            }
                            if (e(rVar, this.b.a, i)) {
                                j();
                            }
                        }
                    } else if (e(rVar, this.c.a, 10)) {
                        k();
                    }
                } else {
                    c(rVar);
                }
            } else {
                f(rVar);
            }
        }
    }

    @Override // x3.m
    public void b(o3.i iVar, h0.d dVar) {
        dVar.a();
        this.e = dVar.b();
        this.f = iVar.track(dVar.c(), 1);
        if (this.a) {
            dVar.a();
            o3.u uVarTrack = iVar.track(dVar.c(), 4);
            this.g = uVarTrack;
            uVarTrack.a(Format.t(dVar.b(), "application/id3", null, -1, null));
            return;
        }
        this.g = new o3.f();
    }

    public final void c(e5.r rVar) {
        if (rVar.a() == 0) {
            return;
        }
        this.b.a[0] = rVar.a[rVar.c()];
        this.b.o(2);
        int iH = this.b.h(4);
        int i = this.n;
        if (i != -1 && iH != i) {
            m();
            return;
        }
        if (!this.l) {
            this.l = true;
            this.m = this.o;
            this.n = iH;
        }
        p();
    }

    public final boolean e(e5.r rVar, byte[] bArr, int i) {
        int iMin = Math.min(rVar.a(), i - this.i);
        rVar.h(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    public final void l(e5.r rVar) {
        int iMin = Math.min(rVar.a(), this.r - this.i);
        this.t.d(rVar, iMin);
        int i = this.i + iMin;
        this.i = i;
        int i2 = this.r;
        if (i == i2) {
            this.t.c(this.s, 1, i2, 0, null);
            this.s += this.u;
            o();
        }
    }

    public final boolean s(e5.r rVar, byte[] bArr, int i) {
        if (rVar.a() < i) {
            return false;
        }
        rVar.h(bArr, 0, i);
        return true;
    }

    @Override // x3.m
    public void seek() {
        m();
    }
}
