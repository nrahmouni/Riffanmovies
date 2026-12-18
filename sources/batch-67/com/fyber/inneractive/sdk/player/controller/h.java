package com.fyber.inneractive.sdk.player.controller;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f136a;

    public h(i iVar) {
        this.f136a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.f136a.f137a.d;
        if (xVar != null) {
            z zVar = xVar.f149a;
            zVar.getClass();
            IAlog.a("%s onTextureViewDestroyed", new Object[]{IAlog.a(zVar)});
        }
    }
}
