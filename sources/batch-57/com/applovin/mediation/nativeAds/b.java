package com.applovin.mediation.nativeAds;

import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaxNativeAd f217a;

    public /* synthetic */ b(MaxNativeAd maxNativeAd) {
        this.f217a = maxNativeAd;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MaxNativeAdView.b(this.f217a, view);
    }
}
