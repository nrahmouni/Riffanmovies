package r3;

import e5.r;
import java.io.IOException;
import o3.g;
import o3.h;
import o3.i;
import o3.k;
import o3.s;

/* JADX INFO: compiled from: FlvExtractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class b implements g {
    public static final k q = new k() { // from class: r3.a
        public final g[] createExtractors() {
            return b.g();
        }
    };
    public i f;
    public boolean h;
    public long i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f48j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f49l;
    public long m;
    public boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.flv.a f50o;
    public com.google.android.exoplayer2.extractor.flv.b p;
    public final r a = new r(4);
    public final r b = new r(9);
    public final r c = new r(11);
    public final r d = new r();
    public final c e = new c();
    public int g = 1;

    public static /* synthetic */ g[] g() {
        return new g[]{new b()};
    }

    public void release() {
    }

    public void seek(long j2, long j4) {
        this.g = 1;
        this.h = false;
        this.f48j = 0;
    }

    public boolean a(h hVar) throws InterruptedException, IOException {
        hVar.peekFully(this.a.a, 0, 3);
        this.a.L(0);
        if (this.a.B() != 4607062) {
            return false;
        }
        hVar.peekFully(this.a.a, 0, 2);
        this.a.L(0);
        if ((this.a.E() & 250) != 0) {
            return false;
        }
        hVar.peekFully(this.a.a, 0, 4);
        this.a.L(0);
        int iJ = this.a.j();
        hVar.resetPeekPosition();
        hVar.advancePeekPosition(iJ);
        hVar.peekFully(this.a.a, 0, 4);
        this.a.L(0);
        return this.a.j() == 0;
    }

    public int b(h hVar, o3.r rVar) throws InterruptedException, IOException {
        while (true) {
            int i = this.g;
            if (i != 1) {
                if (i == 2) {
                    l(hVar);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    if (j(hVar)) {
                        return 0;
                    }
                } else if (!k(hVar)) {
                    return -1;
                }
            } else if (!i(hVar)) {
                return -1;
            }
        }
    }

    public void c(i iVar) {
        this.f = iVar;
    }

    public final void e() {
        if (this.n) {
            return;
        }
        this.f.c(new s.b(-9223372036854775807L));
        this.n = true;
    }

    public final long f() {
        if (this.h) {
            return this.i + this.m;
        }
        if (this.e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.m;
    }

    public final r h(h hVar) throws InterruptedException, IOException {
        if (this.f49l > this.d.b()) {
            r rVar = this.d;
            rVar.J(new byte[Math.max(rVar.b() * 2, this.f49l)], 0);
        } else {
            this.d.L(0);
        }
        this.d.K(this.f49l);
        hVar.readFully(this.d.a, 0, this.f49l);
        return this.d;
    }

    public final boolean i(h hVar) throws InterruptedException, IOException {
        if (!hVar.readFully(this.b.a, 0, 9, true)) {
            return false;
        }
        this.b.L(0);
        this.b.M(4);
        int iY = this.b.y();
        boolean z = (iY & 4) != 0;
        boolean z2 = (iY & 1) != 0;
        if (z && this.f50o == null) {
            this.f50o = new com.google.android.exoplayer2.extractor.flv.a(this.f.track(8, 1));
        }
        if (z2 && this.p == null) {
            this.p = new com.google.android.exoplayer2.extractor.flv.b(this.f.track(9, 2));
        }
        this.f.endTracks();
        this.f48j = (this.b.j() - 9) + 4;
        this.g = 2;
        return true;
    }

    public final boolean k(h hVar) throws InterruptedException, IOException {
        if (!hVar.readFully(this.c.a, 0, 11, true)) {
            return false;
        }
        this.c.L(0);
        this.k = this.c.y();
        this.f49l = this.c.B();
        this.m = this.c.B();
        this.m = (((long) (this.c.y() << 24)) | this.m) * 1000;
        this.c.M(3);
        this.g = 4;
        return true;
    }

    public final void l(h hVar) throws InterruptedException, IOException {
        hVar.skipFully(this.f48j);
        this.f48j = 0;
        this.g = 3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007b */
    /* JADX WARN: Code duplicated, block: B:27:0x007f */
    public final boolean j(h hVar) throws InterruptedException, IOException {
        boolean z;
        long j2;
        long jF = f();
        int i = this.k;
        boolean zA = false;
        if (i == 8 && this.f50o != null) {
            e();
            zA = this.f50o.a(h(hVar), jF);
        } else if (i == 9 && this.p != null) {
            e();
            zA = this.p.a(h(hVar), jF);
        } else {
            if (i == 18 && !this.n) {
                zA = this.e.a(h(hVar), jF);
                long jD = this.e.d();
                if (jD != -9223372036854775807L) {
                    this.f.c(new s.b(jD));
                    this.n = true;
                }
            } else {
                hVar.skipFully(this.f49l);
                z = false;
            }
            if (!this.h && zA) {
                this.h = true;
                if (this.e.d() == -9223372036854775807L) {
                    j2 = -this.m;
                } else {
                    j2 = 0;
                }
                this.i = j2;
            }
            this.f48j = 4;
            this.g = 2;
            return z;
        }
        z = true;
        if (!this.h) {
            this.h = true;
            if (this.e.d() == -9223372036854775807L) {
                j2 = -this.m;
            } else {
                j2 = 0;
            }
            this.i = j2;
        }
        this.f48j = 4;
        this.g = 2;
        return z;
    }
}
