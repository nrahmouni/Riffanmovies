package k4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: MediaChunk.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class l extends d {
    public final long i;

    public l(c5.f fVar, c5.h hVar, Format format, int i, @Nullable Object obj, long j, long j2, long j3) {
        super(fVar, hVar, 1, format, i, obj, j, j2);
        e5.a.e(format);
        this.i = j3;
    }

    public abstract boolean f();

    public long e() {
        long j = this.i;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }
}
