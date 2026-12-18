package com.fyber.inneractive.sdk.dv.rewarded;

import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.x;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a extends RewardedAdLoadCallback {
    public final /* synthetic */ d a;

    public a(d dVar) {
        this.a = dVar;
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        com.fyber.inneractive.sdk.dv.c cVar = ((com.fyber.inneractive.sdk.dv.a) this.a).g;
        if (cVar != null) {
            cVar.i();
            InneractiveAdRequest inneractiveAdRequest = ((x) this.a).a;
            String spotId = inneractiveAdRequest != null ? inneractiveAdRequest.getSpotId() : null;
            com.fyber.inneractive.sdk.dv.enums.a aVar = com.fyber.inneractive.sdk.dv.enums.a.Load;
            d dVar = this.a;
            com.fyber.inneractive.sdk.dv.handler.e.a(spotId, aVar, ((x) dVar).a, (i) ((x) dVar).b, loadAdError.getMessage());
        }
    }

    public final void onAdLoaded(Object obj) {
        RewardedAd rewardedAd = (RewardedAd) obj;
        d dVar = this.a;
        if (((com.fyber.inneractive.sdk.dv.a) dVar).g != null) {
            ((com.fyber.inneractive.sdk.dv.a) dVar).i = rewardedAd;
            dVar.h();
            ((com.fyber.inneractive.sdk.dv.a) this.a).g.f();
        }
    }
}
