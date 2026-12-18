package com.fyber.inneractive.sdk.dv.rewarded;

import com.google.android.gms.ads.FullScreenContentCallback;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class b extends FullScreenContentCallback {
    public final /* synthetic */ d a;

    public b(d dVar) {
        this.a = dVar;
    }

    public final void onAdDismissedFullScreenContent() {
        com.fyber.inneractive.sdk.dv.interstitial.a aVar = ((com.fyber.inneractive.sdk.a) this.a).j;
        if (aVar != null) {
            aVar.g();
        }
    }

    public final void onAdImpression() {
        com.fyber.inneractive.sdk.dv.interstitial.a aVar = ((com.fyber.inneractive.sdk.a) this.a).j;
        if (aVar != null) {
            aVar.u();
        }
    }
}
