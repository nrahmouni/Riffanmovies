package t3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import e5.r;
import java.io.EOFException;
import java.io.IOException;
import o3.i;
import o3.k;
import o3.o;
import o3.p;
import o3.q;
import o3.u;

/* JADX INFO: compiled from: Mp3Extractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class e implements o3.g {
    public static final k q = new k() { // from class: t3.c
        public final o3.g[] createExtractors() {
            return e.j();
        }
    };
    public static final d4.b.a r = new d4.b.a() { // from class: t3.d
        public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
            return e.k(i, i2, i3, i4, i5);
        }
    };
    public final int a;
    public final long b;
    public final r c;
    public final q d;
    public final o e;
    public final p f;
    public i g;
    public u h;
    public int i;
    public Metadata j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public f f53k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f54l;
    public long m;
    public long n;
    public long o;
    public int p;

    public e() {
        this(0);
    }

    public static boolean i(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    public static /* synthetic */ o3.g[] j() {
        return new o3.g[]{new e()};
    }

    public static /* synthetic */ boolean k(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    public boolean a(o3.h hVar) throws InterruptedException, IOException {
        return p(hVar, true);
    }

    public void f() {
        this.f54l = true;
    }

    public void release() {
    }

    public void seek(long j, long j2) {
        this.i = 0;
        this.m = -9223372036854775807L;
        this.n = 0L;
        this.p = 0;
    }

    public e(int i) {
        this(i, -9223372036854775807L);
    }

    @Nullable
    public static b l(Metadata metadata, long j) {
        if (metadata == null) {
            return null;
        }
        int iD = metadata.d();
        for (int i = 0; i < iD; i++) {
            Metadata.Entry entryC = metadata.c(i);
            if (entryC instanceof MlltFrame) {
                return b.a(j, (MlltFrame) entryC);
            }
        }
        return null;
    }

    public int b(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        if (this.i == 0) {
            try {
                p(hVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f53k == null) {
            f fVarM = m(hVar);
            b bVarL = l(this.j, hVar.getPosition());
            if (this.f54l) {
                this.f53k = new f.a();
            } else {
                if (bVarL != null) {
                    this.f53k = bVarL;
                } else if (fVarM != null) {
                    this.f53k = fVarM;
                }
                f fVar = this.f53k;
                if (fVar == null || (!fVar.isSeekable() && (this.a & 1) != 0)) {
                    this.f53k = g(hVar);
                }
            }
            this.g.c(this.f53k);
            u uVar = this.h;
            q qVar = this.d;
            String str = qVar.b;
            int i = qVar.e;
            int i2 = qVar.d;
            o oVar = this.e;
            uVar.a(Format.n(null, str, null, -1, 4096, i, i2, -1, oVar.a, oVar.b, null, null, 0, null, (this.a & 2) != 0 ? null : this.j));
            this.o = hVar.getPosition();
        } else if (this.o != 0) {
            long position = hVar.getPosition();
            long j = this.o;
            if (position < j) {
                hVar.skipFully((int) (j - position));
            }
        }
        return o(hVar);
    }

    public void c(i iVar) {
        this.g = iVar;
        this.h = iVar.track(0, 1);
        this.g.endTracks();
    }

    public final f g(o3.h hVar) throws InterruptedException, IOException {
        hVar.peekFully(this.c.a, 0, 4);
        this.c.L(0);
        q.e(this.c.j(), this.d);
        return new a(hVar.getLength(), hVar.getPosition(), this.d);
    }

    public final f m(o3.h hVar) throws InterruptedException, IOException {
        r rVar = new r(this.d.c);
        hVar.peekFully(rVar.a, 0, this.d.c);
        q qVar = this.d;
        int i = 21;
        if ((qVar.a & 1) != 0) {
            if (qVar.e != 1) {
                i = 36;
            }
        } else if (qVar.e == 1) {
            i = 13;
        }
        int i2 = i;
        int iH = h(rVar, i2);
        if (iH != 1483304551 && iH != 1231971951) {
            if (iH != 1447187017) {
                hVar.resetPeekPosition();
                return null;
            }
            g gVarA = g.a(hVar.getLength(), hVar.getPosition(), this.d, rVar);
            hVar.skipFully(this.d.c);
            return gVarA;
        }
        h hVarA = h.a(hVar.getLength(), hVar.getPosition(), this.d, rVar);
        if (hVarA != null && !this.e.a()) {
            hVar.resetPeekPosition();
            hVar.advancePeekPosition(i2 + 141);
            hVar.peekFully(this.c.a, 0, 3);
            this.c.L(0);
            this.e.d(this.c.B());
        }
        hVar.skipFully(this.d.c);
        return (hVarA == null || hVarA.isSeekable() || iH != 1231971951) ? hVarA : g(hVar);
    }

    public final boolean n(o3.h hVar) throws InterruptedException, IOException {
        f fVar = this.f53k;
        if (fVar != null) {
            long dataEndPosition = fVar.getDataEndPosition();
            if (dataEndPosition != -1 && hVar.getPeekPosition() > dataEndPosition - 4) {
                return true;
            }
        }
        try {
            return !hVar.peekFully(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final int o(o3.h hVar) throws InterruptedException, IOException {
        if (this.p == 0) {
            hVar.resetPeekPosition();
            if (n(hVar)) {
                return -1;
            }
            this.c.L(0);
            int iJ = this.c.j();
            if (!i(iJ, this.i) || q.b(iJ) == -1) {
                hVar.skipFully(1);
                this.i = 0;
                return 0;
            }
            q.e(iJ, this.d);
            if (this.m == -9223372036854775807L) {
                this.m = this.f53k.getTimeUs(hVar.getPosition());
                if (this.b != -9223372036854775807L) {
                    this.m += this.b - this.f53k.getTimeUs(0L);
                }
            }
            this.p = this.d.c;
        }
        int iB = this.h.b(hVar, this.p, true);
        if (iB == -1) {
            return -1;
        }
        int i = this.p - iB;
        this.p = i;
        if (i > 0) {
            return 0;
        }
        long j = this.m;
        long j2 = this.n * 1000000;
        q qVar = this.d;
        this.h.c(j + (j2 / ((long) qVar.d)), 1, qVar.c, 0, null);
        this.n += (long) this.d.g;
        this.p = 0;
        return 0;
    }

    public final boolean p(o3.h hVar, boolean z) throws InterruptedException, IOException {
        int peekPosition;
        int iB;
        int i = z ? 16384 : 131072;
        hVar.resetPeekPosition();
        int i2 = 0;
        if (hVar.getPosition() == 0) {
            Metadata metadataA = this.f.a(hVar, (this.a & 2) == 0 ? null : r);
            this.j = metadataA;
            if (metadataA != null) {
                this.e.c(metadataA);
            }
            peekPosition = (int) hVar.getPeekPosition();
            if (!z) {
                hVar.skipFully(peekPosition);
            }
        } else {
            peekPosition = 0;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (n(hVar)) {
                if (i3 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.c.L(0);
            int iJ = this.c.j();
            if ((i2 == 0 || i(iJ, i2)) && (iB = q.b(iJ)) != -1) {
                i3++;
                if (i3 != 1) {
                    if (i3 == 4) {
                        break;
                    }
                } else {
                    q.e(iJ, this.d);
                    i2 = iJ;
                }
                hVar.advancePeekPosition(iB - 4);
            } else {
                int i5 = i4 + 1;
                if (i4 == i) {
                    if (z) {
                        return false;
                    }
                    throw new ParserException("Searched too many bytes.");
                }
                if (z) {
                    hVar.resetPeekPosition();
                    hVar.advancePeekPosition(peekPosition + i5);
                } else {
                    hVar.skipFully(1);
                }
                i3 = 0;
                i4 = i5;
                i2 = 0;
            }
        }
        if (z) {
            hVar.skipFully(peekPosition + i4);
        } else {
            hVar.resetPeekPosition();
        }
        this.i = i2;
        return true;
    }

    public e(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new r(10);
        this.d = new q();
        this.e = new o();
        this.m = -9223372036854775807L;
        this.f = new p();
    }

    public static int h(r rVar, int i) {
        if (rVar.d() >= i + 4) {
            rVar.L(i);
            int iJ = rVar.j();
            if (iJ == 1483304551 || iJ == 1231971951) {
                return iJ;
            }
        }
        if (rVar.d() >= 40) {
            rVar.L(36);
            if (rVar.j() == 1447187017) {
                return 1447187017;
            }
            return 0;
        }
        return 0;
    }
}
