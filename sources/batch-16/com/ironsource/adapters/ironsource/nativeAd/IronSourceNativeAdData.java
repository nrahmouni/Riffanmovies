package com.ironsource.adapters.ironsource.nativeAd;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.ironsource.vh;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class IronSourceNativeAdData extends AdapterNativeAdData {
    private final String advertiser;
    private final String body;
    private final String callToAction;
    private final NativeAdDataInterface.Image icon;
    private final String title;

    public IronSourceNativeAdData(vh vhVar) {
        p.g(vhVar, "nativeAdData");
        this.title = vhVar.n();
        this.advertiser = vhVar.h();
        this.body = vhVar.i();
        this.callToAction = vhVar.j();
        this.icon = new NativeAdDataInterface.Image(vhVar.k(), null);
    }

    public String getAdvertiser() {
        return this.advertiser;
    }

    public String getBody() {
        return this.body;
    }

    public String getCallToAction() {
        return this.callToAction;
    }

    public NativeAdDataInterface.Image getIcon() {
        return this.icon;
    }

    public String getTitle() {
        return this.title;
    }
}
