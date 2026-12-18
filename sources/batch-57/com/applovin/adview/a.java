package com.applovin.adview;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppLovinFullscreenActivity f137a;
    public final /* synthetic */ Long b;

    public /* synthetic */ a(AppLovinFullscreenActivity appLovinFullscreenActivity, Long l) {
        this.f137a = appLovinFullscreenActivity;
        this.b = l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppLovinFullscreenActivity.a(this.f137a, this.b);
    }
}
