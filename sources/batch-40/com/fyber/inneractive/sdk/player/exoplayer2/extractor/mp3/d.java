package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3;

import com.fyber.inneractive.sdk.player.exoplayer2.util.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d implements b {
    public final long[] a;
    public final long[] b;
    public final long c;

    public final boolean a() {
        return true;
    }

    public final long a(long j) {
        return this.b[z.a(this.a, j, true)];
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3.b
    public final long b(long j) {
        return this.a[z.a(this.b, j, true)];
    }

    public final long c() {
        return this.c;
    }

    public d(long[] jArr, long[] jArr2, long j) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
    }
}
