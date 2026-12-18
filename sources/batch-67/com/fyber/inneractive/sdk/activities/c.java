package com.fyber.inneractive.sdk.activities;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InneractiveFullscreenAdActivity f98a;

    public c(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        this.f98a = inneractiveFullscreenAdActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f98a.isFinishing()) {
            return;
        }
        this.f98a.hideNavigationBar();
    }
}
