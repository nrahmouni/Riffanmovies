package com.kc.openset.ad.base;

import android.app.Activity;
import android.content.Context;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.BaseAdCache;
import com.kc.openset.ad.base.Base;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public abstract class BaseAd<T extends Base> implements Base {
    public static Map<String, BaseAdCache> rewardCacheMap;
    public WeakReference<Context> initContext;
    public String posId;
    public String userId;

    static {
        OSETSDKProtected.interface11(58);
        rewardCacheMap = new HashMap();
    }

    public abstract BaseAdCache createAdCache();

    public native BaseAdCache getBaseAdCache();

    public abstract BaseAdCache getSingleCacheObj();

    public native T setContext(Activity activity);

    public native T setPosId(String str);

    public native T setUserId(String str);

    public native void startLoad();
}
