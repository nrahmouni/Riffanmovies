package com.kc.openset.ad.reward;

import android.app.Activity;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.OnVerifyResultListener;
import com.kc.openset.ad.BaseAdCache;
import com.kc.openset.ad.base.Base;
import com.kc.openset.ad.base.BaseAd;
import com.kc.openset.ad.listener.OSETRewardListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public abstract class BaseRewardVideo<T extends Base> extends BaseAd<T> {
    static {
        OSETSDKProtected.interface11(178);
    }

    public native BaseAdCache createAdCache();

    public native BaseAdCache getSingleCacheObj();

    public native void showAd(Activity activity, OSETRewardListener oSETRewardListener);

    @Deprecated
    public native void verify(String str, OnVerifyResultListener onVerifyResultListener);
}
