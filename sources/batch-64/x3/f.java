package x3;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: Ac4Reader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f implements m {
    public final e5.q a;
    public final e5.r b;
    public final String c;
    public String d;
    public o3.u e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public long j;
    public Format k;
    public int l;
    public long m;

    public f() {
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
        this.i = false;
    }

    public f(String str) {
        e5.q qVar = new e5.q(new byte[16]);
        this.a = qVar;
        this.b = new e5.r(qVar.a);
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.i = false;
        this.c = str;
    }

    public final void d() {
        this.a.o(0);
        l3.b.b bVarD = l3.b.d(this.a);
        Format format = this.k;
        if (format == null || bVarD.c != format.v || bVarD.b != format.w || !"audio/ac4".equals(format.i)) {
            Format formatP = Format.p(this.d, "audio/ac4", null, -1, -1, bVarD.c, bVarD.b, null, null, 0, this.c);
            this.k = formatP;
            this.e.a(formatP);
        }
        this.l = bVarD.d;
        this.j = (((long) bVarD.e) * 1000000) / ((long) this.k.w);
    }

    @Override // x3.m
    public void packetStarted(long j, int i) {
        this.m = j;
    }

    @Override // x3.m
    public void a(e5.r rVar) {
        int i;
        while (rVar.a() > 0) {
            int i2 = this.f;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        int iMin = Math.min(rVar.a(), this.l - this.g);
                        this.e.d(rVar, iMin);
                        int i3 = this.g + iMin;
                        this.g = i3;
                        int i4 = this.l;
                        if (i3 == i4) {
                            this.e.c(this.m, 1, i4, 0, null);
                            this.m += this.j;
                            this.f = 0;
                        }
                    }
                } else if (c(rVar, this.b.a, 16)) {
                    d();
                    this.b.L(0);
                    this.e.d(this.b, 16);
                    this.f = 2;
                }
            } else if (e(rVar)) {
                this.f = 1;
                byte[] bArr = this.b.a;
                bArr[0] = -84;
                if (this.i) {
                    i = 65;
                } else {
                    i = 64;
                }
                bArr[1] = (byte) i;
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
        boolean z;
        while (true) {
            boolean z2 = false;
            if (rVar.a() <= 0) {
                return false;
            }
            if (!this.h) {
                if (rVar.y() == 172) {
                    z2 = true;
                }
                this.h = z2;
            } else {
                int iY = rVar.y();
                if (iY == 172) {
                    z = true;
                } else {
                    z = false;
                }
                this.h = z;
                if (iY == 64 || iY == 65) {
                    if (iY == 65) {
                        z2 = true;
                    }
                    this.i = z2;
                    return true;
                }
            }
        }
    }
}
