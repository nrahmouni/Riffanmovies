package com.fyber.inneractive.sdk.dv.rewarded;

import android.app.Activity;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.util.o;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d extends com.fyber.inneractive.sdk.a {
    public final a k;
    public final b l;
    public final c m;

    @Override // com.fyber.inneractive.sdk.dv.a
    public final void a(AdRequest adRequest, com.fyber.inneractive.sdk.dv.c cVar) {
        this.g = cVar;
        RewardedAd.load(o.a, "FyberRewarded", adRequest, this.k);
    }

    public final boolean d() {
        return true;
    }

    public final boolean f() {
        return this.i != null;
    }

    public d(T t, r rVar, i iVar) {
        super(t, rVar, iVar);
        this.k = new a(this);
        this.l = new b(this);
        this.m = new c(this);
    }

    public final void a(com.fyber.inneractive.sdk.dv.interstitial.a aVar, Activity activity) {
        ((com.fyber.inneractive.sdk.a) this).j = aVar;
        Object obj = this.i;
        if (obj != null) {
            ((RewardedAd) obj).setFullScreenContentCallback(this.l);
            ((RewardedAd) this.i).show(activity, this.m);
        }
    }
}
