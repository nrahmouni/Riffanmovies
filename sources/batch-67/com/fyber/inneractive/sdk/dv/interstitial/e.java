package com.fyber.inneractive.sdk.dv.interstitial;

import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.x;
import com.google.android.gms.ads.AdListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class e extends AdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f115a;

    public e(g gVar) {
        this.f115a = gVar;
    }

    public final void onAdFailedToLoad(int i) {
        com.fyber.inneractive.sdk.dv.c cVar = ((com.fyber.inneractive.sdk.dv.a) this.f115a).g;
        if (cVar != null) {
            cVar.i();
            InneractiveAdRequest inneractiveAdRequest = ((x) this.f115a).a;
            String spotId = inneractiveAdRequest != null ? inneractiveAdRequest.getSpotId() : null;
            com.fyber.inneractive.sdk.dv.enums.a aVar = com.fyber.inneractive.sdk.dv.enums.a.Load;
            g gVar = this.f115a;
            com.fyber.inneractive.sdk.dv.handler.e.a(spotId, aVar, ((x) gVar).a, (i) ((x) gVar).b, String.format("errorCode - %d", Integer.valueOf(i)));
        }
    }

    public final void onAdLoaded() {
        g gVar = this.f115a;
        if (((com.fyber.inneractive.sdk.dv.a) gVar).g != null) {
            gVar.h();
            ((com.fyber.inneractive.sdk.dv.a) this.f115a).g.f();
        }
    }
}
