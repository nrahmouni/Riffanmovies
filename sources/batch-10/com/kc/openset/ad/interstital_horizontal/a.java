package com.kc.openset.ad.interstital_horizontal;

import android.app.Activity;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.BaseAdCache;
import com.kc.openset.ad.base.BaseAd;
import com.kc.openset.ad.listener.OSETInterstitialListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class a extends BaseAd<a> {
    static {
        OSETSDKProtected.interface11(158);
    }

    public native BaseAdCache createAdCache();

    public native BaseAdCache getSingleCacheObj();

    public native void showAd(Activity activity, OSETInterstitialListener oSETInterstitialListener);
}
