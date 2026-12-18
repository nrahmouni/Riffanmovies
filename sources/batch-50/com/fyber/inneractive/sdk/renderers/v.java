package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.flow.S;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.player.controller.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class v {
    public z a;
    public com.fyber.inneractive.sdk.player.ui.i b;
    public final com.fyber.inneractive.sdk.player.n c;

    public abstract com.fyber.inneractive.sdk.player.controller.b a(InneractiveAdSpot inneractiveAdSpot, S s);

    public abstract com.fyber.inneractive.sdk.player.ui.m a(Context context, com.fyber.inneractive.sdk.config.global.r rVar);

    public abstract void a(com.fyber.inneractive.sdk.player.e eVar);

    public abstract void b();

    public final String a() {
        S s;
        com.fyber.inneractive.sdk.player.n nVar = this.c;
        com.fyber.inneractive.sdk.response.e eVar = (nVar == null || (s = ((com.fyber.inneractive.sdk.player.f) nVar).b) == null) ? null : ((x) s).b;
        if (eVar != null) {
            return eVar.F;
        }
        return null;
    }

    public v(com.fyber.inneractive.sdk.player.t tVar) {
        this.c = (com.fyber.inneractive.sdk.player.n) tVar.f;
    }
}
