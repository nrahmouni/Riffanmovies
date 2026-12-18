package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeAdViewAttributes;
import com.facebook.ads.internal.api.NativeAdViewApi;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class RM implements NativeAdViewApi {
    public static View A00(dL dLVar, NativeAd nativeAd, NativeAdView.Type type, NativeAdViewAttributes nativeAdViewAttributes) {
        if (nativeAdViewAttributes == null) {
            nativeAdViewAttributes = new NativeAdViewAttributes();
        }
        C0324Ur c0324Ur = (C0324Ur) nativeAdViewAttributes.getInternalAttributes();
        C0207Qc internalNativeAd = C0207Qc.A0L(nativeAd.getInternalNativeAd());
        internalNativeAd.A1a(EnumC0325Us.A00(type.getEnumCode()));
        internalNativeAd.A1Z(c0324Ur);
        6Q r0 = new 6Q();
        NativeAdLayout mediumRectTemplateLayout = new NativeAdLayout(dLVar, r0);
        r0.A06(mediumRectTemplateLayout, dLVar, nativeAd, c0324Ur);
        mediumRectTemplateLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) (AbstractC0367Wl.A02 * type.getHeight())));
        return mediumRectTemplateLayout;
    }

    public static View A01(dL dLVar, NativeAd nativeAd, NativeAdViewAttributes nativeAdViewAttributes) {
        if (nativeAdViewAttributes == null) {
            nativeAdViewAttributes = new NativeAdViewAttributes();
        }
        C0207Qc c0207QcA0L = C0207Qc.A0L(nativeAd.getInternalNativeAd());
        C0324Ur c0324Ur = (C0324Ur) nativeAdViewAttributes.getInternalAttributes();
        c0207QcA0L.A1a(EnumC0325Us.A0B);
        c0207QcA0L.A1Z(c0324Ur);
        6Q r1 = new 6Q();
        NativeAdLayout nativeAdLayout = new NativeAdLayout(dLVar, r1);
        r1.A06(nativeAdLayout, dLVar, nativeAd, c0324Ur);
        return nativeAdLayout;
    }

    public final View render(Context context, NativeAd nativeAd) {
        return render(context, nativeAd, (NativeAdViewAttributes) null);
    }

    public final View render(Context context, NativeAd nativeAd, NativeAdView.Type type) {
        return render(context, nativeAd, type, null);
    }

    public final View render(Context context, NativeAd nativeAd, NativeAdView.Type type, NativeAdViewAttributes nativeAdViewAttributes) {
        try {
            return A00(RB.A03(context), nativeAd, type, nativeAdViewAttributes);
        } catch (Throwable th) {
            return YB.A00(RB.A03(context), th);
        }
    }

    public final View render(Context context, NativeAd nativeAd, NativeAdViewAttributes nativeAdViewAttributes) {
        dL contextWrapper;
        try {
            if (context instanceof dL) {
                contextWrapper = (dL) context;
            } else {
                contextWrapper = RB.A03(context);
            }
            return A01(contextWrapper, nativeAd, nativeAdViewAttributes);
        } catch (Throwable th) {
            return YB.A00(RB.A03(context), th);
        }
    }
}
