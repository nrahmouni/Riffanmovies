package com.kc.openset.ad.base.bridge;

import android.app.Activity;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@a
public abstract class BaseFullBridge extends BaseAdBridge {
    static {
        OSETSDKProtected.interface11(90);
    }

    public native void doAdClick();

    public native void doAdClose();

    public native void doAdImp();

    public native void doAdVideoEnd();

    public native void doAdVideoStart();

    public native void toShowAd(Activity activity, ViewGroup viewGroup);
}
