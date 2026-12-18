package com.kc.openset.ad.base.bridge;

import android.app.Activity;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@a
public abstract class BaseRewardBridge extends BaseNoViewBridge {
    static {
        OSETSDKProtected.interface11(95);
    }

    public native void doAdReward();

    public native void doAdVideoEnd();

    public native void doAdVideoStart();

    public native Map<String, Object> getADNServicesInfo();

    public native void toShowAd(Activity activity, ViewGroup viewGroup);
}
