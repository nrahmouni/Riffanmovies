package t3;

import android.util.Pair;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import e5.h0;
import j3.j;
import o3.s;
import o3.t;

/* JADX INFO: compiled from: MlltSeeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b implements f {
    public final long[] a;
    public final long[] b;
    public final long c;

    public static Pair<Long, Long> b(long j, long[] jArr, long[] jArr2) {
        int iH = h0.h(jArr, j, true, true);
        long j2 = jArr[iH];
        long j3 = jArr2[iH];
        int i = iH + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // t3.f
    public long getDataEndPosition() {
        return -1L;
    }

    public boolean isSeekable() {
        return true;
    }

    public static b a(long j, MlltFrame mlltFrame) {
        int length = mlltFrame.e.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j2 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += (long) (mlltFrame.c + mlltFrame.e[i3]);
            j2 += (long) (mlltFrame.d + mlltFrame.f[i3]);
            jArr[i2] = j;
            jArr2[i2] = j2;
        }
        return new b(jArr, jArr2);
    }

    public long getDurationUs() {
        return this.c;
    }

    public s.a getSeekPoints(long j) {
        Pair<Long, Long> pairB = b(j.b(h0.r(j, 0L, this.c)), this.b, this.a);
        return new s.a(new t(j.a(((Long) pairB.first).longValue()), ((Long) pairB.second).longValue()));
    }

    @Override // t3.f
    public long getTimeUs(long j) {
        return j.a(((Long) b(j, this.a, this.b).second).longValue());
    }

    public b(long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j.a(jArr2[jArr2.length - 1]);
    }
}
