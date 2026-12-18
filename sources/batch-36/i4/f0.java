package i4;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: ProgressiveMediaSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f0 extends b implements e0.c {
    public final Uri f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c5.f.a f28g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o3.k f29h;
    public final com.google.android.exoplayer2.drm.a<?> i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c5.n f30j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final String f31k;
    public final int l;

    @Nullable
    public final Object m;
    public long n = -9223372036854775807L;
    public boolean o;
    public boolean p;

    @Nullable
    public c5.q q;

    public void maybeThrowSourceInfoRefreshError() throws IOException {
    }

    public void a(q qVar) {
        ((e0) qVar).N();
    }

    @Nullable
    public Object getTag() {
        return this.m;
    }

    public q h(r.a aVar, c5.b bVar, long j2) {
        c5.f fVarCreateDataSource = this.f28g.createDataSource();
        c5.q qVar = this.q;
        if (qVar != null) {
            fVarCreateDataSource.a(qVar);
        }
        return new e0(this.f, fVarCreateDataSource, this.f29h.createExtractors(), this.i, this.f30j, n(aVar), this, bVar, this.f31k, this.l);
    }

    public void s(@Nullable c5.q qVar) {
        this.q = qVar;
        this.i.prepare();
        v(this.n, this.o, this.p);
    }

    public void u() {
        this.i.release();
    }

    public final void v(long j2, boolean z, boolean z2) {
        this.n = j2;
        this.o = z;
        this.p = z2;
        t(new l0(this.n, this.o, false, this.p, null, this.m));
    }

    public f0(Uri uri, c5.f.a aVar, o3.k kVar, com.google.android.exoplayer2.drm.a<?> aVar2, c5.n nVar, @Nullable String str, int i, @Nullable Object obj) {
        this.f = uri;
        this.f28g = aVar;
        this.f29h = kVar;
        this.i = aVar2;
        this.f30j = nVar;
        this.f31k = str;
        this.l = i;
        this.m = obj;
    }

    @Override // i4.e0.c
    public void onSourceInfoRefreshed(long j2, boolean z, boolean z2) {
        if (j2 == -9223372036854775807L) {
            j2 = this.n;
        }
        if (this.n == j2 && this.o == z && this.p == z2) {
            return;
        }
        v(j2, z, z2);
    }
}
