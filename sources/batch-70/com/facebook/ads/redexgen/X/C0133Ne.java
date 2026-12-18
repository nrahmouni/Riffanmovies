package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.facebook.ads.RewardedVideoAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0133Ne implements RewardedVideoAdListener {
    public final /* synthetic */ gy A00;

    public C0133Ne(gy gyVar) {
        this.A00 = gyVar;
    }

    public final void onAdClicked(com.facebook.ads.Ad ad) {
    }

    public final void onAdLoaded(com.facebook.ads.Ad ad) {
        gw.A04(this.A00.A00).onAdLoaded(gw.A08(this.A00.A00).A6c());
    }

    public final void onError(com.facebook.ads.Ad ad, AdError adError) {
        gw.A03(this.A00.A00, null);
        ((hy) gw.A05(this.A00.A00)).A2A(false);
        gw.A04(this.A00.A00).onAdLoaded(gw.A08(this.A00.A00).A6c());
    }

    public final void onLoggingImpression(com.facebook.ads.Ad ad) {
    }

    public final void onRewardedVideoClosed() {
        gw.A04(this.A00.A00).onRewardedVideoClosed();
    }

    public final void onRewardedVideoCompleted() {
        gw.A04(this.A00.A00).onRewardedVideoCompleted();
    }
}
