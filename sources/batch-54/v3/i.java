package v3;

import com.google.android.exoplayer2.Format;
import e5.r;
import java.io.IOException;
import o3.s;
import o3.u;

/* JADX INFO: compiled from: StreamReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class i {
    public final e a = new e();
    public u b;
    public o3.i c;
    public g d;
    public long e;
    public long f;
    public long g;
    public int h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f90j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f91l;
    public boolean m;

    /* JADX INFO: compiled from: StreamReader.java */
    public static class b {
        public Format a;
        public g b;
    }

    /* JADX INFO: compiled from: StreamReader.java */
    public static final class c implements g {
        public c() {
        }

        public long a(o3.h hVar) {
            return -1L;
        }

        public void startSeek(long j4) {
        }

        public s createSeekMap() {
            return new s.b(-9223372036854775807L);
        }
    }

    public abstract long e(r rVar);

    public abstract boolean h(r rVar, long j4, b bVar) throws InterruptedException, IOException;

    public long b(long j4) {
        return (((long) this.i) * j4) / 1000000;
    }

    public void c(o3.i iVar, u uVar) {
        this.c = iVar;
        this.b = uVar;
        j(true);
    }

    public void d(long j4) {
        this.g = j4;
    }

    public final int f(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        int i = this.h;
        if (i == 0) {
            return g(hVar);
        }
        if (i != 1) {
            if (i == 2) {
                return i(hVar, rVar);
            }
            throw new IllegalStateException();
        }
        hVar.skipFully((int) this.f);
        this.h = 2;
        return 0;
    }

    public final int g(o3.h hVar) throws InterruptedException, IOException {
        boolean zH = true;
        while (zH) {
            if (!this.a.d(hVar)) {
                this.h = 3;
                return -1;
            }
            this.k = hVar.getPosition() - this.f;
            zH = h(this.a.c(), this.f, this.f90j);
            if (zH) {
                this.f = hVar.getPosition();
            }
        }
        Format format = this.f90j.a;
        this.i = format.w;
        if (!this.m) {
            this.b.a(format);
            this.m = true;
        }
        g gVar = this.f90j.b;
        if (gVar != null) {
            this.d = gVar;
        } else if (hVar.getLength() == -1) {
            this.d = new c();
        } else {
            f fVarB = this.a.b();
            this.d = new v3.a(this, this.f, hVar.getLength(), fVarB.h + fVarB.i, fVarB.c, (fVarB.b & 4) != 0);
        }
        this.f90j = null;
        this.h = 2;
        this.a.f();
        return 0;
    }

    public final int i(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        long jA = this.d.a(hVar);
        if (jA >= 0) {
            rVar.a = jA;
            return 1;
        }
        if (jA < -1) {
            d(-(jA + 2));
        }
        if (!this.f91l) {
            this.c.c(this.d.createSeekMap());
            this.f91l = true;
        }
        if (this.k <= 0 && !this.a.d(hVar)) {
            this.h = 3;
            return -1;
        }
        this.k = 0L;
        r rVarC = this.a.c();
        long jE = e(rVarC);
        if (jE >= 0) {
            long j4 = this.g;
            if (j4 + jE >= this.e) {
                long jA2 = a(j4);
                this.b.d(rVarC, rVarC.d());
                this.b.c(jA2, 1, rVarC.d(), 0, null);
                this.e = -1L;
            }
        }
        this.g += jE;
        return 0;
    }

    public void j(boolean z) {
        if (z) {
            this.f90j = new b();
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }

    public final void k(long j4, long j5) {
        this.a.e();
        if (j4 == 0) {
            j(!this.f91l);
        } else if (this.h != 0) {
            long jB = b(j5);
            this.e = jB;
            this.d.startSeek(jB);
            this.h = 2;
        }
    }

    public long a(long j4) {
        return (j4 * 1000000) / ((long) this.i);
    }
}
