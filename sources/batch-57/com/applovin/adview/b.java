package com.applovin.adview;

import com.applovin.impl.h2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppLovinFullscreenActivity f138a;
    public final /* synthetic */ h2 b;

    public /* synthetic */ b(AppLovinFullscreenActivity appLovinFullscreenActivity, h2 h2Var) {
        this.f138a = appLovinFullscreenActivity;
        this.b = h2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppLovinFullscreenActivity.b(this.f138a, this.b);
    }
}
