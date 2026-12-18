package com.ironsource;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class dn extends j2 {
    private final InternalNativeAdListener a;

    public dn(InternalNativeAdListener internalNativeAdListener) {
        wh.p.g(internalNativeAdListener, "mNativeAdListener");
        this.a = internalNativeAdListener;
    }

    public void a(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder, AdInfo adInfo) {
        wh.p.g(adapterNativeAdData, "adapterNativeAdData");
        wh.p.g(adapterNativeAdViewBinder, "nativeAdViewBinder");
        this.a.onNativeAdLoaded(adInfo, adapterNativeAdData, adapterNativeAdViewBinder);
    }

    public void a(IronSourceError ironSourceError) {
        this.a.onNativeAdLoadFailed(ironSourceError);
    }

    public void a(Placement placement, AdInfo adInfo) {
        wh.p.g(placement, ImpressionData.IMPRESSION_DATA_KEY_PLACEMENT);
        this.a.onNativeAdClicked(adInfo);
    }

    public void d(AdInfo adInfo) {
        this.a.onNativeAdImpression(adInfo);
    }
}
