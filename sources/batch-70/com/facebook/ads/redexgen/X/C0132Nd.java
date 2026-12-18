package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0132Nd implements InterstitialAdListener {
    public final /* synthetic */ hy A00;
    public final /* synthetic */ h4 A01;

    public C0132Nd(h4 h4Var, hy hyVar) {
        this.A01 = h4Var;
        this.A00 = hyVar;
    }

    public final void onAdClicked(com.facebook.ads.Ad ad) {
    }

    public final void onAdLoaded(com.facebook.ads.Ad ad) {
        gz.A03(this.A01.A00).onAdLoaded(gz.A08(this.A01.A00).A01());
    }

    public final void onError(com.facebook.ads.Ad ad, AdError adError) {
        gz.A02(this.A01.A00, null);
        this.A00.A2A(false);
        gz.A03(this.A01.A00).onAdLoaded(gz.A08(this.A01.A00).A01());
    }

    public final void onInterstitialDismissed(com.facebook.ads.Ad ad) {
        gz.A0C(this.A01.A00, false);
        if (gz.A06(this.A01.A00) != null) {
            gz.A06(this.A01.A00).A0S(new h6(this));
            gz.A06(this.A01.A00).A0N();
            gz.A06(this.A01.A00).A0K();
            gz.A07(this.A01.A00, null);
        }
        gz.A03(this.A01.A00).onInterstitialDismissed(gz.A08(this.A01.A00).A01());
    }

    public final void onInterstitialDisplayed(com.facebook.ads.Ad ad) {
    }

    public final void onLoggingImpression(com.facebook.ads.Ad ad) {
    }
}
