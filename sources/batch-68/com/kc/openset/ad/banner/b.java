package com.kc.openset.ad.banner;

import android.app.Activity;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.BaseAdCache;
import com.kc.openset.ad.base.Base;
import com.kc.openset.ad.base.BaseAd;
import com.kc.openset.ad.listener.OSETBannerListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b<T extends Base> extends BaseAd<T> {
    static {
        OSETSDKProtected.interface11(54);
    }

    public native BaseAdCache createAdCache();

    public native BaseAdCache getSingleCacheObj();

    public native void loadAd(Activity activity, OSETBannerListener oSETBannerListener);
}
