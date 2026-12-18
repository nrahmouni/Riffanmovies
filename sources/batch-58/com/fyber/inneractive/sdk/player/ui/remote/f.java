package com.fyber.inneractive.sdk.player.ui.remote;

import com.fyber.inneractive.sdk.ignite.m;
import com.fyber.inneractive.sdk.player.ui.l;
import com.fyber.inneractive.sdk.player.ui.o;
import com.fyber.inneractive.sdk.player.ui.t;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f implements com.fyber.inneractive.sdk.web.remoteui.a {
    public t a;
    public boolean h;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;
    public boolean i = false;
    public boolean j = false;
    public m k = m.NONE;
    public String l = "";

    public final void a(com.fyber.inneractive.sdk.network.events.b bVar, String str, boolean z, HashMap map) {
        t tVar = this.a;
        if (tVar == null) {
            IAlog.a("%s: showFallback: fallback won't be displayed because it is null", new Object[]{"RemoteUiFallbackHandler"});
            return;
        }
        tVar.g(this.b);
        this.a.d(this.i);
        this.a.f(this.f);
        this.a.a(this.e, this.k);
        this.a.c(this.h);
        this.a.a(this.j, this.l);
        this.a.b(this.g);
        this.a.e(this.c);
        this.a.a(this.d);
    }

    public f(o oVar) {
        this.a = null;
        this.h = false;
        this.a = oVar;
        this.h = ((l) oVar).J;
    }
}
