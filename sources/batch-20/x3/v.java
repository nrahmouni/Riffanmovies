package x3;

import java.io.IOException;

/* JADX INFO: compiled from: PsBinarySearchSeeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class v extends o3.a {

    /* JADX INFO: compiled from: PsBinarySearchSeeker.java */
    public static final class b implements o3.a.f {
        public final e5.d0 a;
        public final e5.r b;

        public final o3.a.e b(e5.r rVar, long j, long j2) {
            int iC = -1;
            int iC2 = -1;
            long j3 = -9223372036854775807L;
            while (rVar.a() >= 4) {
                if (v.k(rVar.a, rVar.c()) != 442) {
                    rVar.M(1);
                } else {
                    rVar.M(4);
                    long jL = w.l(rVar);
                    if (jL != -9223372036854775807L) {
                        long jB = this.a.b(jL);
                        if (jB > j) {
                            return j3 == -9223372036854775807L ? o3.a.e.d(jB, j2) : o3.a.e.e(j2 + ((long) iC2));
                        }
                        if (100000 + jB > j) {
                            return o3.a.e.e(j2 + ((long) rVar.c()));
                        }
                        iC2 = rVar.c();
                        j3 = jB;
                    }
                    c(rVar);
                    iC = rVar.c();
                }
            }
            return j3 != -9223372036854775807L ? o3.a.e.f(j3, j2 + ((long) iC)) : o3.a.e.d;
        }

        public b(e5.d0 d0Var) {
            this.a = d0Var;
            this.b = new e5.r();
        }

        public void onSeekFinished() {
            this.b.I(e5.h0.f);
        }

        public static void c(e5.r rVar) {
            int iK;
            int iD = rVar.d();
            if (rVar.a() < 10) {
                rVar.L(iD);
                return;
            }
            rVar.M(9);
            int iY = rVar.y() & 7;
            if (rVar.a() < iY) {
                rVar.L(iD);
                return;
            }
            rVar.M(iY);
            if (rVar.a() < 4) {
                rVar.L(iD);
                return;
            }
            if (v.k(rVar.a, rVar.c()) == 443) {
                rVar.M(4);
                int iE = rVar.E();
                if (rVar.a() < iE) {
                    rVar.L(iD);
                    return;
                }
                rVar.M(iE);
            }
            while (rVar.a() >= 4 && (iK = v.k(rVar.a, rVar.c())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                rVar.M(4);
                if (rVar.a() < 2) {
                    rVar.L(iD);
                    return;
                }
                rVar.L(Math.min(rVar.d(), rVar.c() + rVar.E()));
            }
        }

        public o3.a.e a(o3.h hVar, long j) throws InterruptedException, IOException {
            long position = hVar.getPosition();
            int iMin = (int) Math.min(20000L, hVar.getLength() - position);
            this.b.H(iMin);
            hVar.peekFully(this.b.a, 0, iMin);
            return b(this.b, j, position);
        }
    }

    public v(e5.d0 d0Var, long j, long j2) {
        super(new o3.a.b(), new b(d0Var), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    public static int k(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
