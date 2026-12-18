package j3;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;

/* JADX INFO: compiled from: PlaybackInfo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j0 {
    public static final i4.r.a n = new i4.r.a(new Object());
    public final u0 a;
    public final i4.r.a b;
    public final long c;
    public final long d;
    public final int e;

    @Nullable
    public final ExoPlaybackException f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f97g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TrackGroupArray f98h;
    public final a5.e i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i4.r.a f99j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile long f100k;
    public volatile long l;
    public volatile long m;

    public j0(u0 u0Var, i4.r.a aVar, long j2, long j4, int i, @Nullable ExoPlaybackException exoPlaybackException, boolean z, TrackGroupArray trackGroupArray, a5.e eVar, i4.r.a aVar2, long j5, long j6, long j9) {
        this.a = u0Var;
        this.b = aVar;
        this.c = j2;
        this.d = j4;
        this.e = i;
        this.f = exoPlaybackException;
        this.f97g = z;
        this.f98h = trackGroupArray;
        this.i = eVar;
        this.f99j = aVar2;
        this.f100k = j5;
        this.l = j6;
        this.m = j9;
    }

    public static j0 h(long j2, a5.e eVar) {
        u0 u0Var = u0.a;
        i4.r.a aVar = n;
        return new j0(u0Var, aVar, j2, -9223372036854775807L, 1, null, false, TrackGroupArray.d, eVar, aVar, j2, 0L, j2);
    }

    @CheckResult
    public j0 a(boolean z) {
        return new j0(this.a, this.b, this.c, this.d, this.e, this.f, z, this.f98h, this.i, this.f99j, this.f100k, this.l, this.m);
    }

    @CheckResult
    public j0 b(i4.r.a aVar) {
        return new j0(this.a, this.b, this.c, this.d, this.e, this.f, this.f97g, this.f98h, this.i, aVar, this.f100k, this.l, this.m);
    }

    @CheckResult
    public j0 c(i4.r.a aVar, long j2, long j4, long j5) {
        return new j0(this.a, aVar, j2, aVar.b() ? j4 : -9223372036854775807L, this.e, this.f, this.f97g, this.f98h, this.i, this.f99j, this.f100k, j5, j2);
    }

    @CheckResult
    public j0 d(@Nullable ExoPlaybackException exoPlaybackException) {
        return new j0(this.a, this.b, this.c, this.d, this.e, exoPlaybackException, this.f97g, this.f98h, this.i, this.f99j, this.f100k, this.l, this.m);
    }

    @CheckResult
    public j0 e(int i) {
        return new j0(this.a, this.b, this.c, this.d, i, this.f, this.f97g, this.f98h, this.i, this.f99j, this.f100k, this.l, this.m);
    }

    @CheckResult
    public j0 f(u0 u0Var) {
        return new j0(u0Var, this.b, this.c, this.d, this.e, this.f, this.f97g, this.f98h, this.i, this.f99j, this.f100k, this.l, this.m);
    }

    @CheckResult
    public j0 g(TrackGroupArray trackGroupArray, a5.e eVar) {
        return new j0(this.a, this.b, this.c, this.d, this.e, this.f, this.f97g, trackGroupArray, eVar, this.f99j, this.f100k, this.l, this.m);
    }

    public i4.r.a i(boolean z, u0.c cVar, u0.b bVar) {
        if (this.a.q()) {
            return n;
        }
        int iA = this.a.a(z);
        int i = this.a.n(iA, cVar).i;
        int iB = this.a.b(this.b.a);
        long j2 = -1;
        if (iB != -1 && iA == this.a.f(iB, bVar).c) {
            j2 = this.b.d;
        }
        return new i4.r.a(this.a.m(i), j2);
    }
}
