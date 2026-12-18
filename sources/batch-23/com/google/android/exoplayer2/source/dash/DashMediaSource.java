package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import c5.n;
import c5.o;
import c5.q;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.upstream.Loader;
import e5.h0;
import e5.k;
import i4.b0;
import i4.j;
import i4.r;
import j3.d0;
import j3.u0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import m4.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class DashMediaSource extends i4.b {
    public IOException A;
    public Handler B;
    public Uri C;
    public Uri D;
    public m4.b E;
    public boolean F;
    public long G;
    public long H;
    public long I;
    public int J;
    public long K;
    public int L;
    public final boolean f;
    public final c5.f.a g;
    public final com.google.android.exoplayer2.source.dash.a.a h;
    public final i4.g i;
    public final com.google.android.exoplayer2.drm.a<?> j;
    public final n k;
    public final long l;
    public final boolean m;
    public final b0.a n;
    public final com.google.android.exoplayer2.upstream.e.a<? extends m4.b> o;
    public final e p;
    public final Object q;
    public final SparseArray<com.google.android.exoplayer2.source.dash.b> r;
    public final Runnable s;
    public final Runnable t;
    public final com.google.android.exoplayer2.source.dash.d.b u;
    public final o v;

    @Nullable
    public final Object w;
    public c5.f x;
    public Loader y;

    @Nullable
    public q z;

    public static final class Factory {
        public final com.google.android.exoplayer2.source.dash.a.a a;

        @Nullable
        public final c5.f.a b;
        public com.google.android.exoplayer2.drm.a<?> c;

        @Nullable
        public com.google.android.exoplayer2.upstream.e.a<? extends m4.b> d;

        @Nullable
        public List<StreamKey> e;
        public i4.g f;
        public n g;
        public long h;
        public boolean i;
        public boolean j;

        @Nullable
        public Object k;

        public Factory(c5.f.a aVar) {
            this(new com.google.android.exoplayer2.source.dash.c.a(aVar), aVar);
        }

        public Factory(com.google.android.exoplayer2.source.dash.a.a aVar, @Nullable c5.f.a aVar2) {
            this.a = (com.google.android.exoplayer2.source.dash.a.a) e5.a.e(aVar);
            this.b = aVar2;
            this.c = com.google.android.exoplayer2.drm.a.a();
            this.g = new com.google.android.exoplayer2.upstream.d();
            this.h = 30000L;
            this.f = new j();
        }

        public DashMediaSource a(Uri uri) {
            this.j = true;
            if (this.d == null) {
                this.d = new m4.c();
            }
            List<StreamKey> list = this.e;
            if (list != null) {
                this.d = new f4.e(this.d, list);
            }
            return new DashMediaSource(null, (Uri) e5.a.e(uri), this.b, this.d, this.a, this.f, this.c, this.g, this.h, this.i, this.k);
        }

        @Deprecated
        public Factory b(long j) {
            return j == -1 ? c(30000L, false) : c(j, true);
        }

        public Factory c(long j, boolean z) {
            e5.a.f(!this.j);
            this.h = j;
            this.i = z;
            return this;
        }

        public Factory d(n nVar) {
            e5.a.f(!this.j);
            this.g = nVar;
            return this;
        }

        @Deprecated
        public Factory e(int i) {
            return d(new com.google.android.exoplayer2.upstream.d(i));
        }
    }

    public static final class b extends u0 {
        public final long b;
        public final long c;
        public final int d;
        public final long e;
        public final long f;
        public final long g;
        public final m4.b h;

        @Nullable
        public final Object i;

        public int p() {
            return 1;
        }

        public static boolean t(m4.b bVar) {
            return bVar.d && bVar.e != -9223372036854775807L && bVar.b == -9223372036854775807L;
        }

        public int b(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.d) >= 0 && iIntValue < i()) {
                return iIntValue;
            }
            return -1;
        }

        public int i() {
            return this.h.d();
        }

        public u0.c o(int i, u0.c cVar, long j) {
            e5.a.c(i, 0, 1);
            long jS = s(j);
            Object obj = u0.c.n;
            Object obj2 = this.i;
            m4.b bVar = this.h;
            return cVar.e(obj, obj2, bVar, this.b, this.c, true, t(bVar), this.h.d, jS, this.f, 0, i() - 1, this.e);
        }

        public final long s(long j) {
            l4.c cVarB;
            long j2 = this.g;
            if (!t(this.h)) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f) {
                    return -9223372036854775807L;
                }
            }
            long j3 = this.e + j2;
            long jF = this.h.f(0);
            int i = 0;
            while (i < this.h.d() - 1 && j3 >= jF) {
                j3 -= jF;
                i++;
                jF = this.h.f(i);
            }
            m4.f fVarC = this.h.c(i);
            int iA = fVarC.a(2);
            return (iA == -1 || (cVarB = ((m4.i) ((m4.a) fVarC.c.get(iA)).c.get(0)).b()) == null || cVarB.getSegmentCount(jF) == 0) ? j2 : (j2 + cVarB.getTimeUs(cVarB.getSegmentNum(j3, jF))) - j3;
        }

        public b(long j, long j2, int i, long j3, long j4, long j5, m4.b bVar, @Nullable Object obj) {
            this.b = j;
            this.c = j2;
            this.d = i;
            this.e = j3;
            this.f = j4;
            this.g = j5;
            this.h = bVar;
            this.i = obj;
        }

        public u0.b g(int i, u0.b bVar, boolean z) {
            String str;
            e5.a.c(i, 0, i());
            Integer numValueOf = null;
            if (z) {
                str = this.h.c(i).a;
            } else {
                str = null;
            }
            if (z) {
                numValueOf = Integer.valueOf(this.d + i);
            }
            return bVar.o(str, numValueOf, 0, this.h.f(i), j3.j.a(this.h.c(i).b - this.h.c(0).b) - this.e);
        }

        public Object m(int i) {
            e5.a.c(i, 0, i());
            return Integer.valueOf(this.d + i);
        }
    }

    public final class c implements com.google.android.exoplayer2.source.dash.d.b {
        public c() {
        }

        public void onDashManifestPublishTimeExpired(long j) {
            DashMediaSource.this.C(j);
        }

        public void onDashManifestRefreshRequested() {
            DashMediaSource.this.D();
        }
    }

    public static final class d implements com.google.android.exoplayer2.upstream.e.a<Long> {
        public static final Pattern a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Long parse(Uri uri, InputStream inputStream) throws IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8"))).readLine();
            try {
                Matcher matcher = a.matcher(line);
                if (!matcher.matches()) {
                    throw new ParserException("Couldn't parse timestamp: " + line);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j2 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j * ((((j2 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60) * 1000);
                }
                return Long.valueOf(time);
            } catch (ParseException e) {
                throw new ParserException(e);
            }
        }
    }

    public final class e implements Loader.b<com.google.android.exoplayer2.upstream.e<m4.b>> {
        public e() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void e(com.google.android.exoplayer2.upstream.e<m4.b> eVar, long j, long j2, boolean z) {
            DashMediaSource.this.E(eVar, j, j2);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void g(com.google.android.exoplayer2.upstream.e<m4.b> eVar, long j, long j2) {
            DashMediaSource.this.F(eVar, j, j2);
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public Loader.c l(com.google.android.exoplayer2.upstream.e<m4.b> eVar, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.G(eVar, j, j2, iOException, i);
        }
    }

    public final class f implements o {
        public f() {
        }

        public final void a() throws IOException {
            if (DashMediaSource.this.A != null) {
                throw DashMediaSource.this.A;
            }
        }

        public void maybeThrowError() throws IOException {
            DashMediaSource.this.y.maybeThrowError();
            a();
        }
    }

    public static final class g {
        public final boolean a;
        public final long b;
        public final long c;

        /* JADX WARN: Code duplicated, block: B:19:0x0040 */
        public static g a(m4.f fVar, long j) {
            boolean z;
            boolean z2;
            long jMin;
            int size = fVar.c.size();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    z = false;
                    break;
                }
                int i3 = ((m4.a) fVar.c.get(i2)).b;
                if (i3 == 1 || i3 == 2) {
                    z = true;
                    break;
                }
                i2++;
            }
            long j2 = Long.MAX_VALUE;
            int i4 = 0;
            boolean zIsExplicit = false;
            boolean z3 = false;
            long jMax = 0;
            while (i4 < size) {
                m4.a aVar = (m4.a) fVar.c.get(i4);
                if (z && aVar.b == 3) {
                    z2 = z;
                    jMin = j2;
                } else {
                    l4.c cVarB = ((m4.i) aVar.c.get(i)).b();
                    if (cVarB == null) {
                        return new g(true, 0L, j);
                    }
                    zIsExplicit |= cVarB.isExplicit();
                    int segmentCount = cVarB.getSegmentCount(j);
                    if (segmentCount == 0) {
                        z2 = z;
                        jMin = 0;
                        jMax = 0;
                        z3 = true;
                    } else if (z3) {
                        z2 = z;
                        jMin = j2;
                    } else {
                        z2 = z;
                        long firstSegmentNum = cVarB.getFirstSegmentNum();
                        long j3 = j2;
                        jMax = Math.max(jMax, cVarB.getTimeUs(firstSegmentNum));
                        if (segmentCount != -1) {
                            long j4 = (firstSegmentNum + ((long) segmentCount)) - 1;
                            jMin = Math.min(j3, cVarB.getTimeUs(j4) + cVarB.getDurationUs(j4, j));
                        } else {
                            jMin = j3;
                        }
                    }
                }
                i4++;
                j2 = jMin;
                z = z2;
                i = 0;
            }
            return new g(zIsExplicit, jMax, j2);
        }

        public g(boolean z, long j, long j2) {
            this.a = z;
            this.b = j;
            this.c = j2;
        }
    }

    public final class h implements Loader.b<com.google.android.exoplayer2.upstream.e<Long>> {
        public h() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void e(com.google.android.exoplayer2.upstream.e<Long> eVar, long j, long j2, boolean z) {
            DashMediaSource.this.E(eVar, j, j2);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void g(com.google.android.exoplayer2.upstream.e<Long> eVar, long j, long j2) {
            DashMediaSource.this.H(eVar, j, j2);
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public Loader.c l(com.google.android.exoplayer2.upstream.e<Long> eVar, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.I(eVar, j, j2, iOException);
        }
    }

    public static final class i implements com.google.android.exoplayer2.upstream.e.a<Long> {
        public i() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Long parse(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(h0.m0(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        L(false);
    }

    public void E(com.google.android.exoplayer2.upstream.e<?> eVar, long j, long j2) {
        this.n.x(eVar.a, eVar.d(), eVar.b(), eVar.b, j, j2, eVar.a());
    }

    public void H(com.google.android.exoplayer2.upstream.e<Long> eVar, long j, long j2) {
        this.n.A(eVar.a, eVar.d(), eVar.b(), eVar.b, j, j2, eVar.a());
        K(((Long) eVar.c()).longValue() - j);
    }

    public Loader.c I(com.google.android.exoplayer2.upstream.e<Long> eVar, long j, long j2, IOException iOException) {
        this.n.D(eVar.a, eVar.d(), eVar.b(), eVar.b, j, j2, eVar.a(), iOException, true);
        J(iOException);
        return Loader.f;
    }

    public void u() {
        this.F = false;
        this.x = null;
        Loader loader = this.y;
        if (loader != null) {
            loader.k();
            this.y = null;
        }
        this.G = 0L;
        this.H = 0L;
        this.E = this.f ? this.E : null;
        this.D = this.C;
        this.A = null;
        Handler handler = this.B;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.B = null;
        }
        this.I = 0L;
        this.J = 0;
        this.K = -9223372036854775807L;
        this.L = 0;
        this.r.clear();
        this.j.release();
    }

    static {
        d0.a("goog.exo.dash");
    }

    public DashMediaSource(@Nullable m4.b bVar, @Nullable Uri uri, @Nullable c5.f.a aVar, @Nullable com.google.android.exoplayer2.upstream.e.a<? extends m4.b> aVar2, com.google.android.exoplayer2.source.dash.a.a aVar3, i4.g gVar, com.google.android.exoplayer2.drm.a<?> aVar4, n nVar, long j, boolean z, @Nullable Object obj) {
        this.C = uri;
        this.E = bVar;
        this.D = uri;
        this.g = aVar;
        this.o = aVar2;
        this.h = aVar3;
        this.j = aVar4;
        this.k = nVar;
        this.l = j;
        this.m = z;
        this.i = gVar;
        this.w = obj;
        boolean z2 = bVar != null;
        this.f = z2;
        this.n = n(null);
        this.q = new Object();
        this.r = new SparseArray<>();
        this.u = new c();
        this.K = -9223372036854775807L;
        if (!z2) {
            this.p = new e();
            this.v = new f();
            this.s = new l4.a(this);
            this.t = new l4.b(this);
            return;
        }
        e5.a.f(!bVar.d);
        this.p = null;
        this.s = null;
        this.t = null;
        this.v = new o.a();
    }

    public final long A() {
        return this.I != 0 ? j3.j.a(SystemClock.elapsedRealtime() + this.I) : j3.j.a(System.currentTimeMillis());
    }

    public void C(long j) {
        long j2 = this.K;
        if (j2 == -9223372036854775807L || j2 < j) {
            this.K = j;
        }
    }

    public void D() {
        this.B.removeCallbacks(this.t);
        R();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0098 */
    /* JADX WARN: Code duplicated, block: B:26:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:29:0x00b8 */
    public void F(com.google.android.exoplayer2.upstream.e<m4.b> eVar, long j, long j2) {
        m mVar;
        boolean z;
        int i2;
        this.n.A(eVar.a, eVar.d(), eVar.b(), eVar.b, j, j2, eVar.a());
        m4.b bVar = (m4.b) eVar.c();
        m4.b bVar2 = this.E;
        int iD = bVar2 == null ? 0 : bVar2.d();
        long j3 = bVar.c(0).b;
        int i3 = 0;
        while (i3 < iD && this.E.c(i3).b < j3) {
            i3++;
        }
        if (bVar.d) {
            if (iD - i3 > bVar.d()) {
                k.h("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j4 = this.K;
                if (j4 == -9223372036854775807L || bVar.h * 1000 > j4) {
                    z = false;
                } else {
                    k.h("DashMediaSource", "Loaded stale dynamic manifest: " + bVar.h + ", " + this.K);
                }
                if (z) {
                    i2 = this.J;
                    this.J = i2 + 1;
                    if (i2 < this.k.getMinimumLoadableRetryCount(eVar.b)) {
                        P(z());
                        return;
                    } else {
                        this.A = new DashManifestStaleException();
                        return;
                    }
                }
                this.J = 0;
            }
            z = true;
            if (z) {
                i2 = this.J;
                this.J = i2 + 1;
                if (i2 < this.k.getMinimumLoadableRetryCount(eVar.b)) {
                    P(z());
                    return;
                } else {
                    this.A = new DashManifestStaleException();
                    return;
                }
            }
            this.J = 0;
        }
        this.E = bVar;
        this.F = bVar.d & this.F;
        this.G = j - j2;
        this.H = j;
        synchronized (this.q) {
            if (eVar.a.a == this.D) {
                Uri uriD = this.E.j;
                if (uriD == null) {
                    uriD = eVar.d();
                }
                this.D = uriD;
            }
        }
        if (iD != 0) {
            this.L += i3;
            L(true);
            return;
        }
        m4.b bVar3 = this.E;
        if (!bVar3.d || (mVar = bVar3.i) == null) {
            L(true);
        } else {
            M(mVar);
        }
    }

    public Loader.c G(com.google.android.exoplayer2.upstream.e<m4.b> eVar, long j, long j2, IOException iOException, int i2) {
        long jB = this.k.b(4, j2, iOException, i2);
        Loader.c cVarG = jB == -9223372036854775807L ? Loader.g : Loader.g(false, jB);
        this.n.D(eVar.a, eVar.d(), eVar.b(), eVar.b, j, j2, eVar.a(), iOException, !cVarG.c());
        return cVarG;
    }

    public final void J(IOException iOException) {
        k.d("DashMediaSource", "Failed to resolve UtcTiming element.", iOException);
        L(true);
    }

    public final void K(long j) {
        this.I = j;
        L(true);
    }

    public final void L(boolean z) {
        boolean z2;
        long j;
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            int iKeyAt = this.r.keyAt(i2);
            if (iKeyAt >= this.L) {
                this.r.valueAt(i2).B(this.E, iKeyAt - this.L);
            }
        }
        int iD = this.E.d() - 1;
        g gVarA = g.a(this.E.c(0), this.E.f(0));
        g gVarA2 = g.a(this.E.c(iD), this.E.f(iD));
        long jMax = gVarA.b;
        long jMin = gVarA2.c;
        if (!this.E.d || gVarA2.a) {
            z2 = false;
        } else {
            jMin = Math.min((A() - j3.j.a(this.E.a)) - j3.j.a(this.E.c(iD).b), jMin);
            long j2 = this.E.f;
            if (j2 != -9223372036854775807L) {
                long jA = jMin - j3.j.a(j2);
                while (jA < 0 && iD > 0) {
                    iD--;
                    jA += this.E.f(iD);
                }
                jMax = iD == 0 ? Math.max(jMax, jA) : this.E.f(0);
            }
            z2 = true;
        }
        long j3 = jMax;
        long jF = jMin - j3;
        for (int i3 = 0; i3 < this.E.d() - 1; i3++) {
            jF += this.E.f(i3);
        }
        m4.b bVar = this.E;
        if (bVar.d) {
            long j4 = this.l;
            if (!this.m) {
                long j5 = bVar.g;
                if (j5 != -9223372036854775807L) {
                    j4 = j5;
                }
            }
            long jA2 = jF - j3.j.a(j4);
            if (jA2 < 5000000) {
                jA2 = Math.min(5000000L, jF / 2);
            }
            j = jA2;
        } else {
            j = 0;
        }
        m4.b bVar2 = this.E;
        long j6 = bVar2.a;
        long jB = j6 != -9223372036854775807L ? j6 + bVar2.c(0).b + j3.j.b(j3) : -9223372036854775807L;
        m4.b bVar3 = this.E;
        t(new b(bVar3.a, jB, this.L, j3, jF, j, bVar3, this.w));
        if (this.f) {
            return;
        }
        this.B.removeCallbacks(this.t);
        if (z2) {
            this.B.postDelayed(this.t, 5000L);
        }
        if (this.F) {
            R();
            return;
        }
        if (z) {
            m4.b bVar4 = this.E;
            if (bVar4.d) {
                long j7 = bVar4.e;
                if (j7 != -9223372036854775807L) {
                    P(Math.max(0L, (this.G + (j7 != 0 ? j7 : 5000L)) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    public final void M(m mVar) {
        String str = mVar.a;
        if (h0.c(str, "urn:mpeg:dash:utc:direct:2014") || h0.c(str, "urn:mpeg:dash:utc:direct:2012")) {
            N(mVar);
            return;
        }
        if (h0.c(str, "urn:mpeg:dash:utc:http-iso:2014") || h0.c(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            O(mVar, new d());
        } else if (h0.c(str, "urn:mpeg:dash:utc:http-xsdate:2014") || h0.c(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            O(mVar, new i());
        } else {
            J(new IOException("Unsupported UTC timing scheme"));
        }
    }

    public final void N(m mVar) {
        try {
            K(h0.m0(mVar.b) - this.H);
        } catch (ParserException e2) {
            J(e2);
        }
    }

    public final void O(m mVar, com.google.android.exoplayer2.upstream.e.a<Long> aVar) {
        Q(new com.google.android.exoplayer2.upstream.e(this.x, Uri.parse(mVar.b), 5, aVar), new h(), 1);
    }

    public final void P(long j) {
        this.B.postDelayed(this.s, j);
    }

    public final <T> void Q(com.google.android.exoplayer2.upstream.e<T> eVar, Loader.b<com.google.android.exoplayer2.upstream.e<T>> bVar, int i2) {
        this.n.G(eVar.a, eVar.b, this.y.m(eVar, bVar, i2));
    }

    public final void R() {
        Uri uri;
        this.B.removeCallbacks(this.s);
        if (this.y.h()) {
            return;
        }
        if (this.y.i()) {
            this.F = true;
            return;
        }
        synchronized (this.q) {
            uri = this.D;
        }
        this.F = false;
        Q(new com.google.android.exoplayer2.upstream.e(this.x, uri, 4, this.o), this.p, this.k.getMinimumLoadableRetryCount(4));
    }

    public void a(i4.q qVar) {
        com.google.android.exoplayer2.source.dash.b bVar = (com.google.android.exoplayer2.source.dash.b) qVar;
        bVar.x();
        this.r.remove(bVar.a);
    }

    @Nullable
    public Object getTag() {
        return this.w;
    }

    public i4.q h(r.a aVar, c5.b bVar, long j) {
        int iIntValue = ((Integer) aVar.a).intValue() - this.L;
        com.google.android.exoplayer2.source.dash.b bVar2 = new com.google.android.exoplayer2.source.dash.b(this.L + iIntValue, this.E, iIntValue, this.h, this.z, this.j, this.k, o(aVar, this.E.c(iIntValue).b), this.I, this.v, bVar, this.i, this.u);
        this.r.put(bVar2.a, bVar2);
        return bVar2;
    }

    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.v.maybeThrowError();
    }

    public void s(@Nullable q qVar) {
        this.z = qVar;
        this.j.prepare();
        if (this.f) {
            L(false);
            return;
        }
        this.x = this.g.createDataSource();
        this.y = new Loader("Loader:DashMediaSource");
        this.B = new Handler();
        R();
    }

    public final long z() {
        return Math.min((this.J - 1) * 1000, 5000);
    }
}
