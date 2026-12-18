package n4;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import e5.d0;
import e5.f0;
import e5.h0;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import o3.r;

/* JADX INFO: compiled from: HlsMediaChunk.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class h extends k4.l {
    public static final r H = new r();
    public static final AtomicInteger I = new AtomicInteger();
    public o3.g A;
    public boolean B;
    public n C;
    public int D;
    public boolean E;
    public volatile boolean F;
    public boolean G;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f18k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Uri f19l;

    @Nullable
    public final c5.f m;

    @Nullable
    public final c5.h n;

    @Nullable
    public final o3.g o;
    public final boolean p;
    public final boolean q;
    public final d0 r;
    public final boolean s;
    public final f t;

    @Nullable
    public final List<Format> u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public final DrmInitData f20v;
    public final d4.b w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final e5.r f21x;
    public final boolean y;
    public final boolean z;

    public h(f fVar, c5.f fVar2, c5.h hVar, Format format, boolean z, @Nullable c5.f fVar3, @Nullable c5.h hVar2, boolean z2, Uri uri, @Nullable List<Format> list, int i, @Nullable Object obj, long j, long j2, long j3, int i2, boolean z3, boolean z4, d0 d0Var, @Nullable DrmInitData drmInitData, @Nullable o3.g gVar, d4.b bVar, e5.r rVar, boolean z5) {
        super(fVar2, hVar, format, i, obj, j, j2, j3);
        this.y = z;
        this.f18k = i2;
        this.n = hVar2;
        this.m = fVar3;
        this.E = hVar2 != null;
        this.z = z2;
        this.f19l = uri;
        this.p = z4;
        this.r = d0Var;
        this.q = z3;
        this.t = fVar;
        this.u = list;
        this.f20v = drmInitData;
        this.o = gVar;
        this.w = bVar;
        this.f21x = rVar;
        this.s = z5;
        this.j = I.getAndIncrement();
    }

    public static h h(f fVar, c5.f fVar2, Format format, long j, com.google.android.exoplayer2.source.hls.playlist.c cVar, int i, Uri uri, @Nullable List<Format> list, int i2, @Nullable Object obj, boolean z, o oVar, @Nullable h hVar, @Nullable byte[] bArr, @Nullable byte[] bArr2) {
        c5.h hVar2;
        boolean z2;
        c5.f fVarG;
        d4.b bVar;
        e5.r rVar;
        o3.g gVar;
        boolean z3;
        com.google.android.exoplayer2.source.hls.playlist.c.a aVar = (com.google.android.exoplayer2.source.hls.playlist.c.a) cVar.o.get(i);
        c5.h hVar3 = new c5.h(f0.d(cVar.a, aVar.a), aVar.j, aVar.k, null);
        boolean z4 = bArr != null;
        c5.f fVarG2 = g(fVar2, bArr, z4 ? j((String) e5.a.e(aVar.i)) : null);
        com.google.android.exoplayer2.source.hls.playlist.c.a aVar2 = aVar.b;
        if (aVar2 != null) {
            boolean z5 = bArr2 != null;
            byte[] bArrJ = z5 ? j((String) e5.a.e(aVar2.i)) : null;
            c5.h hVar4 = new c5.h(f0.d(cVar.a, aVar2.a), aVar2.j, aVar2.k, null);
            z2 = z5;
            fVarG = g(fVar2, bArr2, bArrJ);
            hVar2 = hVar4;
        } else {
            hVar2 = null;
            z2 = false;
            fVarG = null;
        }
        long j2 = j + aVar.f;
        long j3 = j2 + aVar.c;
        int i3 = cVar.h + aVar.e;
        if (hVar != null) {
            d4.b bVar2 = hVar.w;
            e5.r rVar2 = hVar.f21x;
            boolean z7 = (uri.equals(hVar.f19l) && hVar.G) ? false : true;
            bVar = bVar2;
            rVar = rVar2;
            gVar = (hVar.B && hVar.f18k == i3 && !z7) ? hVar.A : null;
            z3 = z7;
        } else {
            bVar = new d4.b();
            rVar = new e5.r(10);
            gVar = null;
            z3 = false;
        }
        return new h(fVar, fVarG2, hVar3, format, z4, fVarG, hVar2, z2, uri, list, i2, obj, j2, j3, cVar.i + ((long) i), i3, aVar.l, z, oVar.a(i3), aVar.g, gVar, bVar, rVar, z3);
    }

    public void cancelLoad() {
        this.F = true;
    }

    public final void i(c5.f fVar, c5.h hVar, boolean z) throws InterruptedException, IOException {
        c5.h hVarE;
        boolean z2;
        int iB = 0;
        if (z) {
            z2 = this.D != 0;
            hVarE = hVar;
        } else {
            hVarE = hVar.e(this.D);
            z2 = false;
        }
        try {
            o3.d dVarO = o(fVar, hVarE);
            if (z2) {
                dVarO.skipFully(this.D);
            }
            while (iB == 0) {
                try {
                    if (this.F) {
                        break;
                    } else {
                        iB = this.A.b(dVarO, H);
                    }
                } catch (Throwable th) {
                    this.D = (int) (dVarO.getPosition() - hVar.e);
                    throw th;
                }
            }
            this.D = (int) (dVarO.getPosition() - hVar.e);
            h0.m(fVar);
        } catch (Throwable th2) {
            h0.m(fVar);
            throw th2;
        }
    }

    public static c5.f g(c5.f fVar, @Nullable byte[] bArr, @Nullable byte[] bArr2) {
        if (bArr == null) {
            return fVar;
        }
        e5.a.e(bArr2);
        return new a(fVar, bArr, bArr2);
    }

    public boolean f() {
        return this.G;
    }

    public void k(n nVar) {
        this.C = nVar;
        nVar.x(this.j, this.s);
    }

    public final void l() throws InterruptedException, IOException {
        if (!this.p) {
            this.r.j();
        } else if (this.r.c() == Long.MAX_VALUE) {
            this.r.h(((k4.d) this).f);
        }
        i(((k4.d) this).h, ((k4.d) this).a, this.y);
    }

    public void load() throws InterruptedException, IOException {
        o3.g gVar;
        e5.a.e(this.C);
        if (this.A == null && (gVar = this.o) != null) {
            this.A = gVar;
            this.B = true;
            this.E = false;
        }
        m();
        if (this.F) {
            return;
        }
        if (!this.q) {
            l();
        }
        this.G = true;
    }

    public final void m() throws InterruptedException, IOException {
        if (this.E) {
            e5.a.e(this.m);
            e5.a.e(this.n);
            i(this.m, this.n, this.z);
            this.D = 0;
            this.E = false;
        }
    }

    public final o3.d o(c5.f fVar, c5.h hVar) throws InterruptedException, IOException {
        o3.d dVar = new o3.d(fVar, hVar.e, fVar.b(hVar));
        if (this.A == null) {
            long jN = n(dVar);
            dVar.resetPeekPosition();
            f.a aVarA = this.t.a(this.o, hVar.a, ((k4.d) this).c, this.u, this.r, fVar.getResponseHeaders(), dVar);
            this.A = aVarA.a;
            this.B = aVarA.c;
            if (aVarA.b) {
                this.C.V(jN != -9223372036854775807L ? this.r.b(jN) : ((k4.d) this).f);
            } else {
                this.C.V(0L);
            }
            this.C.I();
            this.A.c(this.C);
        }
        this.C.S(this.f20v);
        return dVar;
    }

    public static byte[] j(String str) {
        int length;
        if (h0.B0(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        if (byteArray.length > 16) {
            length = byteArray.length - 16;
        } else {
            length = 0;
        }
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    public final long n(o3.h hVar) throws InterruptedException, IOException {
        hVar.resetPeekPosition();
        try {
            hVar.peekFully(this.f21x.a, 0, 10);
            this.f21x.H(10);
            if (this.f21x.B() != 4801587) {
                return -9223372036854775807L;
            }
            this.f21x.M(3);
            int iX = this.f21x.x();
            int i = iX + 10;
            if (i > this.f21x.b()) {
                e5.r rVar = this.f21x;
                byte[] bArr = rVar.a;
                rVar.H(i);
                System.arraycopy(bArr, 0, this.f21x.a, 0, 10);
            }
            hVar.peekFully(this.f21x.a, 10, iX);
            Metadata metadataD = this.w.d(this.f21x.a, iX);
            if (metadataD == null) {
                return -9223372036854775807L;
            }
            int iD = metadataD.d();
            for (int i2 = 0; i2 < iD; i2++) {
                Metadata.Entry entryC = metadataD.c(i2);
                if (entryC instanceof PrivFrame) {
                    PrivFrame privFrame = (PrivFrame) entryC;
                    if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.b)) {
                        System.arraycopy(privFrame.c, 0, this.f21x.a, 0, 8);
                        this.f21x.H(8);
                        return this.f21x.r() & 8589934591L;
                    }
                }
            }
            return -9223372036854775807L;
        } catch (EOFException unused) {
        }
    }
}
