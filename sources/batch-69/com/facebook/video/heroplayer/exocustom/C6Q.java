package com.facebook.video.heroplayer.exocustom;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.Ur;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.aK;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.dM;
import com.facebook.ads.redexgen.X.fg;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6Q, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C6Q extends fg {
    public dM A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=16; index=16
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final void A06(NativeAdLayout nativeAdLayout, dL dLVar, NativeAd nativeAd, Ur ur) {
        aK aKVar = new aK(dLVar);
        MediaView mediaView = new MediaView(dLVar);
        AdOptionsView adOptionsView = new AdOptionsView(dLVar, nativeAd, nativeAdLayout);
        ur.A09(adOptionsView, 28);
        this.A00 = new EP(dLVar, nativeAd, ur, Qc.A0L(nativeAd.getInternalNativeAd()).A18(), aKVar, mediaView, adOptionsView);
        XP.A0K(nativeAdLayout, ur.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, aKVar, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
