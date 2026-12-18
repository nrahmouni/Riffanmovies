package i4;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import j3.u0;

/* JADX INFO: compiled from: ExtractorMediaSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@Deprecated
public final class l extends e<Void> {
    public final f0 i;

    /* JADX INFO: compiled from: ExtractorMediaSource.java */
    @Deprecated
    public static final class b {
        public final c5.f.a a;

        @Nullable
        public o3.k b;

        @Nullable
        public String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public Object f138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c5.n f139e = new com.google.android.exoplayer2.upstream.d();
        public int f = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        public boolean g;

        public l a(Uri uri) {
            this.g = true;
            if (this.b == null) {
                this.b = new o3.e();
            }
            return new l(uri, this.a, this.b, this.f139e, this.c, this.f, this.f138d);
        }

        public b b(String str) {
            e5.a.f(!this.g);
            this.c = str;
            return this;
        }

        public b c(o3.k kVar) {
            e5.a.f(!this.g);
            this.b = kVar;
            return this;
        }

        public b d(c5.n nVar) {
            e5.a.f(!this.g);
            this.f139e = nVar;
            return this;
        }

        @Deprecated
        public b e(int i) {
            return d(new com.google.android.exoplayer2.upstream.d(i));
        }

        public b(c5.f.a aVar) {
            this.a = aVar;
        }
    }

    public l(Uri uri, c5.f.a aVar, o3.k kVar, c5.n nVar, @Nullable String str, int i, @Nullable Object obj) {
        this.i = new f0(uri, aVar, kVar, com.google.android.exoplayer2.drm.a.a(), nVar, str, i, obj);
    }

    @Override // i4.r
    public void a(q qVar) {
        this.i.a(qVar);
    }

    @Override // i4.r
    @Nullable
    public Object getTag() {
        return this.i.getTag();
    }

    @Override // i4.r
    public q h(r.a aVar, c5.b bVar, long j) {
        return this.i.h(aVar, bVar, j);
    }

    /* JADX INFO: renamed from: G, reason: from bridge method before code generation */
    public void C(@Nullable Void r1, r rVar, u0 u0Var) {
        t(u0Var);
    }

    @Override // i4.b
    public void s(@Nullable c5.q qVar) {
        super.s(qVar);
        D(null, this.i);
    }
}
