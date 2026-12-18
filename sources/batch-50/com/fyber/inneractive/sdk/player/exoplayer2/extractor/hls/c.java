package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls;

import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c extends com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a {
    public byte[] i;
    public int j;
    public volatile boolean k;
    public final String l;
    public byte[] m;

    public c(com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar, com.fyber.inneractive.sdk.player.exoplayer2.o oVar, int i, Object obj, byte[] bArr, String str) {
        super(3, i, -9223372036854775807L, -9223372036854775807L, oVar, hVar, kVar, obj);
        this.i = bArr;
        this.l = str;
    }

    public final void b() {
        this.k = true;
    }

    public final boolean a() {
        return this.k;
    }

    public final long c() {
        return this.j;
    }

    public final void load() {
        try {
            ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).h.a(((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).a);
            int i = 0;
            this.j = 0;
            while (i != -1 && !this.k) {
                byte[] bArr = this.i;
                if (bArr == null) {
                    this.i = new byte[16384];
                } else if (bArr.length < this.j + 16384) {
                    this.i = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i = ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).h.read(this.i, this.j, 16384);
                if (i != -1) {
                    this.j += i;
                }
            }
            if (!this.k) {
                this.m = Arrays.copyOf(this.i, this.j);
            }
        } finally {
            z.a(((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) this).h);
        }
    }
}
