package com.kc.openset.ad.base.bridge;

import android.app.Activity;
import android.view.ViewGroup;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@a
public interface AdBridge {
    void bidFail(WinAdData winAdData, boolean z);

    void bidSuccess(LossAdData lossAdData);

    void destroyAd();

    String getAdFront();

    String getAdvertisers();

    double getEcpm();

    String getLogTag();

    String getParentAdId();

    String getRawEcpm();

    boolean isBindActivityLifeCycle();

    boolean isInitBeforeLoad();

    boolean isLoadByActivity();

    boolean isUsable();

    void toLoadAd();

    void toShowAd(Activity activity);

    void toShowAd(Activity activity, ViewGroup viewGroup);
}
