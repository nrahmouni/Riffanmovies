package x3;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import java.util.Collections;

/* JADX INFO: compiled from: LatmReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class r implements m {
    public final String a;
    public final e5.r b;
    public final e5.q c;
    public o3.u d;
    public Format e;
    public String f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public long q;
    public int r;
    public long s;
    public int t;

    public static long c(e5.q qVar) {
        return qVar.h((qVar.h(2) + 1) * 8);
    }

    public final void f(e5.q qVar) {
        int iH = qVar.h(3);
        this.o = iH;
        if (iH == 0) {
            qVar.q(8);
            return;
        }
        if (iH == 1) {
            qVar.q(9);
            return;
        }
        if (iH == 3 || iH == 4 || iH == 5) {
            qVar.q(6);
        } else {
            if (iH != 6 && iH != 7) {
                throw new IllegalStateException();
            }
            qVar.q(1);
        }
    }

    @Override // x3.m
    public void packetFinished() {
    }

    @Override // x3.m
    public void seek() {
        this.g = 0;
        this.l = false;
    }

    public final int g(e5.q qVar) throws ParserException {
        int iH;
        if (this.o != 0) {
            throw new ParserException();
        }
        int i = 0;
        do {
            iH = qVar.h(8);
            i += iH;
        } while (iH == 255);
        return i;
    }

    public final void i(e5.q qVar) throws ParserException {
        boolean zG;
        int iH = qVar.h(1);
        int iH2 = iH == 1 ? qVar.h(1) : 0;
        this.m = iH2;
        if (iH2 != 0) {
            throw new ParserException();
        }
        if (iH == 1) {
            c(qVar);
        }
        if (!qVar.g()) {
            throw new ParserException();
        }
        this.n = qVar.h(6);
        int iH3 = qVar.h(4);
        int iH4 = qVar.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw new ParserException();
        }
        if (iH == 0) {
            int iE = qVar.e();
            int iE2 = e(qVar);
            qVar.o(iE);
            byte[] bArr = new byte[(iE2 + 7) / 8];
            qVar.i(bArr, 0, iE2);
            Format formatP = Format.p(this.f, "audio/mp4a-latm", null, -1, -1, this.t, this.r, Collections.singletonList(bArr), null, 0, this.a);
            if (!formatP.equals(this.e)) {
                this.e = formatP;
                this.s = 1024000000 / ((long) formatP.w);
                this.d.a(formatP);
            }
        } else {
            qVar.q(((int) c(qVar)) - e(qVar));
        }
        f(qVar);
        boolean zG2 = qVar.g();
        this.p = zG2;
        this.q = 0L;
        if (zG2) {
            if (iH == 1) {
                this.q = c(qVar);
            } else {
                do {
                    zG = qVar.g();
                    this.q = (this.q << 8) + ((long) qVar.h(8));
                } while (zG);
            }
        }
        if (qVar.g()) {
            qVar.q(8);
        }
    }

    public final void j(int i) {
        this.b.H(i);
        this.c.m(this.b.a);
    }

    @Override // x3.m
    public void packetStarted(long j, int i) {
        this.k = j;
    }

    public r(@Nullable String str) {
        this.a = str;
        e5.r rVar = new e5.r(1024);
        this.b = rVar;
        this.c = new e5.q(rVar.a);
    }

    @Override // x3.m
    public void a(e5.r rVar) throws ParserException {
        while (rVar.a() > 0) {
            int i = this.g;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            int iMin = Math.min(rVar.a(), this.i - this.h);
                            rVar.h(this.c.a, this.h, iMin);
                            int i2 = this.h + iMin;
                            this.h = i2;
                            if (i2 == this.i) {
                                this.c.o(0);
                                d(this.c);
                                this.g = 0;
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        int iY = ((this.j & (-225)) << 8) | rVar.y();
                        this.i = iY;
                        if (iY > this.b.a.length) {
                            j(iY);
                        }
                        this.h = 0;
                        this.g = 3;
                    }
                } else {
                    int iY2 = rVar.y();
                    if ((iY2 & 224) == 224) {
                        this.j = iY2;
                        this.g = 2;
                    } else if (iY2 != 86) {
                        this.g = 0;
                    }
                }
            } else if (rVar.y() == 86) {
                this.g = 1;
            }
        }
    }

    @Override // x3.m
    public void b(o3.i iVar, h0.d dVar) {
        dVar.a();
        this.d = iVar.track(dVar.c(), 1);
        this.f = dVar.b();
    }

    public final void d(e5.q qVar) throws ParserException {
        if (!qVar.g()) {
            this.l = true;
            i(qVar);
        } else if (!this.l) {
            return;
        }
        if (this.m == 0) {
            if (this.n == 0) {
                h(qVar, g(qVar));
                if (this.p) {
                    qVar.q((int) this.q);
                    return;
                }
                return;
            }
            throw new ParserException();
        }
        throw new ParserException();
    }

    public final int e(e5.q qVar) throws ParserException {
        int iB = qVar.b();
        Pair pairI = e5.c.i(qVar, true);
        this.r = ((Integer) pairI.first).intValue();
        this.t = ((Integer) pairI.second).intValue();
        return iB - qVar.b();
    }

    public final void h(e5.q qVar, int i) {
        int iE = qVar.e();
        if ((iE & 7) == 0) {
            this.b.L(iE >> 3);
        } else {
            qVar.i(this.b.a, 0, i * 8);
            this.b.L(0);
        }
        this.d.d(this.b, i);
        this.d.c(this.k, 1, i, 0, null);
        this.k += this.s;
    }
}
