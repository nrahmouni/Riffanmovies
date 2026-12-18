package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import c5.n;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.e;
import i4.b0;
import j3.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DefaultHlsPlaylistTracker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a implements HlsPlaylistTracker, Loader.b<e<o4.d>> {
    public static final HlsPlaylistTracker.a q = new o4.b();
    public final n4.e a;
    public final o4.e b;
    public final n c;
    public final HashMap<Uri, RunnableC0000a> d;
    public final List<HlsPlaylistTracker.b> e;
    public final double f;

    @Nullable
    public e.a<o4.d> g;

    @Nullable
    public b0.a h;

    @Nullable
    public Loader i;

    @Nullable
    public Handler j;

    @Nullable
    public HlsPlaylistTracker.c k;

    @Nullable
    public b l;

    @Nullable
    public Uri m;

    @Nullable
    public c n;
    public boolean o;
    public long p;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.hls.playlist.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultHlsPlaylistTracker.java */
    public final class RunnableC0000a implements Loader.b<e<o4.d>>, Runnable {
        public final Uri a;
        public final Loader b = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");
        public final e<o4.d> c;

        @Nullable
        public c d;
        public long e;
        public long f;
        public long g;
        public long h;
        public boolean i;
        public IOException j;

        /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
        public void e(e<o4.d> eVar, long j, long j2, boolean z) {
            a.this.h.x(eVar.a, eVar.d(), eVar.b(), 4, j, j2, eVar.a());
        }

        /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
        public void g(e<o4.d> eVar, long j, long j2) {
            o4.d dVar = (o4.d) eVar.c();
            if (!(dVar instanceof c)) {
                this.j = new ParserException("Loaded playlist has unexpected type.");
            } else {
                s((c) dVar, j2);
                a.this.h.A(eVar.a, eVar.d(), eVar.b(), 4, j, j2, eVar.a());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.i = false;
            n();
        }

        public RunnableC0000a(Uri uri) {
            this.a = uri;
            this.c = new e<>(a.this.a.createDataSource(4), uri, 4, a.this.g);
        }

        @Nullable
        public c h() {
            return this.d;
        }

        public boolean i() {
            int i;
            if (this.d == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, j.b(this.d.p));
            c cVar = this.d;
            return cVar.l || (i = cVar.d) == 2 || i == 1 || this.e + jMax > jElapsedRealtime;
        }

        public void m() {
            this.h = 0L;
            if (this.i || this.b.i() || this.b.h()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.g) {
                n();
            } else {
                this.i = true;
                a.this.j.postDelayed(this, this.g - jElapsedRealtime);
            }
        }

        public final void n() {
            long jM = this.b.m(this.c, this, a.this.c.getMinimumLoadableRetryCount(this.c.b));
            b0.a aVar = a.this.h;
            e<o4.d> eVar = this.c;
            aVar.G(eVar.a, eVar.b, jM);
        }

        public void o() throws IOException {
            this.b.maybeThrowError();
            IOException iOException = this.j;
            if (iOException != null) {
                throw iOException;
            }
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public Loader.c l(e<o4.d> eVar, long j, long j2, IOException iOException, int i) {
            Loader.c cVarG;
            long jA = a.this.c.a(eVar.b, j2, iOException, i);
            boolean z = jA != -9223372036854775807L;
            boolean zF = a.this.A(this.a, jA) || !z;
            if (z) {
                zF |= f(jA);
            }
            if (zF) {
                long jB = a.this.c.b(eVar.b, j2, iOException, i);
                cVarG = jB != -9223372036854775807L ? Loader.g(false, jB) : Loader.g;
            } else {
                cVarG = Loader.f;
            }
            a.this.h.D(eVar.a, eVar.d(), eVar.b(), 4, j, j2, eVar.a(), iOException, !cVarG.c());
            return cVarG;
        }

        public final void s(c cVar, long j) {
            c cVar2 = this.d;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.e = jElapsedRealtime;
            c cVarU = a.this.u(cVar2, cVar);
            this.d = cVarU;
            if (cVarU != cVar2) {
                this.j = null;
                this.f = jElapsedRealtime;
                a.this.E(this.a, cVarU);
            } else if (!cVarU.l) {
                long size = cVar.i + ((long) cVar.o.size());
                c cVar3 = this.d;
                if (size < cVar3.i) {
                    this.j = new HlsPlaylistTracker.PlaylistResetException(this.a);
                    a.this.A(this.a, -9223372036854775807L);
                } else if (jElapsedRealtime - this.f > j.b(cVar3.k) * a.this.f) {
                    this.j = new HlsPlaylistTracker.PlaylistStuckException(this.a);
                    long jA = a.this.c.a(4, j, this.j, 1);
                    a.this.A(this.a, jA);
                    if (jA != -9223372036854775807L) {
                        f(jA);
                    }
                }
            }
            c cVar4 = this.d;
            this.g = jElapsedRealtime + j.b(cVar4 != cVar2 ? cVar4.k : cVar4.k / 2);
            if (!this.a.equals(a.this.m) || this.d.l) {
                return;
            }
            m();
        }

        public void u() {
            this.b.k();
        }

        public final boolean f(long j) {
            this.h = SystemClock.elapsedRealtime() + j;
            if (this.a.equals(a.this.m) && !a.this.y()) {
                return true;
            }
            return false;
        }
    }

    public a(n4.e eVar, n nVar, o4.e eVar2) {
        this(eVar, nVar, eVar2, 3.5d);
    }

    /* JADX INFO: renamed from: B, reason: from bridge method before code generation */
    public void e(e<o4.d> eVar, long j, long j2, boolean z) {
        this.h.x(eVar.a, eVar.d(), eVar.b(), 4, j, j2, eVar.a());
    }

    /* JADX INFO: renamed from: C, reason: from bridge method before code generation */
    public void g(e<o4.d> eVar, long j, long j2) {
        o4.d dVar = (o4.d) eVar.c();
        boolean z = dVar instanceof c;
        b bVarD = z ? b.d(dVar.a) : (b) dVar;
        this.l = bVarD;
        this.g = this.b.a(bVarD);
        this.m = ((b.b) bVarD.e.get(0)).a;
        s(bVarD.d);
        RunnableC0000a runnableC0000a = this.d.get(this.m);
        if (z) {
            runnableC0000a.s((c) dVar, j2);
        } else {
            runnableC0000a.m();
        }
        this.h.A(eVar.a, eVar.d(), eVar.b(), 4, j, j2, eVar.a());
    }

    public void stop() {
        this.m = null;
        this.n = null;
        this.l = null;
        this.p = -9223372036854775807L;
        this.i.k();
        this.i = null;
        Iterator<RunnableC0000a> it = this.d.values().iterator();
        while (it.hasNext()) {
            it.next().u();
        }
        this.j.removeCallbacksAndMessages(null);
        this.j = null;
        this.d.clear();
    }

    public a(n4.e eVar, n nVar, o4.e eVar2, double d) {
        this.a = eVar;
        this.b = eVar2;
        this.c = nVar;
        this.f = d;
        this.e = new ArrayList();
        this.d = new HashMap<>();
        this.p = -9223372036854775807L;
    }

    public static c.a t(c cVar, c cVar2) {
        int i = (int) (cVar2.i - cVar.i);
        List list = cVar.o;
        if (i < list.size()) {
            return (c.a) list.get(i);
        }
        return null;
    }

    public final boolean A(Uri uri, long j) {
        int size = this.e.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            z |= !this.e.get(i).b(uri, j);
        }
        return z;
    }

    /* JADX INFO: renamed from: D, reason: from bridge method before code generation */
    public Loader.c l(e<o4.d> eVar, long j, long j2, IOException iOException, int i) {
        long jB = this.c.b(eVar.b, j2, iOException, i);
        boolean z = jB == -9223372036854775807L;
        this.h.D(eVar.a, eVar.d(), eVar.b(), 4, j, j2, eVar.a(), iOException, z);
        return z ? Loader.g : Loader.g(false, jB);
    }

    public final void E(Uri uri, c cVar) {
        if (uri.equals(this.m)) {
            if (this.n == null) {
                this.o = !cVar.l;
                this.p = cVar.f;
            }
            this.n = cVar;
            this.k.f(cVar);
        }
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.get(i).onPlaylistChanged();
        }
    }

    public void a(HlsPlaylistTracker.b bVar) {
        this.e.remove(bVar);
    }

    @Nullable
    public b b() {
        return this.l;
    }

    public void c(Uri uri, b0.a aVar, HlsPlaylistTracker.c cVar) {
        this.j = new Handler();
        this.h = aVar;
        this.k = cVar;
        e eVar = new e(this.a.createDataSource(4), uri, 4, this.b.createPlaylistParser());
        e5.a.f(this.i == null);
        Loader loader = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        this.i = loader;
        aVar.G(eVar.a, eVar.b, loader.m(eVar, this, this.c.getMinimumLoadableRetryCount(eVar.b)));
    }

    public void d(HlsPlaylistTracker.b bVar) {
        this.e.add(bVar);
    }

    public long getInitialStartTimeUs() {
        return this.p;
    }

    @Nullable
    public c getPlaylistSnapshot(Uri uri, boolean z) {
        c cVarH = this.d.get(uri).h();
        if (cVarH != null && z) {
            z(uri);
        }
        return cVarH;
    }

    public boolean isLive() {
        return this.o;
    }

    public boolean isSnapshotValid(Uri uri) {
        return this.d.get(uri).i();
    }

    public void maybeThrowPlaylistRefreshError(Uri uri) throws IOException {
        this.d.get(uri).o();
    }

    public void maybeThrowPrimaryPlaylistRefreshError() throws IOException {
        Loader loader = this.i;
        if (loader != null) {
            loader.maybeThrowError();
        }
        Uri uri = this.m;
        if (uri != null) {
            maybeThrowPlaylistRefreshError(uri);
        }
    }

    public void refreshPlaylist(Uri uri) {
        this.d.get(uri).m();
    }

    public final int v(c cVar, c cVar2) {
        c.a aVarT;
        if (cVar2.g) {
            return cVar2.h;
        }
        c cVar3 = this.n;
        int i = cVar3 != null ? cVar3.h : 0;
        return (cVar == null || (aVarT = t(cVar, cVar2)) == null) ? i : (cVar.h + aVarT.e) - ((c.a) cVar2.o.get(0)).e;
    }

    public final long w(c cVar, c cVar2) {
        if (cVar2.m) {
            return cVar2.f;
        }
        c cVar3 = this.n;
        long j = cVar3 != null ? cVar3.f : 0L;
        if (cVar == null) {
            return j;
        }
        int size = cVar.o.size();
        c.a aVarT = t(cVar, cVar2);
        if (aVarT != null) {
            return cVar.f + aVarT.f;
        }
        return ((long) size) == cVar2.i - cVar.i ? cVar.d() : j;
    }

    public final boolean x(Uri uri) {
        List list = this.l.e;
        for (int i = 0; i < list.size(); i++) {
            if (uri.equals(((b.b) list.get(i)).a)) {
                return true;
            }
        }
        return false;
    }

    public final boolean y() {
        List list = this.l.e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            RunnableC0000a runnableC0000a = this.d.get(((b.b) list.get(i)).a);
            if (jElapsedRealtime > runnableC0000a.h) {
                this.m = runnableC0000a.a;
                runnableC0000a.m();
                return true;
            }
        }
        return false;
    }

    public final void z(Uri uri) {
        if (uri.equals(this.m) || !x(uri)) {
            return;
        }
        c cVar = this.n;
        if (cVar == null || !cVar.l) {
            this.m = uri;
            this.d.get(uri).m();
        }
    }

    public final void s(List<Uri> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri = list.get(i);
            this.d.put(uri, new RunnableC0000a(uri));
        }
    }

    public final c u(c cVar, c cVar2) {
        if (!cVar2.e(cVar)) {
            if (cVar2.l) {
                return cVar.c();
            }
            return cVar;
        }
        return cVar2.b(w(cVar, cVar2), v(cVar, cVar2));
    }
}
