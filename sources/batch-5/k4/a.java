package k4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: BaseMediaChunk.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a extends l {
    public final long j;
    public final long k;
    public c l;
    public int[] m;

    public a(c5.f fVar, c5.h hVar, Format format, int i, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
        super(fVar, hVar, format, i, obj, j, j2, j5);
        this.j = j3;
        this.k = j4;
    }

    public final int g(int i) {
        return this.m[i];
    }

    public final c h() {
        return this.l;
    }

    public void i(c cVar) {
        this.l = cVar;
        this.m = cVar.a();
    }
}
