package com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache;

import com.fyber.inneractive.sdk.player.exoplayer2.upstream.o;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f implements com.fyber.inneractive.sdk.player.exoplayer2.upstream.g {
    public final l a;
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.g b;
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.g c;
    public final d d;

    public f(l lVar, o oVar) {
        t tVar = new t();
        d dVar = new d(lVar);
        this.a = lVar;
        this.b = oVar;
        this.c = tVar;
        this.d = dVar;
    }

    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.h a() {
        l lVar = this.a;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVarA = this.b.a();
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVarA2 = this.c.a();
        d dVar = this.d;
        return new e(lVar, hVarA, hVarA2, dVar != null ? new c(dVar.a) : null);
    }
}
