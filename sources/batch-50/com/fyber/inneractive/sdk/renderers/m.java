package com.fyber.inneractive.sdk.renderers;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class m implements Runnable {
    public final /* synthetic */ o a;

    public m(o oVar) {
        this.a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.a;
        if (oVar.t != null) {
            IAlog.a("%sIdle state reached!", IAlog.a(oVar));
            com.fyber.inneractive.sdk.player.controller.s sVar = this.a.m;
            if (sVar != null) {
                sVar.h(true);
            }
            this.a.t = null;
        }
    }
}
