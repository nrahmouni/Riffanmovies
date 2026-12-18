package o3;

import androidx.annotation.Nullable;
import e5.h0;
import java.io.IOException;

/* JADX INFO: compiled from: BinarySearchSeeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class a {
    public final C0013a a;
    public final f b;

    @Nullable
    public c c;
    public final int d;

    /* JADX INFO: renamed from: o3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static class C0013a implements s {
        public final d a;
        public final long b;
        public final long c;
        public final long d;
        public final long e;
        public final long f;
        public final long g;

        @Override // o3.s
        public boolean isSeekable() {
            return true;
        }

        public long f(long j4) {
            return this.a.timeUsToTargetTime(j4);
        }

        @Override // o3.s
        public long getDurationUs() {
            return this.b;
        }

        @Override // o3.s
        public s.a getSeekPoints(long j4) {
            return new s.a(new t(j4, c.h(this.a.timeUsToTargetTime(j4), this.c, this.d, this.e, this.f, this.g)));
        }

        public C0013a(d dVar, long j4, long j5, long j6, long j8, long j10, long j11) {
            this.a = dVar;
            this.b = j4;
            this.c = j5;
            this.d = j6;
            this.e = j8;
            this.f = j10;
            this.g = j11;
        }
    }

    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class b implements d {
        @Override // o3.a.d
        public long timeUsToTargetTime(long j4) {
            return j4;
        }
    }

    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static class c {
        public final long a;
        public final long b;
        public final long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;

        public static long h(long j4, long j5, long j6, long j8, long j10, long j11) {
            if (j8 + 1 >= j10 || j5 + 1 >= j6) {
                return j8;
            }
            long j12 = (long) ((j4 - j5) * ((j10 - j8) / (j6 - j5)));
            return h0.r(((j12 + j8) - j11) - (j12 / 20), j8, j10 - 1);
        }

        public final long i() {
            return this.g;
        }

        public final long j() {
            return this.f;
        }

        public final long k() {
            return this.h;
        }

        public final long l() {
            return this.a;
        }

        public final long m() {
            return this.b;
        }

        public final void n() {
            this.h = h(this.b, this.d, this.e, this.f, this.g, this.c);
        }

        public final void o(long j4, long j5) {
            this.e = j4;
            this.g = j5;
            n();
        }

        public final void p(long j4, long j5) {
            this.d = j4;
            this.f = j5;
            n();
        }

        public c(long j4, long j5, long j6, long j8, long j10, long j11, long j12) {
            this.a = j4;
            this.b = j5;
            this.d = j6;
            this.e = j8;
            this.f = j10;
            this.g = j11;
            this.c = j12;
            this.h = h(j5, j6, j8, j10, j11, j12);
        }
    }

    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface d {
        long timeUsToTargetTime(long j4);
    }

    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class e {
        public static final e d = new e(-3, -9223372036854775807L, -1L);
        public final int a;
        public final long b;
        public final long c;

        public static e d(long j4, long j5) {
            return new e(-1, j4, j5);
        }

        public static e e(long j4) {
            return new e(0, -9223372036854775807L, j4);
        }

        public static e f(long j4, long j5) {
            return new e(-2, j4, j5);
        }

        public e(int i, long j4, long j5) {
            this.a = i;
            this.b = j4;
            this.c = j5;
        }
    }

    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface f {
        e a(h hVar, long j4) throws InterruptedException, IOException;

        default void onSeekFinished() {
        }
    }

    public final void e(boolean z, long j4) {
        this.c = null;
        this.b.onSeekFinished();
        f(z, j4);
    }

    public void f(boolean z, long j4) {
    }

    public a(d dVar, f fVar, long j4, long j5, long j6, long j8, long j10, long j11, int i) {
        this.b = fVar;
        this.d = i;
        this.a = new C0013a(dVar, j4, j5, j6, j8, j10, j11);
    }

    public c a(long j4) {
        return new c(j4, this.a.f(j4), this.a.c, this.a.d, this.a.e, this.a.f, this.a.g);
    }

    public final s b() {
        return this.a;
    }

    public int c(h hVar, r rVar) throws InterruptedException, IOException {
        f fVar = (f) e5.a.e(this.b);
        while (true) {
            c cVar = (c) e5.a.e(this.c);
            long j4 = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j4 <= this.d) {
                e(false, j4);
                return g(hVar, j4, rVar);
            }
            if (!i(hVar, jK)) {
                return g(hVar, jK, rVar);
            }
            hVar.resetPeekPosition();
            e eVarA = fVar.a(hVar, cVar.m());
            int i = eVarA.a;
            if (i == -3) {
                e(false, jK);
                return g(hVar, jK, rVar);
            }
            if (i == -2) {
                cVar.p(eVarA.b, eVarA.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    e(true, eVarA.c);
                    i(hVar, eVarA.c);
                    return g(hVar, eVarA.c, rVar);
                }
                cVar.o(eVarA.b, eVarA.c);
            }
        }
    }

    public final boolean d() {
        return this.c != null;
    }

    public final void h(long j4) {
        c cVar = this.c;
        if (cVar == null || cVar.l() != j4) {
            this.c = a(j4);
        }
    }

    public final int g(h hVar, long j4, r rVar) {
        if (j4 == hVar.getPosition()) {
            return 0;
        }
        rVar.a = j4;
        return 1;
    }

    public final boolean i(h hVar, long j4) throws InterruptedException, IOException {
        long position = j4 - hVar.getPosition();
        if (position >= 0 && position <= 262144) {
            hVar.skipFully((int) position);
            return true;
        }
        return false;
    }
}
