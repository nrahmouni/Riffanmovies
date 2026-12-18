package com.fyber.inneractive.sdk.dv.interstitial;

import com.google.android.gms.ads.AdListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class f extends AdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f116a;

    public f(g gVar) {
        this.f116a = gVar;
    }

    public final void onAdClicked() {
        a aVar = ((com.fyber.inneractive.sdk.a) this.f116a).j;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final void onAdClosed() {
        a aVar = ((com.fyber.inneractive.sdk.a) this.f116a).j;
        if (aVar != null) {
            aVar.g();
        }
    }

    public final void onAdImpression() {
        a aVar = ((com.fyber.inneractive.sdk.a) this.f116a).j;
        if (aVar != null) {
            aVar.u();
        }
    }

    public final void onAdOpened() {
        a aVar = ((com.fyber.inneractive.sdk.a) this.f116a).j;
        if (aVar != null) {
            aVar.u();
        }
    }
}
