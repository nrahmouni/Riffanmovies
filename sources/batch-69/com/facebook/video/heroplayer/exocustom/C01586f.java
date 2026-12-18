package com.facebook.video.heroplayer.exocustom;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.Ur;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.dM;
import com.facebook.ads.redexgen.X.fg;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6f, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01586f extends fg {
    public dM A00;

    public final void A06(dL dLVar, NativeBannerAd nativeBannerAd, Ur ur, NativeAdLayout nativeAdLayout) {
        MediaView mediaView = new MediaView(nativeAdLayout.getContext());
        AdOptionsView adOptionsView = new AdOptionsView(nativeAdLayout.getContext(), nativeBannerAd, nativeAdLayout);
        ur.A09(adOptionsView, 20);
        this.A00 = new EQ(dLVar, nativeBannerAd, ur, Qc.A0L(nativeBannerAd.getInternalNativeAd()).A18(), mediaView, adOptionsView);
        XP.A0K(nativeAdLayout, ur.A00());
        nativeBannerAd.registerViewForInteraction(nativeAdLayout, mediaView, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams contentParams = new FrameLayout.LayoutParams(-1, -1);
        contentParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), contentParams);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
