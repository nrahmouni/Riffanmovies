package j3;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: ExoPlayerFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@Deprecated
public final class k {
    @Deprecated
    public static t0 b(Context context, r0 r0Var, a5.d dVar, f0 f0Var, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar, Looper looper) {
        return d(context, r0Var, dVar, f0Var, aVar, new k3.a(e5.b.a), looper);
    }

    @Deprecated
    public static t0 c(Context context, r0 r0Var, a5.d dVar, f0 f0Var, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar, c5.c cVar, k3.a aVar2, Looper looper) {
        return new t0(context, r0Var, dVar, f0Var, aVar, cVar, aVar2, e5.b.a, looper);
    }

    @Deprecated
    public static t0 a(Context context, r0 r0Var, a5.d dVar, f0 f0Var, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar) {
        return b(context, r0Var, dVar, f0Var, aVar, e5.h0.I());
    }

    @Deprecated
    public static t0 d(Context context, r0 r0Var, a5.d dVar, f0 f0Var, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar, k3.a aVar2, Looper looper) {
        return c(context, r0Var, dVar, f0Var, aVar, c5.k.k(context), aVar2, looper);
    }
}
