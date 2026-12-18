package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls;

import com.fyber.inneractive.sdk.player.exoplayer2.source.v;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class k implements v {
    public final int a;
    public final n b;

    public final void a() throws IOException {
        n nVar = this.b;
        nVar.g.b();
        f fVar = nVar.c;
        com.fyber.inneractive.sdk.player.exoplayer2.source.g gVar = fVar.j;
        if (gVar != null) {
            throw gVar;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a aVar = fVar.k;
        if (aVar != null) {
            com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.h hVar = (com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.h) fVar.e.d.get(aVar);
            hVar.b.b();
            IOException iOException = hVar.j;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    public final boolean isReady() {
        boolean z;
        n nVar = this.b;
        int i = this.a;
        if (!nVar.y) {
            if (nVar.x != -9223372036854775807L) {
                return false;
            }
            com.fyber.inneractive.sdk.player.exoplayer2.extractor.e eVar = ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) nVar.j.valueAt(i)).c;
            synchronized (eVar) {
                z = eVar.i == 0;
            }
            if (z) {
                return false;
            }
        }
        return true;
    }

    public k(n nVar, int i) {
        this.b = nVar;
        this.a = i;
    }

    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.p pVar, com.fyber.inneractive.sdk.player.exoplayer2.decoder.c cVar, boolean z) {
        n nVar = this.b;
        int i = this.a;
        if (nVar.x != -9223372036854775807L) {
            return -3;
        }
        loop0: while (nVar.k.size() > 1) {
            int i2 = ((h) nVar.k.getFirst()).j;
            for (int i3 = 0; i3 < nVar.j.size(); i3++) {
                if (nVar.v[i3]) {
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.e eVar = ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) nVar.j.valueAt(i3)).c;
                    if ((eVar.i == 0 ? eVar.r : eVar.b[eVar.k]) == i2) {
                        break loop0;
                    }
                }
            }
            nVar.k.removeFirst();
        }
        h hVar = (h) nVar.k.getFirst();
        com.fyber.inneractive.sdk.player.exoplayer2.o oVar = ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) hVar).c;
        if (!oVar.equals(nVar.q)) {
            com.fyber.inneractive.sdk.player.exoplayer2.source.f fVar = nVar.h;
            int i4 = nVar.a;
            int i5 = ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) hVar).d;
            Object obj = ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) hVar).e;
            long j = ((com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) hVar).f;
            if (fVar.b != null) {
                fVar.a.post(new com.fyber.inneractive.sdk.player.exoplayer2.source.e(fVar, i4, oVar, i5, obj, j));
            }
        }
        nVar.q = oVar;
        return ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) nVar.j.valueAt(i)).a(pVar, cVar, z, nVar.y, nVar.w);
    }

    public final void a(long j) {
        n nVar = this.b;
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVar = (com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) nVar.j.valueAt(this.a);
        if (nVar.y && j > gVar.d()) {
            gVar.f();
        } else {
            gVar.a(true, j);
        }
    }
}
