package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mkv;

import com.fyber.inneractive.sdk.player.exoplayer2.util.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f {
    public final n a = new n(8);
    public int b;

    public final long a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        int i = 0;
        bVar.a(this.a.a, 0, 1, false);
        int i2 = this.a.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i5 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i5++;
        }
        int i6 = i2 & (~i3);
        bVar.a(this.a.a, 1, i5, false);
        while (i < i5) {
            i++;
            i6 = (this.a.a[i] & 255) + (i6 << 8);
        }
        this.b = i5 + 1 + this.b;
        return i6;
    }
}
