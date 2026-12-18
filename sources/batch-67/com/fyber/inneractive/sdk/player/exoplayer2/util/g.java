package com.fyber.inneractive.sdk.player.exoplayer2.util;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f175a;
    public long[] b = new long[32];

    public final void a(long j) {
        int i = this.f175a;
        long[] jArr = this.b;
        if (i == jArr.length) {
            this.b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.b;
        int i2 = this.f175a;
        this.f175a = i2 + 1;
        jArr2[i2] = j;
    }
}
