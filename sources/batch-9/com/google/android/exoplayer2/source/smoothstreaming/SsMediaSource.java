package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import c5.f;
import c5.n;
import c5.o;
import c5.q;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.d;
import com.google.android.exoplayer2.upstream.e;
import i4.b0;
import i4.g;
import i4.j;
import i4.l0;
import i4.r;
import j3.d0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SsMediaSource extends i4.b implements Loader.b<e<com.google.android.exoplayer2.source.smoothstreaming.manifest.a>> {
    public final boolean f;
    public final Uri g;
    public final f.a h;
    public final b.a i;
    public final g j;
    public final com.google.android.exoplayer2.drm.a<?> k;
    public final n l;
    public final long m;
    public final b0.a n;
    public final e.a<? extends com.google.android.exoplayer2.source.smoothstreaming.manifest.a> o;
    public final ArrayList<c> p;

    @Nullable
    public final Object q;
    public f r;
    public Loader s;
    public o t;

    @Nullable
    public q u;
    public long v;
    public com.google.android.exoplayer2.source.smoothstreaming.manifest.a w;
    public Handler x;

    public static final class Factory {
        public final b.a a;

        @Nullable
        public final f.a b;

        @Nullable
        public e.a<? extends com.google.android.exoplayer2.source.smoothstreaming.manifest.a> c;

        @Nullable
        public List<StreamKey> d;
        public g e;
        public com.google.android.exoplayer2.drm.a<?> f;
        public n g;
        public long h;
        public boolean i;

        @Nullable
        public Object j;

        public Factory(f.a aVar) {
            this(new com.google.android.exoplayer2.source.smoothstreaming.a.a(aVar), aVar);
        }

        public Factory(b.a aVar, @Nullable f.a aVar2) {
            this.a = (b.a) e5.a.e(aVar);
            this.b = aVar2;
            this.f = com.google.android.exoplayer2.drm.a.a();
            this.g = new d();
            this.h = 30000L;
            this.e = new j();
        }

        public SsMediaSource a(Uri uri) {
            this.i = true;
            if (this.c == null) {
                this.c = new SsManifestParser();
            }
            List<StreamKey> list = this.d;
            if (list != null) {
                this.c = new f4.e(this.c, list);
            }
            return new SsMediaSource(null, (Uri) e5.a.e(uri), this.b, this.c, this.a, this.e, this.f, this.g, this.h, this.j);
        }

        public Factory b(long j) {
            e5.a.f(!this.i);
            this.h = j;
            return this;
        }

        public Factory c(n nVar) {
            e5.a.f(!this.i);
            this.g = nVar;
            return this;
        }

        @Deprecated
        public Factory d(int i) {
            return c(new d(i));
        }
    }

    public void a(i4.q qVar) {
        ((c) qVar).j();
        this.p.remove(qVar);
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public void e(e<com.google.android.exoplayer2.source.smoothstreaming.manifest.a> eVar, long j, long j2, boolean z) {
        this.n.x(eVar.a, eVar.d(), eVar.b(), eVar.b, j, j2, eVar.a());
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public void g(e<com.google.android.exoplayer2.source.smoothstreaming.manifest.a> eVar, long j, long j2) {
        this.n.A(eVar.a, eVar.d(), eVar.b(), eVar.b, j, j2, eVar.a());
        this.w = (com.google.android.exoplayer2.source.smoothstreaming.manifest.a) eVar.c();
        this.v = j - j2;
        z();
        A();
    }

    static {
        d0.a("goog.exo.smoothstreaming");
    }

    public SsMediaSource(@Nullable com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, @Nullable Uri uri, @Nullable f.a aVar2, @Nullable e.a<? extends com.google.android.exoplayer2.source.smoothstreaming.manifest.a> aVar3, b.a aVar4, g gVar, com.google.android.exoplayer2.drm.a<?> aVar5, n nVar, long j, @Nullable Object obj) {
        e5.a.f(aVar == null || !aVar.d);
        this.w = aVar;
        this.g = uri == null ? null : q4.a.a(uri);
        this.h = aVar2;
        this.o = aVar3;
        this.i = aVar4;
        this.j = gVar;
        this.k = aVar5;
        this.l = nVar;
        this.m = j;
        this.n = n(null);
        this.q = obj;
        this.f = aVar != null;
        this.p = new ArrayList<>();
    }

    public final void A() {
        if (this.w.d) {
            this.x.postDelayed(new p4.a(this), Math.max(0L, (this.v + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    public final void B() {
        if (this.s.h()) {
            return;
        }
        e eVar = new e(this.r, this.g, 4, this.o);
        this.n.G(eVar.a, eVar.b, this.s.m(eVar, this, this.l.getMinimumLoadableRetryCount(eVar.b)));
    }

    @Nullable
    public Object getTag() {
        return this.q;
    }

    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.t.maybeThrowError();
    }

    public void s(@Nullable q qVar) {
        this.u = qVar;
        this.k.prepare();
        if (this.f) {
            this.t = new o.a();
            z();
            return;
        }
        this.r = this.h.createDataSource();
        Loader loader = new Loader("Loader:Manifest");
        this.s = loader;
        this.t = loader;
        this.x = new Handler();
        B();
    }

    public void u() {
        this.w = this.f ? this.w : null;
        this.r = null;
        this.v = 0L;
        Loader loader = this.s;
        if (loader != null) {
            loader.k();
            this.s = null;
        }
        Handler handler = this.x;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.x = null;
        }
        this.k.release();
    }

    /* JADX INFO: renamed from: y, reason: from bridge method before code generation */
    public Loader.c l(e<com.google.android.exoplayer2.source.smoothstreaming.manifest.a> eVar, long j, long j2, IOException iOException, int i) {
        long jB = this.l.b(4, j2, iOException, i);
        Loader.c cVarG = jB == -9223372036854775807L ? Loader.g : Loader.g(false, jB);
        this.n.D(eVar.a, eVar.d(), eVar.b(), eVar.b, j, j2, eVar.a(), iOException, !cVarG.c());
        return cVarG;
    }

    public final void z() {
        l0 l0Var;
        for (int i = 0; i < this.p.size(); i++) {
            this.p.get(i).k(this.w);
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MAX_VALUE;
        for (com.google.android.exoplayer2.source.smoothstreaming.manifest.a.b bVar : this.w.f) {
            if (bVar.k > 0) {
                jMax2 = Math.min(jMax2, bVar.e(0));
                jMax = Math.max(jMax, bVar.e(bVar.k - 1) + bVar.c(bVar.k - 1));
            }
        }
        if (jMax2 == Long.MAX_VALUE) {
            long j = this.w.d ? -9223372036854775807L : 0L;
            com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = this.w;
            boolean z = aVar.d;
            l0Var = new l0(j, 0L, 0L, 0L, true, z, z, aVar, this.q);
        } else {
            com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar2 = this.w;
            if (aVar2.d) {
                long j2 = aVar2.h;
                if (j2 != -9223372036854775807L && j2 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j2);
                }
                long j3 = jMax2;
                long j4 = jMax - j3;
                long jA = j4 - j3.j.a(this.m);
                if (jA < 5000000) {
                    jA = Math.min(5000000L, j4 / 2);
                }
                l0Var = new l0(-9223372036854775807L, j4, j3, jA, true, true, true, this.w, this.q);
            } else {
                long j5 = aVar2.g;
                long j6 = j5 != -9223372036854775807L ? j5 : jMax - jMax2;
                l0Var = new l0(jMax2 + j6, j6, jMax2, 0L, true, false, false, this.w, this.q);
            }
        }
        t(l0Var);
    }

    public i4.q h(r.a aVar, c5.b bVar, long j) {
        c cVar = new c(this.w, this.i, this.u, this.j, this.k, this.l, n(aVar), this.t, bVar);
        this.p.add(cVar);
        return cVar;
    }
}
