package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mkv;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public final byte[] a = new byte[8];
    public int b;
    public int c;

    public final long a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, boolean z, boolean z2, int i) {
        int i2;
        if (this.b == 0) {
            if (!bVar.b(this.a, 0, 1, z)) {
                return -1L;
            }
            int i3 = this.a[0] & 255;
            int i5 = 0;
            while (true) {
                long[] jArr = d;
                if (i5 >= 8) {
                    i2 = -1;
                    break;
                }
                if ((((long) i3) & jArr[i5]) != 0) {
                    i2 = i5 + 1;
                    break;
                }
                i5++;
            }
            this.c = i2;
            if (i2 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.b = 1;
        }
        int i6 = this.c;
        if (i6 > i) {
            this.b = 0;
            return -2L;
        }
        if (i6 != 1) {
            bVar.b(this.a, 1, i6 - 1, false);
        }
        this.b = 0;
        return a(this.a, this.c, z2);
    }

    public static long a(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }
}
