package x3;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: DtsReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class k implements m {
    public final String b;
    public String c;
    public o3.u d;
    public int f;
    public int g;
    public long h;
    public Format i;
    public int j;
    public long k;
    public final e5.r a = new e5.r(new byte[18]);
    public int e = 0;

    @Override // x3.m
    public void packetFinished() {
    }

    @Override // x3.m
    public void seek() {
        this.e = 0;
        this.f = 0;
        this.g = 0;
    }

    public final void d() {
        byte[] bArr = this.a.a;
        if (this.i == null) {
            Format formatG = l3.o.g(bArr, this.c, this.b, null);
            this.i = formatG;
            this.d.a(formatG);
        }
        this.j = l3.o.a(bArr);
        this.h = (int) ((((long) l3.o.f(bArr)) * 1000000) / ((long) this.i.w));
    }

    @Override // x3.m
    public void packetStarted(long j, int i) {
        this.k = j;
    }

    public k(String str) {
        this.b = str;
    }

    @Override // x3.m
    public void a(e5.r rVar) {
        while (rVar.a() > 0) {
            int i = this.e;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(rVar.a(), this.j - this.f);
                        this.d.d(rVar, iMin);
                        int i2 = this.f + iMin;
                        this.f = i2;
                        int i3 = this.j;
                        if (i2 == i3) {
                            this.d.c(this.k, 1, i3, 0, null);
                            this.k += this.h;
                            this.e = 0;
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (c(rVar, this.a.a, 18)) {
                    d();
                    this.a.L(0);
                    this.d.d(this.a, 18);
                    this.e = 2;
                }
            } else if (e(rVar)) {
                this.e = 1;
            }
        }
    }

    @Override // x3.m
    public void b(o3.i iVar, h0.d dVar) {
        dVar.a();
        this.c = dVar.b();
        this.d = iVar.track(dVar.c(), 1);
    }

    public final boolean c(e5.r rVar, byte[] bArr, int i) {
        int iMin = Math.min(rVar.a(), i - this.f);
        rVar.h(bArr, this.f, iMin);
        int i2 = this.f + iMin;
        this.f = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    public final boolean e(e5.r rVar) {
        while (rVar.a() > 0) {
            int i = this.g << 8;
            this.g = i;
            int iY = i | rVar.y();
            this.g = iY;
            if (l3.o.d(iY)) {
                byte[] bArr = this.a.a;
                int i2 = this.g;
                bArr[0] = (byte) ((i2 >> 24) & 255);
                bArr[1] = (byte) ((i2 >> 16) & 255);
                bArr[2] = (byte) ((i2 >> 8) & 255);
                bArr[3] = (byte) (i2 & 255);
                this.f = 4;
                this.g = 0;
                return true;
            }
        }
        return false;
    }
}
