package x3;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: MpegAudioReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class s implements m {
    public final e5.r a;
    public final o3.q b;
    public final String c;
    public String d;
    public o3.u e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public long j;
    public int k;
    public long l;

    public s() {
        this(null);
    }

    @Override // x3.m
    public void packetFinished() {
    }

    @Override // x3.m
    public void seek() {
        this.f = 0;
        this.g = 0;
        this.i = false;
    }

    public s(String str) {
        this.f = 0;
        e5.r rVar = new e5.r(4);
        this.a = rVar;
        rVar.a[0] = -1;
        this.b = new o3.q();
        this.c = str;
    }

    public final void c(e5.r rVar) {
        byte[] bArr = rVar.a;
        int iD = rVar.d();
        for (int iC = rVar.c(); iC < iD; iC++) {
            byte b = bArr[iC];
            boolean z = (b & 255) == 255;
            boolean z2 = this.i && (b & 224) == 224;
            this.i = z;
            if (z2) {
                rVar.L(iC + 1);
                this.i = false;
                this.a.a[1] = bArr[iC];
                this.g = 2;
                this.f = 1;
                return;
            }
        }
        rVar.L(iD);
    }

    public final void e(e5.r rVar) {
        int iMin = Math.min(rVar.a(), 4 - this.g);
        rVar.h(this.a.a, this.g, iMin);
        int i = this.g + iMin;
        this.g = i;
        if (i < 4) {
            return;
        }
        this.a.L(0);
        if (!o3.q.e(this.a.j(), this.b)) {
            this.g = 0;
            this.f = 1;
            return;
        }
        o3.q qVar = this.b;
        this.k = qVar.c;
        if (!this.h) {
            long j = ((long) qVar.g) * 1000000;
            int i2 = qVar.d;
            this.j = j / ((long) i2);
            this.e.a(Format.p(this.d, qVar.b, null, -1, 4096, qVar.e, i2, null, null, 0, this.c));
            this.h = true;
        }
        this.a.L(0);
        this.e.d(this.a, 4);
        this.f = 2;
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
                        d(rVar);
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    e(rVar);
                }
            } else {
                c(rVar);
            }
        }
    }

    @Override // x3.m
    public void b(o3.i iVar, h0.d dVar) {
        dVar.a();
        this.d = dVar.b();
        this.e = iVar.track(dVar.c(), 1);
    }

    public final void d(e5.r rVar) {
        int iMin = Math.min(rVar.a(), this.k - this.g);
        this.e.d(rVar, iMin);
        int i = this.g + iMin;
        this.g = i;
        int i2 = this.k;
        if (i < i2) {
            return;
        }
        this.e.c(this.l, 1, i2, 0, null);
        this.l += this.j;
        this.g = 0;
        this.f = 0;
    }
}
