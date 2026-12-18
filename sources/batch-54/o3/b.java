package o3;

import e5.h0;
import java.util.Arrays;

/* JADX INFO: compiled from: ChunkIndex.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b implements s {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    @Override // o3.s
    public boolean isSeekable() {
        return true;
    }

    public int a(long j4) {
        return h0.h(this.e, j4, true, true);
    }

    @Override // o3.s
    public long getDurationUs() {
        return this.f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }

    public b(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length > 0) {
            this.f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f = 0L;
        }
    }

    @Override // o3.s
    public s.a getSeekPoints(long j4) {
        int iA = a(j4);
        t tVar = new t(this.e[iA], this.c[iA]);
        if (tVar.a < j4 && iA != this.a - 1) {
            int i = iA + 1;
            return new s.a(tVar, new t(this.e[i], this.c[i]));
        }
        return new s.a(tVar);
    }
}
