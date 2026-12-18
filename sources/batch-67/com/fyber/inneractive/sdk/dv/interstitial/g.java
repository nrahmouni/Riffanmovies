package com.fyber.inneractive.sdk.dv.interstitial;

import android.app.Activity;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.util.AbstractC0022o;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.InterstitialAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class g extends com.fyber.inneractive.sdk.a {
    public final e k;
    public final f l;

    public final void a(AdRequest adRequest, com.fyber.inneractive.sdk.dv.c cVar) {
        ((com.fyber.inneractive.sdk.dv.a) this).g = cVar;
        InterstitialAd interstitialAd = new InterstitialAd(AbstractC0022o.f237a);
        ((com.fyber.inneractive.sdk.dv.a) this).i = interstitialAd;
        interstitialAd.setAdListener(this.k);
        ((InterstitialAd) ((com.fyber.inneractive.sdk.dv.a) this).i).setAdUnitId("FyberInterstitial");
        ((InterstitialAd) ((com.fyber.inneractive.sdk.dv.a) this).i).loadAd(adRequest);
    }

    public final boolean d() {
        return true;
    }

    public final boolean f() {
        Object obj = ((com.fyber.inneractive.sdk.dv.a) this).i;
        return obj != null && ((InterstitialAd) obj).isLoaded();
    }

    public g(T t, r rVar, i iVar) {
        super(t, rVar, iVar);
        this.k = new e(this);
        this.l = new f(this);
    }

    public final void a(a aVar, Activity activity) {
        ((com.fyber.inneractive.sdk.a) this).j = aVar;
        Object obj = ((com.fyber.inneractive.sdk.dv.a) this).i;
        if (obj != null) {
            ((InterstitialAd) obj).setAdListener(this.l);
            ((InterstitialAd) ((com.fyber.inneractive.sdk.dv.a) this).i).show();
        }
    }
}
