package io.bidmachine.media3.extractor.mp4;

import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class FixedSampleSizeRechunker {
    private static final int MAX_SAMPLE_SIZE = 8192;

    public static final class Results {
        public final long duration;
        public final int[] flags;
        public final int maximumSize;
        public final long[] offsets;
        public final int[] sizes;
        public final long[] timestamps;

        private Results(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j2) {
            this.offsets = jArr;
            this.sizes = iArr;
            this.maximumSize = i;
            this.timestamps = jArr2;
            this.flags = iArr2;
            this.duration = j2;
        }
    }

    public static Results rechunk(int i, long[] jArr, int[] iArr, long j2) {
        int i2 = MAX_SAMPLE_SIZE / i;
        int iCeilDivide = 0;
        for (int i3 : iArr) {
            iCeilDivide += Util.ceilDivide(i3, i2);
        }
        long[] jArr2 = new long[iCeilDivide];
        int[] iArr2 = new int[iCeilDivide];
        long[] jArr3 = new long[iCeilDivide];
        int[] iArr3 = new int[iCeilDivide];
        int i5 = 0;
        int i6 = 0;
        int iMax = 0;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            int i10 = iArr[i7];
            long j4 = jArr[i7];
            while (i10 > 0) {
                int iMin = Math.min(i2, i10);
                jArr2[i6] = j4;
                int i11 = i * iMin;
                iArr2[i6] = i11;
                iMax = Math.max(iMax, i11);
                jArr3[i6] = ((long) i5) * j2;
                iArr3[i6] = 1;
                j4 += (long) iArr2[i6];
                i5 += iMin;
                i10 -= iMin;
                i6++;
            }
        }
        return new Results(jArr2, iArr2, iMax, jArr3, iArr3, j2 * ((long) i5));
    }

    private FixedSampleSizeRechunker() {
    }
}
