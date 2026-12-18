package p3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import e5.h0;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import o3.c;
import o3.g;
import o3.h;
import o3.i;
import o3.k;
import o3.r;
import o3.s;
import o3.u;

/* JADX INFO: compiled from: AmrExtractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements g {
    public static final int[] r;
    public static final int u;
    public final byte[] a;
    public final int b;
    public boolean c;
    public long d;
    public int e;
    public int f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i f4l;
    public u m;

    @Nullable
    public s n;
    public boolean o;
    public static final k p = new k() { // from class: p3.a
        public final g[] createExtractors() {
            return b.k();
        }
    };
    public static final int[] q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final byte[] s = h0.W("#!AMR\n");
    public static final byte[] t = h0.W("#!AMR-WB\n");

    public b() {
        this(0);
    }

    public static /* synthetic */ g[] k() {
        return new g[]{new b()};
    }

    public void release() {
    }

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        r = iArr;
        u = iArr[8];
    }

    public b(int i) {
        this.b = i;
        this.a = new byte[1];
        this.i = -1;
    }

    public static int e(int i, long j) {
        return (int) ((((long) (i * 8)) * 1000000) / j);
    }

    public void c(i iVar) {
        this.f4l = iVar;
        this.m = iVar.track(0, 1);
        iVar.endTracks();
    }

    public final s f(long j) {
        return new c(j, this.h, e(this.i, 20000L), this.i);
    }

    public final boolean h(int i) {
        return !this.c && (i < 12 || i > 14);
    }

    public final boolean i(int i) {
        return i >= 0 && i <= 15 && (j(i) || h(i));
    }

    public final boolean j(int i) {
        return this.c && (i < 10 || i > 13);
    }

    public final void l() {
        if (this.o) {
            return;
        }
        this.o = true;
        boolean z = this.c;
        this.m.a(Format.o(null, z ? "audio/amr-wb" : "audio/3gpp", null, -1, u, 1, z ? 16000 : 8000, -1, null, null, 0, null));
    }

    public final void m(long j, int i) {
        int i2;
        if (this.g) {
            return;
        }
        if ((this.b & 1) == 0 || j == -1 || !((i2 = this.i) == -1 || i2 == this.e)) {
            s.b bVar = new s.b(-9223372036854775807L);
            this.n = bVar;
            this.f4l.c(bVar);
            this.g = true;
            return;
        }
        if (this.j >= 20 || i == -1) {
            s sVarF = f(j);
            this.n = sVarF;
            this.f4l.c(sVarF);
            this.g = true;
        }
    }

    public final boolean p(h hVar) throws InterruptedException, IOException {
        byte[] bArr = s;
        if (n(hVar, bArr)) {
            this.c = false;
            hVar.skipFully(bArr.length);
            return true;
        }
        byte[] bArr2 = t;
        if (!n(hVar, bArr2)) {
            return false;
        }
        this.c = true;
        hVar.skipFully(bArr2.length);
        return true;
    }

    public final int q(h hVar) throws InterruptedException, IOException {
        if (this.f == 0) {
            try {
                int iO = o(hVar);
                this.e = iO;
                this.f = iO;
                if (this.i == -1) {
                    this.h = hVar.getPosition();
                    this.i = this.e;
                }
                if (this.i == this.e) {
                    this.j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iB = this.m.b(hVar, this.f, true);
        if (iB == -1) {
            return -1;
        }
        int i = this.f - iB;
        this.f = i;
        if (i > 0) {
            return 0;
        }
        this.m.c(this.k + this.d, 1, this.e, 0, null);
        this.d += 20000;
        return 0;
    }

    public void seek(long j, long j2) {
        this.d = 0L;
        this.e = 0;
        this.f = 0;
        if (j != 0) {
            s sVar = this.n;
            if (sVar instanceof c) {
                this.k = ((c) sVar).b(j);
                return;
            }
        }
        this.k = 0L;
    }

    public boolean a(h hVar) throws InterruptedException, IOException {
        return p(hVar);
    }

    public int b(h hVar, r rVar) throws InterruptedException, IOException {
        if (hVar.getPosition() == 0 && !p(hVar)) {
            throw new ParserException("Could not find AMR header.");
        }
        l();
        int iQ = q(hVar);
        m(hVar.getLength(), iQ);
        return iQ;
    }

    public final int g(int i) throws ParserException {
        String str;
        if (!i(i)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Illegal AMR ");
            if (this.c) {
                str = "WB";
            } else {
                str = "NB";
            }
            sb.append(str);
            sb.append(" frame type ");
            sb.append(i);
            throw new ParserException(sb.toString());
        }
        if (this.c) {
            return r[i];
        }
        return q[i];
    }

    public final boolean n(h hVar, byte[] bArr) throws InterruptedException, IOException {
        hVar.resetPeekPosition();
        byte[] bArr2 = new byte[bArr.length];
        hVar.peekFully(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    public final int o(h hVar) throws InterruptedException, IOException {
        hVar.resetPeekPosition();
        hVar.peekFully(this.a, 0, 1);
        byte b = this.a[0];
        if ((b & 131) <= 0) {
            return g((b >> 3) & 15);
        }
        throw new ParserException("Invalid padding bits for frame header " + ((int) b));
    }
}
