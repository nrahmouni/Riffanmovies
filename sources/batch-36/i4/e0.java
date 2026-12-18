package i4;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.upstream.Loader;
import j3.s0;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e0 implements q, o3.i, Loader.b<a>, Loader.f, h0.b {
    public static final Map<String, String> M = v();
    public static final Format N = Format.s("icy", "application/x-icy", Long.MAX_VALUE);
    public boolean A;
    public boolean B;
    public int C;
    public boolean F;
    public long G;
    public boolean I;
    public int J;
    public boolean K;
    public boolean L;
    public final Uri a;
    public final c5.f b;
    public final com.google.android.exoplayer2.drm.a<?> c;
    public final c5.n d;
    public final b0.a e;
    public final c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c5.b f20g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f21h;
    public final long i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f23k;

    @Nullable
    public q.a p;

    @Nullable
    public o3.s q;

    @Nullable
    public IcyHeaders r;
    public boolean u;
    public boolean v;

    @Nullable
    public d w;
    public boolean x;
    public boolean z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Loader f22j = new Loader("Loader:ProgressiveMediaPeriod");
    public final e5.e l = new e5.e();
    public final Runnable m = new c0(this);
    public final Runnable n = new Runnable() { // from class: i4.d0
        @Override // java.lang.Runnable
        public final void run() {
            this.a.C();
        }
    };
    public final Handler o = new Handler();
    public f[] t = new f[0];
    public h0[] s = new h0[0];
    public long H = -9223372036854775807L;
    public long E = -1L;
    public long D = -9223372036854775807L;
    public int y = 1;

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    public final class a implements Loader.e, n.a {
        public final Uri a;
        public final c5.p b;
        public final b c;
        public final o3.i d;
        public final e5.e e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f24g;
        public long i;

        @Nullable
        public o3.u l;
        public boolean m;
        public final o3.r f = new o3.r();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f25h = true;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f27k = -1L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public c5.h f26j = g(0L);

        public void cancelLoad() {
            this.f24g = true;
        }

        public void load() throws Throwable {
            Throwable th;
            int iB = 0;
            while (iB == 0 && !this.f24g) {
                o3.d dVar = null;
                try {
                    long position = this.f.a;
                    c5.h hVarG = g(position);
                    this.f26j = hVarG;
                    long jB = this.b.b(hVarG);
                    this.f27k = jB;
                    if (jB != -1) {
                        this.f27k = jB + position;
                    }
                    Uri uri = (Uri) e5.a.e(this.b.getUri());
                    e0.this.r = IcyHeaders.a(this.b.getResponseHeaders());
                    c5.f nVar = this.b;
                    if (e0.this.r != null && e0.this.r.f != -1) {
                        nVar = new n(this.b, e0.this.r.f, this);
                        o3.u uVarZ = e0.this.z();
                        this.l = uVarZ;
                        uVarZ.a(e0.N);
                    }
                    o3.d dVar2 = new o3.d(nVar, position, this.f27k);
                    try {
                        o3.g gVarB = this.c.b(dVar2, this.d, uri);
                        if (e0.this.r != null && (gVarB instanceof t3.e)) {
                            ((t3.e) gVarB).f();
                        }
                        if (this.f25h) {
                            gVarB.seek(position, this.i);
                            this.f25h = false;
                        }
                        while (iB == 0 && !this.f24g) {
                            this.e.a();
                            iB = gVarB.b(dVar2, this.f);
                            if (dVar2.getPosition() > e0.this.i + position) {
                                position = dVar2.getPosition();
                                this.e.b();
                                e0.this.o.post(e0.this.n);
                            }
                        }
                        if (iB == 1) {
                            iB = 0;
                        } else {
                            this.f.a = dVar2.getPosition();
                        }
                        e5.h0.m(this.b);
                    } catch (Throwable th2) {
                        th = th2;
                        dVar = dVar2;
                        if (iB != 1 && dVar != null) {
                            this.f.a = dVar.getPosition();
                        }
                        e5.h0.m(this.b);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }

        public a(Uri uri, c5.f fVar, b bVar, o3.i iVar, e5.e eVar) {
            this.a = uri;
            this.b = new c5.p(fVar);
            this.c = bVar;
            this.d = iVar;
            this.e = eVar;
        }

        public void a(e5.r rVar) {
            long jMax = !this.m ? this.i : Math.max(e0.this.x(), this.i);
            int iA = rVar.a();
            o3.u uVar = (o3.u) e5.a.e(this.l);
            uVar.d(rVar, iA);
            uVar.c(jMax, 1, iA, 0, null);
            this.m = true;
        }

        public final c5.h g(long j2) {
            return new c5.h(this.a, j2, -1L, e0.this.f21h, 6, e0.M);
        }

        public final void h(long j2, long j4) {
            this.f.a = j2;
            this.i = j4;
            this.f25h = true;
            this.m = false;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    public static final class b {
        public final o3.g[] a;

        @Nullable
        public o3.g b;

        public void a() {
            o3.g gVar = this.b;
            if (gVar != null) {
                gVar.release();
                this.b = null;
            }
        }

        public o3.g b(o3.h hVar, o3.i iVar, Uri uri) throws InterruptedException, IOException {
            o3.g gVar = this.b;
            if (gVar != null) {
                return gVar;
            }
            o3.g[] gVarArr = this.a;
            if (gVarArr.length == 1) {
                this.b = gVarArr[0];
            } else {
                for (o3.g gVar2 : gVarArr) {
                    try {
                        if (gVar2.a(hVar)) {
                            this.b = gVar2;
                            hVar.resetPeekPosition();
                            break;
                        }
                        continue;
                    } catch (EOFException unused) {
                    } catch (Throwable th) {
                        hVar.resetPeekPosition();
                        throw th;
                    }
                    hVar.resetPeekPosition();
                }
                if (this.b == null) {
                    throw new UnrecognizedInputFormatException("None of the available extractors (" + e5.h0.E(this.a) + ") could read the stream.", uri);
                }
            }
            this.b.c(iVar);
            return this.b;
        }

        public b(o3.g[] gVarArr) {
            this.a = gVarArr;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    public interface c {
        void onSourceInfoRefreshed(long j2, boolean z, boolean z2);
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    public final class e implements i0 {
        public final int a;

        public e(int i) {
            this.a = i;
        }

        public int b(j3.e0 e0Var, m3.e eVar, boolean z) {
            return e0.this.M(this.a, e0Var, eVar, z);
        }

        public boolean isReady() {
            return e0.this.B(this.a);
        }

        public void maybeThrowError() throws IOException {
            e0.this.H(this.a);
        }

        public int skipData(long j2) {
            return e0.this.P(this.a, j2);
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    public static final class f {
        public final int a;
        public final boolean b;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || f.class != obj.getClass()) {
                return false;
            }
            f fVar = (f) obj;
            return this.a == fVar.a && this.b == fVar.b;
        }

        public int hashCode() {
            return (this.a * 31) + (this.b ? 1 : 0);
        }

        public f(int i, boolean z) {
            this.a = i;
            this.b = z;
        }
    }

    public void endTracks() {
        this.u = true;
        this.o.post(this.m);
    }

    public void reevaluateBuffer(long j2) {
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    public static final class d {
        public final o3.s a;
        public final TrackGroupArray b;
        public final boolean[] c;
        public final boolean[] d;
        public final boolean[] e;

        public d(o3.s sVar, TrackGroupArray trackGroupArray, boolean[] zArr) {
            this.a = sVar;
            this.b = trackGroupArray;
            this.c = zArr;
            int i = trackGroupArray.a;
            this.d = new boolean[i];
            this.e = new boolean[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        if (this.L) {
            return;
        }
        ((q.a) e5.a.e(this.p)).c(this);
    }

    public static Map<String, String> v() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    public final boolean A() {
        return this.H != -9223372036854775807L;
    }

    public final void D() {
        int i;
        o3.s sVar = this.q;
        if (this.L || this.v || !this.u || sVar == null) {
            return;
        }
        boolean z = false;
        for (h0 h0Var : this.s) {
            if (h0Var.z() == null) {
                return;
            }
        }
        this.l.b();
        int length = this.s.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        boolean[] zArr = new boolean[length];
        this.D = sVar.getDurationUs();
        for (int i2 = 0; i2 < length; i2++) {
            Format formatZ = this.s[i2].z();
            String str = formatZ.i;
            boolean zL = e5.n.l(str);
            boolean z2 = zL || e5.n.n(str);
            zArr[i2] = z2;
            this.x = z2 | this.x;
            IcyHeaders icyHeaders = this.r;
            if (icyHeaders != null) {
                if (zL || this.t[i2].b) {
                    Metadata metadata = formatZ.g;
                    formatZ = formatZ.k(metadata == null ? new Metadata(new Metadata.Entry[]{icyHeaders}) : metadata.a(new Metadata.Entry[]{icyHeaders}));
                }
                if (zL && formatZ.e == -1 && (i = icyHeaders.a) != -1) {
                    formatZ = formatZ.b(i);
                }
            }
            DrmInitData drmInitData = formatZ.l;
            if (drmInitData != null) {
                formatZ = formatZ.e(this.c.c(drmInitData));
            }
            trackGroupArr[i2] = new TrackGroup(new Format[]{formatZ});
        }
        if (this.E == -1 && sVar.getDurationUs() == -9223372036854775807L) {
            z = true;
        }
        this.F = z;
        this.y = z ? 7 : 1;
        this.w = new d(sVar, new TrackGroupArray(trackGroupArr), zArr);
        this.v = true;
        this.f.onSourceInfoRefreshed(this.D, sVar.isSeekable(), this.F);
        ((q.a) e5.a.e(this.p)).e(this);
    }

    public void G() throws IOException {
        this.f22j.j(this.d.getMinimumLoadableRetryCount(this.y));
    }

    public void H(int i) throws IOException {
        this.s[i].G();
        G();
    }

    /* JADX INFO: renamed from: I, reason: from bridge method before code generation */
    public void e(a aVar, long j2, long j4, boolean z) {
        this.e.w(aVar.f26j, aVar.b.d(), aVar.b.e(), 1, -1, null, 0, null, aVar.i, this.D, j2, j4, aVar.b.c());
        if (z) {
            return;
        }
        u(aVar);
        for (h0 h0Var : this.s) {
            h0Var.O();
        }
        if (this.C > 0) {
            ((q.a) e5.a.e(this.p)).c(this);
        }
    }

    /* JADX INFO: renamed from: J, reason: from bridge method before code generation */
    public void g(a aVar, long j2, long j4) {
        o3.s sVar;
        if (this.D == -9223372036854775807L && (sVar = this.q) != null) {
            boolean zIsSeekable = sVar.isSeekable();
            long jX = x();
            long j5 = jX == Long.MIN_VALUE ? 0L : jX + 10000;
            this.D = j5;
            this.f.onSourceInfoRefreshed(j5, zIsSeekable, this.F);
        }
        this.e.z(aVar.f26j, aVar.b.d(), aVar.b.e(), 1, -1, null, 0, null, aVar.i, this.D, j2, j4, aVar.b.c());
        u(aVar);
        this.K = true;
        ((q.a) e5.a.e(this.p)).c(this);
    }

    /* JADX INFO: renamed from: K, reason: from bridge method before code generation */
    public Loader.c l(a aVar, long j2, long j4, IOException iOException, int i) {
        Loader.c cVarG;
        u(aVar);
        long jB = this.d.b(this.y, j4, iOException, i);
        if (jB == -9223372036854775807L) {
            cVarG = Loader.g;
        } else {
            int iW = w();
            cVarG = t(aVar, iW) ? Loader.g(iW > this.J, jB) : Loader.f;
        }
        this.e.C(aVar.f26j, aVar.b.d(), aVar.b.e(), 1, -1, null, 0, null, aVar.i, this.D, j2, j4, aVar.b.c(), iOException, !cVarG.c());
        return cVarG;
    }

    public final o3.u L(f fVar) {
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            if (fVar.equals(this.t[i])) {
                return this.s[i];
            }
        }
        h0 h0Var = new h0(this.f20g, this.o.getLooper(), this.c);
        h0Var.V(this);
        int i2 = length + 1;
        f[] fVarArr = (f[]) Arrays.copyOf(this.t, i2);
        fVarArr[length] = fVar;
        this.t = (f[]) e5.h0.j(fVarArr);
        h0[] h0VarArr = (h0[]) Arrays.copyOf(this.s, i2);
        h0VarArr[length] = h0Var;
        this.s = (h0[]) e5.h0.j(h0VarArr);
        return h0Var;
    }

    public void N() {
        if (this.v) {
            for (h0 h0Var : this.s) {
                h0Var.J();
            }
        }
        this.f22j.l(this);
        this.o.removeCallbacksAndMessages(null);
        this.p = null;
        this.L = true;
        this.e.J();
    }

    public final boolean O(boolean[] zArr, long j2) {
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            if (!this.s[i].S(j2, false) && (zArr[i] || !this.x)) {
                return false;
            }
        }
        return true;
    }

    public final void Q() {
        a aVar = new a(this.a, this.b, this.f23k, this, this.l);
        if (this.v) {
            o3.s sVar = y().a;
            e5.a.f(A());
            long j2 = this.D;
            if (j2 != -9223372036854775807L && this.H > j2) {
                this.K = true;
                this.H = -9223372036854775807L;
                return;
            } else {
                aVar.h(sVar.getSeekPoints(this.H).a.b, this.H);
                this.H = -9223372036854775807L;
            }
        }
        this.J = w();
        this.e.F(aVar.f26j, 1, -1, null, 0, null, aVar.i, this.D, this.f22j.m(aVar, this, this.d.getMinimumLoadableRetryCount(this.y)));
    }

    public final boolean R() {
        return this.A || A();
    }

    public void b(Format format) {
        this.o.post(this.m);
    }

    public void c(o3.s sVar) {
        if (this.r != null) {
            sVar = new o3.s.b(-9223372036854775807L);
        }
        this.q = sVar;
        this.o.post(this.m);
    }

    public boolean continueLoading(long j2) {
        if (this.K || this.f22j.h() || this.I) {
            return false;
        }
        if (this.v && this.C == 0) {
            return false;
        }
        boolean zD = this.l.d();
        if (this.f22j.i()) {
            return zD;
        }
        Q();
        return true;
    }

    public void f(q.a aVar, long j2) {
        this.p = aVar;
        this.l.d();
        Q();
    }

    public long getNextLoadPositionUs() {
        if (this.C == 0) {
            return Long.MIN_VALUE;
        }
        return getBufferedPositionUs();
    }

    public boolean isLoading() {
        return this.f22j.i() && this.l.c();
    }

    public void onLoaderReleased() {
        for (h0 h0Var : this.s) {
            h0Var.M();
        }
        this.f23k.a();
    }

    public long readDiscontinuity() {
        if (!this.B) {
            this.e.L();
            this.B = true;
        }
        if (!this.A) {
            return -9223372036854775807L;
        }
        if (!this.K && w() <= this.J) {
            return -9223372036854775807L;
        }
        this.A = false;
        return this.G;
    }

    public final boolean t(a aVar, int i) {
        o3.s sVar;
        if (this.E != -1 || ((sVar = this.q) != null && sVar.getDurationUs() != -9223372036854775807L)) {
            this.J = i;
            return true;
        }
        if (this.v && !R()) {
            this.I = true;
            return false;
        }
        this.A = this.v;
        this.G = 0L;
        this.J = 0;
        for (h0 h0Var : this.s) {
            h0Var.O();
        }
        aVar.h(0L, 0L);
        return true;
    }

    public o3.u track(int i, int i2) {
        return L(new f(i, false));
    }

    public final void u(a aVar) {
        if (this.E == -1) {
            this.E = aVar.f27k;
        }
    }

    public final int w() {
        int iA = 0;
        for (h0 h0Var : this.s) {
            iA += h0Var.A();
        }
        return iA;
    }

    public final long x() {
        long jMax = Long.MIN_VALUE;
        for (h0 h0Var : this.s) {
            jMax = Math.max(jMax, h0Var.v());
        }
        return jMax;
    }

    public final d y() {
        return (d) e5.a.e(this.w);
    }

    public o3.u z() {
        return L(new f(0, true));
    }

    public e0(Uri uri, c5.f fVar, o3.g[] gVarArr, com.google.android.exoplayer2.drm.a<?> aVar, c5.n nVar, b0.a aVar2, c cVar, c5.b bVar, @Nullable String str, int i) {
        this.a = uri;
        this.b = fVar;
        this.c = aVar;
        this.d = nVar;
        this.e = aVar2;
        this.f = cVar;
        this.f20g = bVar;
        this.f21h = str;
        this.i = i;
        this.f23k = new b(gVarArr);
        aVar2.I();
    }

    public boolean B(int i) {
        if (!R() && this.s[i].E(this.K)) {
            return true;
        }
        return false;
    }

    public final void E(int i) {
        d dVarY = y();
        boolean[] zArr = dVarY.e;
        if (!zArr[i]) {
            Format formatA = dVarY.b.a(i).a(0);
            this.e.l(e5.n.h(formatA.i), formatA, 0, null, this.G);
            zArr[i] = true;
        }
    }

    public final void F(int i) {
        boolean[] zArr = y().c;
        if (this.I && zArr[i]) {
            if (!this.s[i].E(false)) {
                this.H = 0L;
                this.I = false;
                this.A = true;
                this.G = 0L;
                this.J = 0;
                for (h0 h0Var : this.s) {
                    h0Var.O();
                }
                ((q.a) e5.a.e(this.p)).c(this);
            }
        }
    }

    public int M(int i, j3.e0 e0Var, m3.e eVar, boolean z) {
        if (R()) {
            return -3;
        }
        E(i);
        int iK = this.s[i].K(e0Var, eVar, z, this.K, this.G);
        if (iK == -3) {
            F(i);
        }
        return iK;
    }

    public int P(int i, long j2) {
        int iE;
        if (R()) {
            return 0;
        }
        E(i);
        h0 h0Var = this.s[i];
        if (this.K && j2 > h0Var.v()) {
            iE = h0Var.f();
        } else {
            iE = h0Var.e(j2);
        }
        if (iE == 0) {
            F(i);
        }
        return iE;
    }

    public long a(long j2, s0 s0Var) {
        o3.s sVar = y().a;
        if (!sVar.isSeekable()) {
            return 0L;
        }
        o3.s.a seekPoints = sVar.getSeekPoints(j2);
        return e5.h0.q0(j2, s0Var, seekPoints.a.a, seekPoints.b.a);
    }

    public long d(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, i0[] i0VarArr, boolean[] zArr2, long j2) {
        boolean z;
        com.google.android.exoplayer2.trackselection.c cVar;
        boolean z2;
        boolean z3;
        d dVarY = y();
        TrackGroupArray trackGroupArray = dVarY.b;
        boolean[] zArr3 = dVarY.d;
        int i = this.C;
        int i2 = 0;
        for (int i3 = 0; i3 < cVarArr.length; i3++) {
            i0 i0Var = i0VarArr[i3];
            if (i0Var != null && (cVarArr[i3] == null || !zArr[i3])) {
                int i5 = ((e) i0Var).a;
                e5.a.f(zArr3[i5]);
                this.C--;
                zArr3[i5] = false;
                i0VarArr[i3] = null;
            }
        }
        if (!this.z ? j2 != 0 : i == 0) {
            z = true;
        } else {
            z = false;
        }
        for (int i6 = 0; i6 < cVarArr.length; i6++) {
            if (i0VarArr[i6] == null && (cVar = cVarArr[i6]) != null) {
                if (cVar.length() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                e5.a.f(z2);
                if (cVar.getIndexInTrackGroup(0) == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                e5.a.f(z3);
                int iB = trackGroupArray.b(cVar.getTrackGroup());
                e5.a.f(!zArr3[iB]);
                this.C++;
                zArr3[iB] = true;
                i0VarArr[i6] = new e(iB);
                zArr2[i6] = true;
                if (!z) {
                    h0 h0Var = this.s[iB];
                    if (!h0Var.S(j2, true) && h0Var.x() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
        }
        if (this.C == 0) {
            this.I = false;
            this.A = false;
            if (this.f22j.i()) {
                h0[] h0VarArr = this.s;
                int length = h0VarArr.length;
                while (i2 < length) {
                    h0VarArr[i2].n();
                    i2++;
                }
                this.f22j.e();
            } else {
                h0[] h0VarArr2 = this.s;
                int length2 = h0VarArr2.length;
                while (i2 < length2) {
                    h0VarArr2[i2].O();
                    i2++;
                }
            }
        } else if (z) {
            j2 = seekToUs(j2);
            while (i2 < i0VarArr.length) {
                if (i0VarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.z = true;
        return j2;
    }

    public void discardBuffer(long j2, boolean z) {
        if (A()) {
            return;
        }
        boolean[] zArr = y().d;
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            this.s[i].m(j2, z, zArr[i]);
        }
    }

    public long getBufferedPositionUs() {
        long jX;
        boolean[] zArr = y().c;
        if (this.K) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.H;
        }
        if (this.x) {
            int length = this.s.length;
            jX = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i] && !this.s[i].D()) {
                    jX = Math.min(jX, this.s[i].v());
                }
            }
        } else {
            jX = Long.MAX_VALUE;
        }
        if (jX == Long.MAX_VALUE) {
            jX = x();
        }
        if (jX == Long.MIN_VALUE) {
            return this.G;
        }
        return jX;
    }

    public TrackGroupArray getTrackGroups() {
        return y().b;
    }

    public void maybeThrowPrepareError() throws IOException {
        G();
        if (this.K && !this.v) {
            throw new ParserException("Loading finished before preparation is complete.");
        }
    }

    public long seekToUs(long j2) {
        d dVarY = y();
        o3.s sVar = dVarY.a;
        boolean[] zArr = dVarY.c;
        if (!sVar.isSeekable()) {
            j2 = 0;
        }
        this.A = false;
        this.G = j2;
        if (A()) {
            this.H = j2;
            return j2;
        }
        if (this.y != 7 && O(zArr, j2)) {
            return j2;
        }
        this.I = false;
        this.H = j2;
        this.K = false;
        if (this.f22j.i()) {
            this.f22j.e();
        } else {
            this.f22j.f();
            for (h0 h0Var : this.s) {
                h0Var.O();
            }
        }
        return j2;
    }
}
