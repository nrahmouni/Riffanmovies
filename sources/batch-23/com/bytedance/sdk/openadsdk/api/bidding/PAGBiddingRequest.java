package com.bytedance.sdk.openadsdk.api.bidding;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class PAGBiddingRequest {
    private PAGBannerSize IlO = null;
    private String MY = null;
    private String EO = null;

    public String getAdxId() {
        return this.EO;
    }

    public PAGBannerSize getBannerSize() {
        return this.IlO;
    }

    public String getSlotId() {
        return this.MY;
    }

    public void setAdxId(String str) {
        this.EO = str;
    }

    public void setBannerSize(PAGBannerSize pAGBannerSize) {
        this.IlO = pAGBannerSize;
    }

    public void setSlotId(String str) {
        this.MY = str;
    }
}
