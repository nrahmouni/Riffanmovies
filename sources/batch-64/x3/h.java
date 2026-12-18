package x3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: AdtsExtractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class h implements o3.g {
    public static final o3.k m = new o3.k() { // from class: x3.g
        public final o3.g[] createExtractors() {
            return h.h();
        }
    };
    public final int a;
    public final i b;
    public final e5.r c;
    public final e5.r d;
    public final e5.q e;

    @Nullable
    public o3.i f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public h() {
        this(0);
    }

    public static /* synthetic */ o3.g[] h() {
        return new o3.g[]{new h()};
    }

    public final int j(o3.h hVar) throws InterruptedException, IOException {
        int i = 0;
        while (true) {
            hVar.peekFully(this.d.a, 0, 10);
            this.d.L(0);
            if (this.d.B() != 4801587) {
                break;
            }
            this.d.M(3);
            int iX = this.d.x();
            i += iX + 10;
            hVar.advancePeekPosition(iX);
        }
        hVar.resetPeekPosition();
        hVar.advancePeekPosition(i);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    public void release() {
    }

    public void seek(long j, long j2) {
        this.k = false;
        this.b.seek();
        this.g = j2;
    }

    public h(int i) {
        this.a = i;
        this.b = new i(true);
        this.c = new e5.r(2048);
        this.i = -1;
        this.h = -1L;
        e5.r rVar = new e5.r(10);
        this.d = rVar;
        this.e = new e5.q(rVar.a);
    }

    public static int f(int i, long j) {
        return (int) ((((long) (i * 8)) * 1000000) / j);
    }

    public void c(o3.i iVar) {
        this.f = iVar;
        this.b.b(iVar, new h0.d(0, 1));
        iVar.endTracks();
    }

    public final void e(o3.h hVar) throws InterruptedException, IOException {
        if (this.j) {
            return;
        }
        this.i = -1;
        hVar.resetPeekPosition();
        long j = 0;
        if (hVar.getPosition() == 0) {
            j(hVar);
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                if (hVar.peekFully(this.d.a, 0, 2, true)) {
                    this.d.L(0);
                    if (!i.i(this.d.E())) {
                        break;
                    }
                    if (hVar.peekFully(this.d.a, 0, 4, true)) {
                        this.e.o(14);
                        int iH = this.e.h(13);
                        if (iH <= 6) {
                            this.j = true;
                            throw new ParserException("Malformed ADTS stream");
                        }
                        j += (long) iH;
                        i2++;
                        if (i2 != 1000 && hVar.advancePeekPosition(iH - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i = i2;
            break;
        }
        hVar.resetPeekPosition();
        if (i > 0) {
            this.i = (int) (j / ((long) i));
        } else {
            this.i = -1;
        }
        this.j = true;
    }

    public final o3.s g(long j) {
        return new o3.c(j, this.h, f(this.i, this.b.g()), this.i);
    }

    public final void i(long j, boolean z, boolean z2) {
        if (this.l) {
            return;
        }
        boolean z3 = z && this.i > 0;
        if (z3 && this.b.g() == -9223372036854775807L && !z2) {
            return;
        }
        o3.i iVar = (o3.i) e5.a.e(this.f);
        if (!z3 || this.b.g() == -9223372036854775807L) {
            iVar.c(new o3.s.b(-9223372036854775807L));
        } else {
            iVar.c(g(j));
        }
        this.l = true;
    }

    public boolean a(o3.h hVar) throws InterruptedException, IOException {
        int iJ = j(hVar);
        int i = iJ;
        while (true) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                hVar.peekFully(this.d.a, 0, 2);
                this.d.L(0);
                if (!i.i(this.d.E())) {
                    break;
                }
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                hVar.peekFully(this.d.a, 0, 4);
                this.e.o(14);
                int iH = this.e.h(13);
                if (iH <= 6) {
                    return false;
                }
                hVar.advancePeekPosition(iH - 6);
                i3 += iH;
            }
            hVar.resetPeekPosition();
            i++;
            if (i - iJ >= 8192) {
                return false;
            }
            hVar.advancePeekPosition(i);
        }
    }

    public int b(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        boolean z;
        boolean z2;
        long length = hVar.getLength();
        if ((this.a & 1) != 0 && length != -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            e(hVar);
        }
        int i = hVar.read(this.c.a, 0, 2048);
        if (i == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        i(length, z, z2);
        if (z2) {
            return -1;
        }
        this.c.L(0);
        this.c.K(i);
        if (!this.k) {
            this.b.packetStarted(this.g, 4);
            this.k = true;
        }
        this.b.a(this.c);
        return 0;
    }
}
