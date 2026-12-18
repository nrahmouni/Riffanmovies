package i4;

import android.os.Looper;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import io.bidmachine.media3.exoplayer.drm.ExoMediaDrm;
import java.io.IOException;

/* JADX INFO: compiled from: SampleQueue.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class h0 implements o3.u {
    public int A;
    public boolean B;
    public Format C;
    public long D;
    public boolean E;
    public final g0 a;
    public final com.google.android.exoplayer2.drm.a<?> c;
    public b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Looper f62e;

    @Nullable
    public Format f;

    @Nullable
    public DrmSession<?> g;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean v;
    public Format y;
    public Format z;
    public final a b = new a();
    public int h = 1000;
    public int[] i = new int[1000];
    public long[] j = new long[1000];
    public long[] m = new long[1000];
    public int[] l = new int[1000];
    public int[] k = new int[1000];
    public o3.u.a[] n = new o3.u.a[1000];
    public Format[] o = new Format[1000];
    public long t = Long.MIN_VALUE;
    public long u = Long.MIN_VALUE;
    public boolean x = true;
    public boolean w = true;

    /* JADX INFO: compiled from: SampleQueue.java */
    public static final class a {
        public int a;
        public long b;
        public o3.u.a c;
    }

    /* JADX INFO: compiled from: SampleQueue.java */
    public interface b {
        void b(Format format);
    }

    public final void C() {
        this.B = true;
    }

    public final synchronized boolean D() {
        return this.v;
    }

    @CallSuper
    public synchronized boolean E(boolean z) {
        Format format;
        boolean z2 = true;
        if (B()) {
            int iY = y(this.s);
            if (this.o[iY] != this.f) {
                return true;
            }
            return F(iY);
        }
        if (!z && !this.v && ((format = this.y) == null || format == this.f)) {
            z2 = false;
        }
        return z2;
    }

    public final synchronized int I() {
        return B() ? this.i[y(this.s)] : this.A;
    }

    public final synchronized int L(j3.e0 e0Var, m3.e eVar, boolean z, boolean z2, long j, a aVar) {
        boolean zB;
        eVar.c = false;
        int iY = -1;
        while (true) {
            zB = B();
            if (!zB) {
                break;
            }
            iY = y(this.s);
            if (this.m[iY] >= j || !e5.n.a(this.o[iY].i)) {
                break;
            }
            this.s++;
        }
        if (!zB) {
            if (!z2 && !this.v) {
                Format format = this.y;
                if (format == null || (!z && format == this.f)) {
                    return -3;
                }
                H((Format) e5.a.e(format), e0Var);
                return -5;
            }
            eVar.setFlags(4);
            return -4;
        }
        if (!z && this.o[iY] == this.f) {
            if (!F(iY)) {
                eVar.c = true;
                return -3;
            }
            eVar.setFlags(this.l[iY]);
            long j2 = this.m[iY];
            eVar.d = j2;
            if (j2 < j) {
                eVar.addFlag(ExoMediaDrm.KeyRequest.REQUEST_TYPE_UNKNOWN);
            }
            if (eVar.e()) {
                return -4;
            }
            aVar.a = this.k[iY];
            aVar.b = this.j[iY];
            aVar.c = this.n[iY];
            this.s++;
            return -4;
        }
        H(this.o[iY], e0Var);
        return -5;
    }

    @CallSuper
    public void M() {
        P(true);
        N();
    }

    public final void O() {
        P(false);
    }

    public final synchronized void Q() {
        this.s = 0;
        this.a.m();
    }

    public final synchronized boolean R(int i) {
        Q();
        int i2 = this.q;
        if (i >= i2 && i <= this.p + i2) {
            this.s = i - i2;
            return true;
        }
        return false;
    }

    public final synchronized boolean S(long j, boolean z) {
        Q();
        int iY = y(this.s);
        if (B() && j >= this.m[iY] && (j <= this.u || z)) {
            int iR = r(iY, this.p - this.s, j, true);
            if (iR == -1) {
                return false;
            }
            this.s += iR;
            return true;
        }
        return false;
    }

    public final synchronized boolean U(Format format) {
        try {
            if (format == null) {
                this.x = true;
                return false;
            }
            this.x = false;
            if (e5.h0.c(format, this.y)) {
                return false;
            }
            if (e5.h0.c(format, this.z)) {
                this.y = this.z;
                return true;
            }
            this.y = format;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void X() {
        this.E = true;
    }

    public final void c(long j, int i, int i2, int i3, @Nullable o3.u.a aVar) {
        if (this.B) {
            a(this.C);
        }
        long j2 = j + this.D;
        if (this.E) {
            if ((i & 1) == 0 || !g(j2)) {
                return;
            } else {
                this.E = false;
            }
        }
        h(j2, i, (this.a.e() - ((long) i2)) - ((long) i3), i2, aVar);
    }

    public final synchronized int e(long j) {
        int iY = y(this.s);
        if (B() && j >= this.m[iY]) {
            int iR = r(iY, this.p - this.s, j, true);
            if (iR == -1) {
                return 0;
            }
            this.s += iR;
            return iR;
        }
        return 0;
    }

    public final synchronized int f() {
        int i;
        int i2 = this.p;
        i = i2 - this.s;
        this.s = i2;
        return i;
    }

    public final synchronized boolean g(long j) {
        if (this.p == 0) {
            return j > this.t;
        }
        if (Math.max(this.t, w(this.s)) >= j) {
            return false;
        }
        int i = this.p;
        int iY = y(i - 1);
        while (i > this.s && this.m[iY] >= j) {
            i--;
            iY--;
            if (iY == -1) {
                iY = this.h - 1;
            }
        }
        p(this.q + i);
        return true;
    }

    public final synchronized void h(long j, int i, long j2, int i2, o3.u.a aVar) {
        if (this.w) {
            if ((i & 1) == 0) {
                return;
            } else {
                this.w = false;
            }
        }
        e5.a.f(!this.x);
        this.v = (536870912 & i) != 0;
        this.u = Math.max(this.u, j);
        int iY = y(this.p);
        this.m[iY] = j;
        long[] jArr = this.j;
        jArr[iY] = j2;
        this.k[iY] = i2;
        this.l[iY] = i;
        this.n[iY] = aVar;
        Format[] formatArr = this.o;
        Format format = this.y;
        formatArr[iY] = format;
        this.i[iY] = this.A;
        this.z = format;
        int i3 = this.p + 1;
        this.p = i3;
        int i5 = this.h;
        if (i3 == i5) {
            int i6 = i5 + 1000;
            int[] iArr = new int[i6];
            long[] jArr2 = new long[i6];
            long[] jArr3 = new long[i6];
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            o3.u.a[] aVarArr = new o3.u.a[i6];
            Format[] formatArr2 = new Format[i6];
            int i8 = this.r;
            int i10 = i5 - i8;
            System.arraycopy(jArr, i8, jArr2, 0, i10);
            System.arraycopy(this.m, this.r, jArr3, 0, i10);
            System.arraycopy(this.l, this.r, iArr2, 0, i10);
            System.arraycopy(this.k, this.r, iArr3, 0, i10);
            System.arraycopy(this.n, this.r, aVarArr, 0, i10);
            System.arraycopy(this.o, this.r, formatArr2, 0, i10);
            System.arraycopy(this.i, this.r, iArr, 0, i10);
            int i11 = this.r;
            System.arraycopy(this.j, 0, jArr2, i10, i11);
            System.arraycopy(this.m, 0, jArr3, i10, i11);
            System.arraycopy(this.l, 0, iArr2, i10, i11);
            System.arraycopy(this.k, 0, iArr3, i10, i11);
            System.arraycopy(this.n, 0, aVarArr, i10, i11);
            System.arraycopy(this.o, 0, formatArr2, i10, i11);
            System.arraycopy(this.i, 0, iArr, i10, i11);
            this.j = jArr2;
            this.m = jArr3;
            this.l = iArr2;
            this.k = iArr3;
            this.n = aVarArr;
            this.o = formatArr2;
            this.i = iArr;
            this.r = 0;
            this.h = i6;
        }
    }

    public final synchronized long i(long j, boolean z, boolean z2) {
        int i;
        int i2 = this.p;
        if (i2 != 0) {
            long[] jArr = this.m;
            int i3 = this.r;
            if (j >= jArr[i3]) {
                if (z2 && (i = this.s) != i2) {
                    i2 = i + 1;
                }
                int iR = r(i3, i2, j, z);
                if (iR == -1) {
                    return -1L;
                }
                return l(iR);
            }
        }
        return -1L;
    }

    public final synchronized long j() {
        int i = this.p;
        if (i == 0) {
            return -1L;
        }
        return l(i);
    }

    public synchronized long k() {
        int i = this.s;
        if (i == 0) {
            return -1L;
        }
        return l(i);
    }

    public final int r(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i5 = 0; i5 < i2 && this.m[i] <= j; i5++) {
            if (!z || (this.l[i] & 1) != 0) {
                i3 = i5;
            }
            i++;
            if (i == this.h) {
                i = 0;
            }
        }
        return i3;
    }

    public final synchronized long u() {
        return this.p == 0 ? Long.MIN_VALUE : this.m[this.r];
    }

    public final synchronized long v() {
        return this.u;
    }

    public final synchronized Format z() {
        return this.x ? null : this.y;
    }

    public final int A() {
        return this.q + this.p;
    }

    public final boolean B() {
        return this.s != this.p;
    }

    public final boolean F(int i) {
        DrmSession<?> drmSession;
        if (this.c == com.google.android.exoplayer2.drm.a.a || (drmSession = this.g) == null || drmSession.getState() == 4) {
            return true;
        }
        return (this.l[i] & 1073741824) == 0 && this.g.playClearSamplesWithoutKeys();
    }

    @CallSuper
    public void G() throws IOException {
        DrmSession<?> drmSession = this.g;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) e5.a.e(this.g.getError()));
        }
    }

    public final void H(Format format, j3.e0 e0Var) {
        e0Var.c = format;
        Format format2 = this.f;
        boolean z = format2 == null;
        DrmInitData drmInitData = z ? null : format2.l;
        this.f = format;
        if (this.c == com.google.android.exoplayer2.drm.a.a) {
            return;
        }
        DrmInitData drmInitData2 = format.l;
        e0Var.a = true;
        e0Var.b = this.g;
        if (z || !e5.h0.c(drmInitData, drmInitData2)) {
            DrmSession<?> drmSession = this.g;
            DrmSession drmSessionE = drmInitData2 != null ? this.c.e(this.f62e, drmInitData2) : this.c.d(this.f62e, e5.n.h(format.i));
            this.g = drmSessionE;
            e0Var.b = drmSessionE;
            if (drmSession != null) {
                drmSession.release();
            }
        }
    }

    @CallSuper
    public int K(j3.e0 e0Var, m3.e eVar, boolean z, boolean z2, long j) {
        int iL = L(e0Var, eVar, z, z2, j, this.b);
        if (iL == -4 && !eVar.isEndOfStream() && !eVar.e()) {
            this.a.k(eVar, this.b);
        }
        return iL;
    }

    public final void N() {
        DrmSession<?> drmSession = this.g;
        if (drmSession != null) {
            drmSession.release();
            this.g = null;
            this.f = null;
        }
    }

    @CallSuper
    public void P(boolean z) {
        this.a.l();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.w = true;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = false;
        this.z = null;
        if (z) {
            this.C = null;
            this.y = null;
            this.x = true;
        }
    }

    public final void T(long j) {
        if (this.D != j) {
            this.D = j;
            C();
        }
    }

    public final void V(b bVar) {
        this.d = bVar;
    }

    public final void W(int i) {
        this.A = i;
    }

    public final int b(o3.h hVar, int i, boolean z) throws InterruptedException, IOException {
        return this.a.n(hVar, i, z);
    }

    public final void d(e5.r rVar, int i) {
        this.a.o(rVar, i);
    }

    public final long l(int i) {
        this.t = Math.max(this.t, w(i));
        int i2 = this.p - i;
        this.p = i2;
        this.q += i;
        int i3 = this.r + i;
        this.r = i3;
        int i5 = this.h;
        if (i3 >= i5) {
            this.r = i3 - i5;
        }
        int i6 = this.s - i;
        this.s = i6;
        if (i6 < 0) {
            this.s = 0;
        }
        if (i2 != 0) {
            return this.j[this.r];
        }
        int i8 = this.r;
        if (i8 != 0) {
            i5 = i8;
        }
        int i10 = i5 - 1;
        return this.j[i10] + ((long) this.k[i10]);
    }

    public final void m(long j, boolean z, boolean z2) {
        this.a.c(i(j, z, z2));
    }

    public final void n() {
        this.a.c(j());
    }

    public final void o() {
        this.a.c(k());
    }

    public final void q(int i) {
        this.a.d(p(i));
    }

    @CallSuper
    public Format s(Format format) {
        long j = this.D;
        if (j == 0) {
            return format;
        }
        long j2 = format.m;
        return j2 != Long.MAX_VALUE ? format.l(j2 + j) : format;
    }

    public final int t() {
        return this.q;
    }

    public final long w(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iY = y(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.m[iY]);
            if ((this.l[iY] & 1) != 0) {
                break;
            }
            iY--;
            if (iY == -1) {
                iY = this.h - 1;
            }
        }
        return jMax;
    }

    public final int x() {
        return this.q + this.s;
    }

    public final int y(int i) {
        int i2 = this.r + i;
        int i3 = this.h;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public h0(c5.b bVar, Looper looper, com.google.android.exoplayer2.drm.a<?> aVar) {
        this.a = new g0(bVar);
        this.f62e = looper;
        this.c = aVar;
    }

    @CallSuper
    public void J() {
        n();
        N();
    }

    public final void a(Format format) {
        Format formatS = s(format);
        this.B = false;
        this.C = format;
        boolean zU = U(formatS);
        b bVar = this.d;
        if (bVar != null && zU) {
            bVar.b(formatS);
        }
    }

    public final long p(int i) {
        boolean z;
        int iA = A() - i;
        boolean z2 = false;
        if (iA >= 0 && iA <= this.p - this.s) {
            z = true;
        } else {
            z = false;
        }
        e5.a.a(z);
        int i2 = this.p - iA;
        this.p = i2;
        this.u = Math.max(this.t, w(i2));
        if (iA == 0 && this.v) {
            z2 = true;
        }
        this.v = z2;
        int i3 = this.p;
        if (i3 != 0) {
            int iY = y(i3 - 1);
            return this.j[iY] + ((long) this.k[iY]);
        }
        return 0L;
    }
}
