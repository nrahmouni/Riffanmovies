package com.kc.openset.ad.base.bridge;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@a
public abstract class BaseDrawNativeBridge extends BaseViewBridge {
    static {
        OSETSDKProtected.interface11(89);
    }

    public native void doAdVideoComplete(View view);

    public native void doAdVideoContinuePlay(View view);

    public native void doAdVideoPause(View view);

    public native void doAdVideoStart(View view);

    public native void drawNativeLoadToShow(View view);

    public native void toShowAd(Activity activity, ViewGroup viewGroup);
}
