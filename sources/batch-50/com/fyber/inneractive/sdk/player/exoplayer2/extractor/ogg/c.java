package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg;

import com.fyber.inneractive.sdk.player.exoplayer2.util.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c implements h, com.fyber.inneractive.sdk.player.exoplayer2.extractor.q {
    public long[] a;
    public long[] b;
    public long c = -1L;
    public long d = -1L;
    public final /* synthetic */ d e;

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg.h
    public final long a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        long j = this.d;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.d = -1L;
        return j2;
    }

    public final boolean a() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg.h
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.q b() {
        return this;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg.h
    public final long c(long j) {
        long j2 = (((long) this.e.i) * j) / 1000000;
        this.d = this.a[z.a(this.a, j2, true)];
        return j2;
    }

    public c(d dVar) {
        this.e = dVar;
    }

    public final long a(long j) {
        return this.c + this.b[z.a(this.a, (((long) this.e.i) * j) / 1000000, true)];
    }

    public final long c() {
        com.fyber.inneractive.sdk.player.exoplayer2.util.f fVar = this.e.n;
        return (fVar.d * 1000000) / ((long) fVar.a);
    }
}
