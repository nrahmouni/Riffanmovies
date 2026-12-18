package x3;

import java.io.IOException;

/* JADX INFO: compiled from: TsDurationReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class e0 {
    public boolean c;
    public boolean d;
    public boolean e;
    public final e5.d0 a = new e5.d0(0L);
    public long f = -9223372036854775807L;
    public long g = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public final e5.r b = new e5.r();

    public final int a(o3.h hVar) {
        this.b.I(e5.h0.f);
        this.c = true;
        hVar.resetPeekPosition();
        return 0;
    }

    public long b() {
        return this.h;
    }

    public e5.d0 c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public int e(o3.h hVar, o3.r rVar, int i) throws InterruptedException, IOException {
        if (i <= 0) {
            return a(hVar);
        }
        if (!this.e) {
            return h(hVar, rVar, i);
        }
        if (this.g == -9223372036854775807L) {
            return a(hVar);
        }
        if (!this.d) {
            return f(hVar, rVar, i);
        }
        long j = this.f;
        if (j == -9223372036854775807L) {
            return a(hVar);
        }
        this.h = this.a.b(this.g) - this.a.b(j);
        return a(hVar);
    }

    public final int f(o3.h hVar, o3.r rVar, int i) throws InterruptedException, IOException {
        int iMin = (int) Math.min(112800L, hVar.getLength());
        long j = 0;
        if (hVar.getPosition() != j) {
            rVar.a = j;
            return 1;
        }
        this.b.H(iMin);
        hVar.resetPeekPosition();
        hVar.peekFully(this.b.a, 0, iMin);
        this.f = g(this.b, i);
        this.d = true;
        return 0;
    }

    public final long g(e5.r rVar, int i) {
        int iD = rVar.d();
        for (int iC = rVar.c(); iC < iD; iC++) {
            if (rVar.a[iC] == 71) {
                long jB = i0.b(rVar, iC, i);
                if (jB != -9223372036854775807L) {
                    return jB;
                }
            }
        }
        return -9223372036854775807L;
    }

    public final int h(o3.h hVar, o3.r rVar, int i) throws InterruptedException, IOException {
        long length = hVar.getLength();
        int iMin = (int) Math.min(112800L, length);
        long j = length - ((long) iMin);
        if (hVar.getPosition() != j) {
            rVar.a = j;
            return 1;
        }
        this.b.H(iMin);
        hVar.resetPeekPosition();
        hVar.peekFully(this.b.a, 0, iMin);
        this.g = i(this.b, i);
        this.e = true;
        return 0;
    }

    public final long i(e5.r rVar, int i) {
        int iC = rVar.c();
        int iD = rVar.d();
        while (true) {
            iD--;
            if (iD < iC) {
                return -9223372036854775807L;
            }
            if (rVar.a[iD] == 71) {
                long jB = i0.b(rVar, iD, i);
                if (jB != -9223372036854775807L) {
                    return jB;
                }
            }
        }
    }
}
