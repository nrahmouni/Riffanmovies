package com.fyber.inneractive.sdk.player.controller;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.player.controller.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class RunnableC0006e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0007f f135a;

    public RunnableC0006e(C0007f c0007f) {
        this.f135a = c0007f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar = this.f135a.s;
        if (gVar != null) {
            gVar.a(gVar.a(), -9223372036854775807L);
            this.f135a.s.d.f.sendEmptyMessage(5);
            com.fyber.inneractive.sdk.player.exoplayer2.g gVar2 = this.f135a.s;
            gVar2.d.d();
            gVar2.c.removeCallbacksAndMessages(null);
            this.f135a.s = null;
        }
    }
}
