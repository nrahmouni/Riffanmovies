package com.ironsource.adapters.ironsource.nativeAd;

import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.vh;
import com.ironsource.xh;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class IronSourceNativeAdListener implements xh.a {
    private final IronSourceNativeAdViewBinder binder;
    private final NativeAdSmashListener smashListener;

    public IronSourceNativeAdListener(IronSourceNativeAdViewBinder ironSourceNativeAdViewBinder, NativeAdSmashListener nativeAdSmashListener) {
        p.g(ironSourceNativeAdViewBinder, "binder");
        p.g(nativeAdSmashListener, "smashListener");
        this.binder = ironSourceNativeAdViewBinder;
        this.smashListener = nativeAdSmashListener;
    }

    public void onNativeAdClicked() {
        this.smashListener.onNativeAdClicked();
    }

    public void onNativeAdLoadFailed(String str) {
        p.g(str, "reason");
        this.smashListener.onNativeAdLoadFailed(new IronSourceError(510, "Load failed - " + str));
    }

    public void onNativeAdLoadSuccess(vh vhVar) {
        p.g(vhVar, "adData");
        this.smashListener.onNativeAdLoaded(new IronSourceNativeAdData(vhVar), this.binder);
    }

    public void onNativeAdShown() {
        this.smashListener.onNativeAdShown();
    }
}
