package q3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import e5.h;
import e5.h0;
import e5.r;
import java.io.IOException;
import o3.g;
import o3.i;
import o3.k;
import o3.l;
import o3.m;
import o3.n;
import o3.s;
import o3.u;

/* JADX INFO: compiled from: FlacExtractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d implements g {
    public static final k o = new k() { // from class: q3.c
        public final g[] createExtractors() {
            return d.i();
        }
    };
    public final byte[] a;
    public final r b;
    public final boolean c;
    public final l.a d;
    public i e;
    public u f;
    public int g;

    @Nullable
    public Metadata h;
    public h i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f15j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16k;
    public b l;
    public int m;
    public long n;

    public d() {
        this(0);
    }

    public static /* synthetic */ g[] i() {
        return new g[]{new d()};
    }

    public boolean a(o3.h hVar) throws InterruptedException, IOException {
        m.c(hVar, false);
        return m.a(hVar);
    }

    public void release() {
    }

    public d(int i) {
        this.a = new byte[42];
        this.b = new r(new byte[32768], 0);
        this.c = (i & 1) != 0;
        this.d = new l.a();
        this.g = 0;
    }

    public int b(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        int i = this.g;
        if (i == 0) {
            l(hVar);
            return 0;
        }
        if (i == 1) {
            h(hVar);
            return 0;
        }
        if (i == 2) {
            n(hVar);
            return 0;
        }
        if (i == 3) {
            m(hVar);
            return 0;
        }
        if (i == 4) {
            f(hVar);
            return 0;
        }
        if (i == 5) {
            return k(hVar, rVar);
        }
        throw new IllegalStateException();
    }

    public void c(i iVar) {
        this.e = iVar;
        this.f = iVar.track(0, 1);
        iVar.endTracks();
    }

    public final long e(r rVar, boolean z) {
        boolean zD;
        e5.a.e(this.i);
        int iC = rVar.c();
        while (iC <= rVar.d() - 16) {
            rVar.L(iC);
            if (l.d(rVar, this.i, this.f16k, this.d)) {
                rVar.L(iC);
                return this.d.a;
            }
            iC++;
        }
        if (!z) {
            rVar.L(iC);
            return -1L;
        }
        while (iC <= rVar.d() - this.f15j) {
            rVar.L(iC);
            try {
                zD = l.d(rVar, this.i, this.f16k, this.d);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (rVar.c() <= rVar.d() ? zD : false) {
                rVar.L(iC);
                return this.d.a;
            }
            iC++;
        }
        rVar.L(rVar.d());
        return -1L;
    }

    public final s g(long j2, long j3) {
        e5.a.e(this.i);
        h hVar = this.i;
        if (hVar.k != null) {
            return new n(hVar, j2);
        }
        if (j3 == -1 || hVar.j <= 0) {
            return new s.b(hVar.h());
        }
        b bVar = new b(hVar, this.f16k, j2, j3);
        this.l = bVar;
        return bVar.b();
    }

    public final void h(o3.h hVar) throws InterruptedException, IOException {
        byte[] bArr = this.a;
        hVar.peekFully(bArr, 0, bArr.length);
        hVar.resetPeekPosition();
        this.g = 2;
    }

    public final void j() {
        ((u) h0.i(this.f)).c((this.n * 1000000) / ((long) ((h) h0.i(this.i)).e), 1, this.m, 0, null);
    }

    public final int k(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        boolean z;
        e5.a.e(this.f);
        e5.a.e(this.i);
        b bVar = this.l;
        if (bVar != null && bVar.d()) {
            return this.l.c(hVar, rVar);
        }
        if (this.n == -1) {
            this.n = l.i(hVar, this.i);
            return 0;
        }
        int iD = this.b.d();
        if (iD < 32768) {
            int i = hVar.read(this.b.a, iD, 32768 - iD);
            z = i == -1;
            if (!z) {
                this.b.K(iD + i);
            } else if (this.b.a() == 0) {
                j();
                return -1;
            }
        } else {
            z = false;
        }
        int iC = this.b.c();
        int i2 = this.m;
        int i3 = this.f15j;
        if (i2 < i3) {
            r rVar2 = this.b;
            rVar2.M(Math.min(i3 - i2, rVar2.a()));
        }
        long jE = e(this.b, z);
        int iC2 = this.b.c() - iC;
        this.b.L(iC);
        this.f.d(this.b, iC2);
        this.m += iC2;
        if (jE != -1) {
            j();
            this.m = 0;
            this.n = jE;
        }
        if (this.b.a() < 16) {
            r rVar3 = this.b;
            byte[] bArr = rVar3.a;
            int iC3 = rVar3.c();
            r rVar4 = this.b;
            System.arraycopy(bArr, iC3, rVar4.a, 0, rVar4.a());
            r rVar5 = this.b;
            rVar5.H(rVar5.a());
        }
        return 0;
    }

    public final void l(o3.h hVar) throws InterruptedException, IOException {
        this.h = m.d(hVar, !this.c);
        this.g = 1;
    }

    public final void m(o3.h hVar) throws InterruptedException, IOException {
        m.a aVar = new m.a(this.i);
        boolean zE = false;
        while (!zE) {
            zE = m.e(hVar, aVar);
            this.i = (h) h0.i(aVar.a);
        }
        e5.a.e(this.i);
        this.f15j = Math.max(this.i.c, 6);
        ((u) h0.i(this.f)).a(this.i.i(this.a, this.h));
        this.g = 4;
    }

    public void seek(long j2, long j3) {
        if (j2 == 0) {
            this.g = 0;
        } else {
            b bVar = this.l;
            if (bVar != null) {
                bVar.h(j3);
            }
        }
        this.n = j3 != 0 ? -1L : 0L;
        this.m = 0;
        this.b.G();
    }

    public final void f(o3.h hVar) throws InterruptedException, IOException {
        this.f16k = m.b(hVar);
        ((i) h0.i(this.e)).c(g(hVar.getPosition(), hVar.getLength()));
        this.g = 5;
    }

    public final void n(o3.h hVar) throws InterruptedException, IOException {
        m.j(hVar);
        this.g = 3;
    }
}
