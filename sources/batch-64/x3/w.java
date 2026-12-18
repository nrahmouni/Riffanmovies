package x3;

import java.io.IOException;

/* JADX INFO: compiled from: PsDurationReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class w {
    public boolean c;
    public boolean d;
    public boolean e;
    public final e5.d0 a = new e5.d0(0L);
    public long f = -9223372036854775807L;
    public long g = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public final e5.r b = new e5.r();

    public static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    public static long m(byte[] bArr) {
        byte b = bArr[0];
        long j = (((((long) b) & 56) >> 3) << 30) | ((((long) b) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b2 = bArr[2];
        return j | (((((long) b2) & 248) >> 3) << 15) | ((((long) b2) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public final int b(o3.h hVar) {
        this.b.I(e5.h0.f);
        this.c = true;
        hVar.resetPeekPosition();
        return 0;
    }

    public long c() {
        return this.h;
    }

    public e5.d0 d() {
        return this.a;
    }

    public boolean e() {
        return this.c;
    }

    public final int f(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public int g(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        if (!this.e) {
            return j(hVar, rVar);
        }
        if (this.g == -9223372036854775807L) {
            return b(hVar);
        }
        if (!this.d) {
            return h(hVar, rVar);
        }
        long j = this.f;
        if (j == -9223372036854775807L) {
            return b(hVar);
        }
        this.h = this.a.b(this.g) - this.a.b(j);
        return b(hVar);
    }

    public static long l(e5.r rVar) {
        int iC = rVar.c();
        if (rVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        rVar.h(bArr, 0, 9);
        rVar.L(iC);
        if (!a(bArr)) {
            return -9223372036854775807L;
        }
        return m(bArr);
    }

    public final int h(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        int iMin = (int) Math.min(20000L, hVar.getLength());
        long j = 0;
        if (hVar.getPosition() != j) {
            rVar.a = j;
            return 1;
        }
        this.b.H(iMin);
        hVar.resetPeekPosition();
        hVar.peekFully(this.b.a, 0, iMin);
        this.f = i(this.b);
        this.d = true;
        return 0;
    }

    public final long i(e5.r rVar) {
        int iD = rVar.d();
        for (int iC = rVar.c(); iC < iD - 3; iC++) {
            if (f(rVar.a, iC) == 442) {
                rVar.L(iC + 4);
                long jL = l(rVar);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public final int j(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        long length = hVar.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j = length - ((long) iMin);
        if (hVar.getPosition() != j) {
            rVar.a = j;
            return 1;
        }
        this.b.H(iMin);
        hVar.resetPeekPosition();
        hVar.peekFully(this.b.a, 0, iMin);
        this.g = k(this.b);
        this.e = true;
        return 0;
    }

    public final long k(e5.r rVar) {
        int iC = rVar.c();
        for (int iD = rVar.d() - 4; iD >= iC; iD--) {
            if (f(rVar.a, iD) == 442) {
                rVar.L(iD + 4);
                long jL = l(rVar);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }
}
