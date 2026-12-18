package com.fyber.inneractive.sdk.player.ui;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f205a;
    public final /* synthetic */ e b;

    public d(e eVar, boolean z) {
        this.b = eVar;
        this.f205a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f205a == this.b.hasWindowFocus()) {
            this.b.d();
        }
    }
}
