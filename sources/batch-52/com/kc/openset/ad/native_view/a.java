package com.kc.openset.ad.native_view;

import android.app.Activity;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.BaseAdCache;
import com.kc.openset.ad.NativeViewConfig;
import com.kc.openset.ad.base.Base;
import com.kc.openset.ad.base.BaseAd;
import com.kc.openset.ad.listener.OSETNativeViewListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class a<T extends Base> extends BaseAd<T> {
    private BaseAdCache a;

    static {
        OSETSDKProtected.interface11(176);
    }

    public native BaseAdCache createAdCache();

    public native BaseAdCache getBaseAdCache();

    public native BaseAdCache getSingleCacheObj();

    public native void loadAd(Activity activity, OSETNativeViewListener oSETNativeViewListener);

    public native T setNativeViewConfig(NativeViewConfig nativeViewConfig);
}
