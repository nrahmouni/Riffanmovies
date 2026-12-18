package com.applovin.mediation.adapters;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GoogleMediationAdapter.AutoMeasuringMediaView f212a;

    public /* synthetic */ f(GoogleMediationAdapter.AutoMeasuringMediaView autoMeasuringMediaView) {
        this.f212a = autoMeasuringMediaView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GoogleMediationAdapter.AutoMeasuringMediaView.a(this.f212a);
    }
}
