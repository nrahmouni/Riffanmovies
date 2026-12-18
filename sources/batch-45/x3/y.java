package x3;

import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import java.io.IOException;

/* JADX INFO: compiled from: PsExtractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y implements o3.g {
    public static final o3.k l = new x();
    public final e5.d0 a;
    public final SparseArray<a> b;
    public final e5.r c;
    public final w d;
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public v i;
    public o3.i j;
    public boolean k;

    /* JADX INFO: compiled from: PsExtractor.java */
    public static final class a {
        public final m a;
        public final e5.d0 b;
        public final e5.q c = new e5.q(new byte[64]);
        public boolean d;
        public boolean e;
        public boolean f;
        public int g;
        public long h;

        public void d() {
            this.f = false;
            this.a.seek();
        }

        public void a(e5.r rVar) throws ParserException {
            rVar.h(this.c.a, 0, 3);
            this.c.o(0);
            b();
            rVar.h(this.c.a, 0, this.g);
            this.c.o(0);
            c();
            this.a.packetStarted(this.h, 4);
            this.a.a(rVar);
            this.a.packetFinished();
        }

        public final void b() {
            this.c.q(8);
            this.d = this.c.g();
            this.e = this.c.g();
            this.c.q(6);
            this.g = this.c.h(8);
        }

        public final void c() {
            this.h = 0L;
            if (this.d) {
                this.c.q(4);
                long jH = ((long) this.c.h(3)) << 30;
                this.c.q(1);
                long jH2 = jH | ((long) (this.c.h(15) << 15));
                this.c.q(1);
                long jH3 = jH2 | ((long) this.c.h(15));
                this.c.q(1);
                if (!this.f && this.e) {
                    this.c.q(4);
                    long jH4 = ((long) this.c.h(3)) << 30;
                    this.c.q(1);
                    long jH5 = jH4 | ((long) (this.c.h(15) << 15));
                    this.c.q(1);
                    long jH6 = jH5 | ((long) this.c.h(15));
                    this.c.q(1);
                    this.b.b(jH6);
                    this.f = true;
                }
                this.h = this.b.b(jH3);
            }
        }

        public a(m mVar, e5.d0 d0Var) {
            this.a = mVar;
            this.b = d0Var;
        }
    }

    public y() {
        this(new e5.d0(0L));
    }

    public static /* synthetic */ o3.g[] e() {
        return new o3.g[]{new y()};
    }

    public void release() {
    }

    public y(e5.d0 d0Var) {
        this.a = d0Var;
        this.c = new e5.r(4096);
        this.b = new SparseArray<>();
        this.d = new w();
    }

    public boolean a(o3.h hVar) throws InterruptedException, IOException {
        byte[] bArr = new byte[14];
        hVar.peekFully(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        hVar.advancePeekPosition(bArr[13] & 7);
        hVar.peekFully(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    public void c(o3.i iVar) {
        this.j = iVar;
    }

    public final void f(long j) {
        if (this.k) {
            return;
        }
        this.k = true;
        if (this.d.c() == -9223372036854775807L) {
            this.j.c(new o3.s.b(this.d.c()));
            return;
        }
        v vVar = new v(this.d.d(), this.d.c(), j);
        this.i = vVar;
        this.j.c(vVar.b());
    }

    public void seek(long j, long j2) {
        if ((this.a.e() == -9223372036854775807L) || (this.a.c() != 0 && this.a.c() != j2)) {
            this.a.g();
            this.a.h(j2);
        }
        v vVar = this.i;
        if (vVar != null) {
            vVar.h(j2);
        }
        for (int i = 0; i < this.b.size(); i++) {
            this.b.valueAt(i).d();
        }
    }

    public int b(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        boolean z;
        long peekPosition;
        long j;
        long length = hVar.getLength();
        if (length != -1) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.d.e()) {
            return this.d.g(hVar, rVar);
        }
        f(length);
        v vVar = this.i;
        if (vVar != null && vVar.d()) {
            return this.i.c(hVar, rVar);
        }
        hVar.resetPeekPosition();
        if (length != -1) {
            peekPosition = length - hVar.getPeekPosition();
        } else {
            peekPosition = -1;
        }
        if ((peekPosition != -1 && peekPosition < 4) || !hVar.peekFully(this.c.a, 0, 4, true)) {
            return -1;
        }
        this.c.L(0);
        int iJ = this.c.j();
        if (iJ == 441) {
            return -1;
        }
        if (iJ == 442) {
            hVar.peekFully(this.c.a, 0, 10);
            this.c.L(9);
            hVar.skipFully((this.c.y() & 7) + 14);
            return 0;
        }
        if (iJ == 443) {
            hVar.peekFully(this.c.a, 0, 2);
            this.c.L(0);
            hVar.skipFully(this.c.E() + 6);
            return 0;
        }
        if (((iJ & (-256)) >> 8) != 1) {
            hVar.skipFully(1);
            return 0;
        }
        int i = iJ & 255;
        a aVar = this.b.get(i);
        if (!this.e) {
            if (aVar == null) {
                m nVar = null;
                if (i == 189) {
                    nVar = new c();
                    this.f = true;
                    this.h = hVar.getPosition();
                } else if ((i & 224) == 192) {
                    nVar = new s();
                    this.f = true;
                    this.h = hVar.getPosition();
                } else if ((i & 240) == 224) {
                    nVar = new n();
                    this.g = true;
                    this.h = hVar.getPosition();
                }
                if (nVar != null) {
                    nVar.b(this.j, new h0.d(i, 256));
                    aVar = new a(nVar, this.a);
                    this.b.put(i, aVar);
                }
            }
            if (this.f && this.g) {
                j = this.h + 8192;
            } else {
                j = 1048576;
            }
            if (hVar.getPosition() > j) {
                this.e = true;
                this.j.endTracks();
            }
        }
        hVar.peekFully(this.c.a, 0, 2);
        this.c.L(0);
        int iE = this.c.E() + 6;
        if (aVar == null) {
            hVar.skipFully(iE);
        } else {
            this.c.H(iE);
            hVar.readFully(this.c.a, 0, iE);
            this.c.L(6);
            aVar.a(this.c);
            e5.r rVar2 = this.c;
            rVar2.K(rVar2.b());
        }
        return 0;
    }
}
