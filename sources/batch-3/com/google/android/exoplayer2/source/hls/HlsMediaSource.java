package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import c5.n;
import c5.q;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.d;
import i4.b;
import i4.g;
import i4.j;
import i4.l0;
import i4.r;
import j3.d0;
import java.io.IOException;
import java.util.List;
import n4.e;
import n4.f;
import n4.i;
import o4.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class HlsMediaSource extends b implements HlsPlaylistTracker.c {
    public final f f;
    public final Uri g;
    public final e h;
    public final g i;
    public final com.google.android.exoplayer2.drm.a<?> j;
    public final n k;
    public final boolean l;
    public final int m;
    public final boolean n;
    public final HlsPlaylistTracker o;

    @Nullable
    public final Object p;

    @Nullable
    public q q;

    public static final class Factory {
        public final e a;
        public f b;
        public o4.e c;

        @Nullable
        public List<StreamKey> d;
        public HlsPlaylistTracker.a e;
        public g f;
        public com.google.android.exoplayer2.drm.a<?> g;
        public n h;
        public boolean i;
        public int j;
        public boolean k;
        public boolean l;

        @Nullable
        public Object m;

        public Factory(c5.f.a aVar) {
            this(new n4.b(aVar));
        }

        public Factory(e eVar) {
            this.a = (e) e5.a.e(eVar);
            this.c = new o4.a();
            this.e = com.google.android.exoplayer2.source.hls.playlist.a.q;
            this.b = f.a;
            this.g = com.google.android.exoplayer2.drm.a.a();
            this.h = new d();
            this.f = new j();
            this.j = 1;
        }

        public HlsMediaSource a(Uri uri) {
            this.l = true;
            List<StreamKey> list = this.d;
            if (list != null) {
                this.c = new c(this.c, list);
            }
            e eVar = this.a;
            f fVar = this.b;
            g gVar = this.f;
            com.google.android.exoplayer2.drm.a<?> aVar = this.g;
            n nVar = this.h;
            return new HlsMediaSource(uri, eVar, fVar, gVar, aVar, nVar, this.e.a(eVar, nVar, this.c), this.i, this.j, this.k, this.m);
        }

        public Factory b(boolean z) {
            e5.a.f(!this.l);
            this.i = z;
            return this;
        }

        public Factory c(f fVar) {
            e5.a.f(!this.l);
            this.b = (f) e5.a.e(fVar);
            return this;
        }

        @Deprecated
        public Factory d(int i) {
            e5.a.f(!this.l);
            this.h = new d(i);
            return this;
        }
    }

    public i4.q h(r.a aVar, c5.b bVar, long j) {
        return new i(this.f, this.o, this.h, this.q, this.j, this.k, n(aVar), bVar, this.i, this.l, this.m, this.n);
    }

    static {
        d0.a("goog.exo.hls");
    }

    public HlsMediaSource(Uri uri, e eVar, f fVar, g gVar, com.google.android.exoplayer2.drm.a<?> aVar, n nVar, HlsPlaylistTracker hlsPlaylistTracker, boolean z, int i, boolean z2, @Nullable Object obj) {
        this.g = uri;
        this.h = eVar;
        this.f = fVar;
        this.i = gVar;
        this.j = aVar;
        this.k = nVar;
        this.o = hlsPlaylistTracker;
        this.l = z;
        this.m = i;
        this.n = z2;
        this.p = obj;
    }

    public void a(i4.q qVar) {
        ((i) qVar).o();
    }

    public void f(com.google.android.exoplayer2.source.hls.playlist.c cVar) {
        l0 l0Var;
        long j;
        long jB = cVar.m ? j3.j.b(cVar.f) : -9223372036854775807L;
        int i = cVar.d;
        long j2 = (i == 2 || i == 1) ? jB : -9223372036854775807L;
        long j3 = cVar.e;
        n4.g gVar = new n4.g((com.google.android.exoplayer2.source.hls.playlist.b) e5.a.e(this.o.b()), cVar);
        if (this.o.isLive()) {
            long initialStartTimeUs = cVar.f - this.o.getInitialStartTimeUs();
            long j4 = cVar.l ? initialStartTimeUs + cVar.p : -9223372036854775807L;
            List list = cVar.o;
            if (j3 != -9223372036854775807L) {
                j = j3;
            } else if (list.isEmpty()) {
                j = 0;
            } else {
                int iMax = Math.max(0, list.size() - 3);
                long j5 = cVar.p - (cVar.k * 2);
                while (iMax > 0 && ((com.google.android.exoplayer2.source.hls.playlist.c.a) list.get(iMax)).f > j5) {
                    iMax--;
                }
                j = ((com.google.android.exoplayer2.source.hls.playlist.c.a) list.get(iMax)).f;
            }
            l0Var = new l0(j2, jB, j4, cVar.p, initialStartTimeUs, j, true, !cVar.l, true, gVar, this.p);
        } else {
            long j6 = j3 == -9223372036854775807L ? 0L : j3;
            long j7 = cVar.p;
            l0Var = new l0(j2, jB, j7, j7, 0L, j6, true, false, false, gVar, this.p);
        }
        t(l0Var);
    }

    @Nullable
    public Object getTag() {
        return this.p;
    }

    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.o.maybeThrowPrimaryPlaylistRefreshError();
    }

    public void s(@Nullable q qVar) {
        this.q = qVar;
        this.j.prepare();
        this.o.c(this.g, n(null), this);
    }

    public void u() {
        this.o.stop();
        this.j.release();
    }
}
