package com.kc.openset.ad.splash;

import android.app.Activity;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.BaseAdCache;
import com.kc.openset.ad.base.Base;
import com.kc.openset.ad.base.BaseAd;
import com.kc.openset.ad.listener.OSETAppOpenListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class a<T extends Base> extends BaseAd<T> {
    static {
        OSETSDKProtected.interface11(183);
    }

    public native BaseAdCache createAdCache();

    public native BaseAdCache getSingleCacheObj();

    public native void show(Activity activity, OSETAppOpenListener oSETAppOpenListener);
}
