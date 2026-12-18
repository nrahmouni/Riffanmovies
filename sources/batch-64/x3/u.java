package x3;

import com.google.android.exoplayer2.ParserException;

/* JADX INFO: compiled from: PesReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class u implements h0 {
    public final m a;
    public final e5.q b = new e5.q(new byte[10]);
    public int c = 0;
    public int d;
    public e5.d0 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;
    public long l;

    public final void seek() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.seek();
    }

    public final void a(e5.r rVar, int i) throws ParserException {
        if ((i & 1) != 0) {
            int i2 = this.c;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    e5.k.h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.j != -1) {
                        e5.k.h("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    this.a.packetFinished();
                }
            }
            f(1);
        }
        while (rVar.a() > 0) {
            int i3 = this.c;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        if (c(rVar, this.b.a, Math.min(10, this.i)) && c(rVar, null, this.i)) {
                            e();
                            i |= this.k ? 4 : 0;
                            this.a.packetStarted(this.l, i);
                            f(3);
                        }
                    } else {
                        if (i3 != 3) {
                            throw new IllegalStateException();
                        }
                        int iA = rVar.a();
                        int i4 = this.j;
                        int i5 = i4 != -1 ? iA - i4 : 0;
                        if (i5 > 0) {
                            iA -= i5;
                            rVar.K(rVar.c() + iA);
                        }
                        this.a.a(rVar);
                        int i6 = this.j;
                        if (i6 != -1) {
                            int i7 = i6 - iA;
                            this.j = i7;
                            if (i7 == 0) {
                                this.a.packetFinished();
                                f(1);
                            }
                        }
                    }
                } else if (c(rVar, this.b.a, 9)) {
                    f(d() ? 2 : 0);
                }
            } else {
                rVar.M(rVar.a());
            }
        }
    }

    public void b(e5.d0 d0Var, o3.i iVar, h0.d dVar) {
        this.e = d0Var;
        this.a.b(iVar, dVar);
    }

    public final boolean d() {
        this.b.o(0);
        int iH = this.b.h(24);
        if (iH != 1) {
            e5.k.h("PesReader", "Unexpected start code prefix: " + iH);
            this.j = -1;
            return false;
        }
        this.b.q(8);
        int iH2 = this.b.h(16);
        this.b.q(5);
        this.k = this.b.g();
        this.b.q(2);
        this.f = this.b.g();
        this.g = this.b.g();
        this.b.q(6);
        int iH3 = this.b.h(8);
        this.i = iH3;
        if (iH2 == 0) {
            this.j = -1;
        } else {
            this.j = ((iH2 + 6) - 9) - iH3;
        }
        return true;
    }

    public final void e() {
        this.b.o(0);
        this.l = -9223372036854775807L;
        if (this.f) {
            this.b.q(4);
            long jH = ((long) this.b.h(3)) << 30;
            this.b.q(1);
            long jH2 = jH | ((long) (this.b.h(15) << 15));
            this.b.q(1);
            long jH3 = jH2 | ((long) this.b.h(15));
            this.b.q(1);
            if (!this.h && this.g) {
                this.b.q(4);
                long jH4 = ((long) this.b.h(3)) << 30;
                this.b.q(1);
                long jH5 = jH4 | ((long) (this.b.h(15) << 15));
                this.b.q(1);
                long jH6 = jH5 | ((long) this.b.h(15));
                this.b.q(1);
                this.e.b(jH6);
                this.h = true;
            }
            this.l = this.e.b(jH3);
        }
    }

    public final void f(int i) {
        this.c = i;
        this.d = 0;
    }

    public u(m mVar) {
        this.a = mVar;
    }

    public final boolean c(e5.r rVar, byte[] bArr, int i) {
        int iMin = Math.min(rVar.a(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            rVar.M(iMin);
        } else {
            rVar.h(bArr, this.d, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }
}
