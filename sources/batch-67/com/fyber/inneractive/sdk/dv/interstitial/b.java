package com.fyber.inneractive.sdk.dv.interstitial;

import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.x;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class b extends InterstitialAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f113a;

    public b(d dVar) {
        this.f113a = dVar;
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        com.fyber.inneractive.sdk.dv.c cVar = ((com.fyber.inneractive.sdk.dv.a) this.f113a).g;
        if (cVar != null) {
            cVar.i();
            InneractiveAdRequest inneractiveAdRequest = ((x) this.f113a).a;
            String spotId = inneractiveAdRequest != null ? inneractiveAdRequest.getSpotId() : null;
            com.fyber.inneractive.sdk.dv.enums.a aVar = com.fyber.inneractive.sdk.dv.enums.a.Load;
            d dVar = this.f113a;
            com.fyber.inneractive.sdk.dv.handler.e.a(spotId, aVar, ((x) dVar).a, (i) ((x) dVar).b, loadAdError.getMessage());
        }
    }

    public final void onAdLoaded(Object obj) {
        InterstitialAd interstitialAd = (InterstitialAd) obj;
        d dVar = this.f113a;
        if (((com.fyber.inneractive.sdk.dv.a) dVar).g != null) {
            ((com.fyber.inneractive.sdk.dv.a) dVar).i = interstitialAd;
            dVar.h();
            ((com.fyber.inneractive.sdk.dv.a) this.f113a).g.f();
        }
    }
}
