package x3;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: Ac3Reader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c implements m {
    public final e5.q a;
    public final e5.r b;
    public final String c;
    public String d;
    public o3.u e;
    public int f;
    public int g;
    public boolean h;
    public long i;
    public Format j;
    public int k;
    public long l;

    public c() {
        this(null);
    }

    @Override // x3.m
    public void packetFinished() {
    }

    @Override // x3.m
    public void seek() {
        this.f = 0;
        this.g = 0;
        this.h = false;
    }

    public c(String str) {
        e5.q qVar = new e5.q(new byte[128]);
        this.a = qVar;
        this.b = new e5.r(qVar.a);
        this.f = 0;
        this.c = str;
    }

    public final void d() {
        this.a.o(0);
        l3.a.b bVarE = l3.a.e(this.a);
        Format format = this.j;
        if (format == null || bVarE.d != format.v || bVarE.c != format.w || bVarE.a != format.i) {
            Format formatP = Format.p(this.d, bVarE.a, null, -1, -1, bVarE.d, bVarE.c, null, null, 0, this.c);
            this.j = formatP;
            this.e.a(formatP);
        }
        this.k = bVarE.e;
        this.i = (((long) bVarE.f) * 1000000) / ((long) this.j.w);
    }

    @Override // x3.m
    public void packetStarted(long j, int i) {
        this.l = j;
    }

    @Override // x3.m
    public void a(e5.r rVar) {
        while (rVar.a() > 0) {
            int i = this.f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(rVar.a(), this.k - this.g);
                        this.e.d(rVar, iMin);
                        int i2 = this.g + iMin;
                        this.g = i2;
                        int i3 = this.k;
                        if (i2 == i3) {
                            this.e.c(this.l, 1, i3, 0, null);
                            this.l += this.i;
                            this.f = 0;
                        }
                    }
                } else if (c(rVar, this.b.a, 128)) {
                    d();
                    this.b.L(0);
                    this.e.d(this.b, 128);
                    this.f = 2;
                }
            } else if (e(rVar)) {
                this.f = 1;
                byte[] bArr = this.b.a;
                bArr[0] = 11;
                bArr[1] = 119;
                this.g = 2;
            }
        }
    }

    @Override // x3.m
    public void b(o3.i iVar, h0.d dVar) {
        dVar.a();
        this.d = dVar.b();
        this.e = iVar.track(dVar.c(), 1);
    }

    public final boolean c(e5.r rVar, byte[] bArr, int i) {
        int iMin = Math.min(rVar.a(), i - this.g);
        rVar.h(bArr, this.g, iMin);
        int i2 = this.g + iMin;
        this.g = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    public final boolean e(e5.r rVar) {
        while (true) {
            boolean z = false;
            if (rVar.a() <= 0) {
                return false;
            }
            if (!this.h) {
                if (rVar.y() == 11) {
                    z = true;
                }
                this.h = z;
            } else {
                int iY = rVar.y();
                if (iY == 119) {
                    this.h = false;
                    return true;
                }
                if (iY == 11) {
                    z = true;
                }
                this.h = z;
            }
        }
    }
}
