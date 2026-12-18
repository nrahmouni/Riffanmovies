package com.kc.openset.ad.base.bridge;

import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@a
public class LossAdData {
    private String advertisers;
    private boolean isBidding;
    private double price;

    static {
        OSETSDKProtected.interface11(99);
    }

    public native String getAdvertisers();

    public native double getPrice();

    public native boolean isBidding();

    public native void setAdvertisers(String str);

    public native void setBidding(boolean z);

    public native void setPrice(double d);
}
