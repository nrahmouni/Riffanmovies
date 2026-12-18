package x3;

import java.io.IOException;

/* JADX INFO: compiled from: TsBinarySearchSeeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class d0 extends o3.a {

    /* JADX INFO: compiled from: TsBinarySearchSeeker.java */
    public static final class a implements o3.a.f {
        public final e5.d0 a;
        public final e5.r b = new e5.r();
        public final int c;

        public final o3.a.e b(e5.r rVar, long j, long j2) {
            int iA;
            int iA2;
            int iD = rVar.d();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (rVar.a() >= 188 && (iA2 = (iA = i0.a(rVar.a, rVar.c(), iD)) + 188) <= iD) {
                long jB = i0.b(rVar, iA, this.c);
                if (jB != -9223372036854775807L) {
                    long jB2 = this.a.b(jB);
                    if (jB2 > j) {
                        return j5 == -9223372036854775807L ? o3.a.e.d(jB2, j2) : o3.a.e.e(j2 + j4);
                    }
                    if (100000 + jB2 > j) {
                        return o3.a.e.e(j2 + ((long) iA));
                    }
                    j4 = iA;
                    j5 = jB2;
                }
                rVar.L(iA2);
                j3 = iA2;
            }
            return j5 != -9223372036854775807L ? o3.a.e.f(j5, j2 + j3) : o3.a.e.d;
        }

        public void onSeekFinished() {
            this.b.I(e5.h0.f);
        }

        public a(int i, e5.d0 d0Var) {
            this.c = i;
            this.a = d0Var;
        }

        public o3.a.e a(o3.h hVar, long j) throws InterruptedException, IOException {
            long position = hVar.getPosition();
            int iMin = (int) Math.min(112800L, hVar.getLength() - position);
            this.b.H(iMin);
            hVar.peekFully(this.b.a, 0, iMin);
            return b(this.b, j, position);
        }
    }

    public d0(e5.d0 d0Var, long j, long j2, int i) {
        super(new o3.a.b(), new a(i, d0Var), j, 0L, j + 1, 0L, j2, 188L, 940);
    }
}
