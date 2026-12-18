package com.fyber.inneractive.sdk.player.exoplayer2.trackselection;

import com.fyber.inneractive.sdk.player.exoplayer2.source.z;
import com.fyber.inneractive.sdk.player.exoplayer2.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j {
    public final z a;
    public final h b;
    public final Object c;
    public final t[] d;

    public final boolean a(j jVar, int i) {
        return jVar != null && com.fyber.inneractive.sdk.player.exoplayer2.util.z.a(this.b.b[i], jVar.b.b[i]) && com.fyber.inneractive.sdk.player.exoplayer2.util.z.a(this.d[i], jVar.d[i]);
    }

    public j(z zVar, h hVar, f fVar, t[] tVarArr) {
        this.a = zVar;
        this.b = hVar;
        this.c = fVar;
        this.d = tVarArr;
    }
}
