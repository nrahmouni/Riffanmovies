package com.fyber.inneractive.sdk.dv.interstitial;

import android.app.Activity;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.util.AbstractC0022o;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class d extends com.fyber.inneractive.sdk.a {
    public final b k;
    public final c l;

    public final void a(AdRequest adRequest, com.fyber.inneractive.sdk.dv.c cVar) {
        ((com.fyber.inneractive.sdk.dv.a) this).g = cVar;
        InterstitialAd.load(AbstractC0022o.f237a, "FyberInterstitial", adRequest, this.k);
    }

    public final boolean d() {
        return true;
    }

    public final boolean f() {
        return ((com.fyber.inneractive.sdk.dv.a) this).i != null;
    }

    public d(T t, r rVar, i iVar) {
        super(t, rVar, iVar);
        this.k = new b(this);
        this.l = new c(this);
    }

    public final void a(a aVar, Activity activity) {
        ((com.fyber.inneractive.sdk.a) this).j = aVar;
        Object obj = ((com.fyber.inneractive.sdk.dv.a) this).i;
        if (obj != null) {
            ((InterstitialAd) obj).setFullScreenContentCallback(this.l);
            ((InterstitialAd) ((com.fyber.inneractive.sdk.dv.a) this).i).show(activity);
        }
    }
}
