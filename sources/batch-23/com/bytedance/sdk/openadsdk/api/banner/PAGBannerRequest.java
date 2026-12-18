package com.bytedance.sdk.openadsdk.api.banner;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class PAGBannerRequest extends PAGRequest {
    private PAGBannerSize IlO;

    public PAGBannerSize getAdSize() {
        return this.IlO;
    }

    public void setAdSize(PAGBannerSize pAGBannerSize) {
        this.IlO = pAGBannerSize;
    }

    public PAGBannerRequest(PAGBannerSize pAGBannerSize) {
        this.IlO = pAGBannerSize;
    }
}
