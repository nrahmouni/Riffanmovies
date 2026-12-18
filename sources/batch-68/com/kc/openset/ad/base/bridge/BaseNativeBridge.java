package com.kc.openset.ad.base.bridge;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@a
public abstract class BaseNativeBridge extends BaseViewBridge {
    static {
        OSETSDKProtected.interface11(92);
    }

    public native void doAdRenderFail(View view, String str, String str2);

    public native void doAdRenderSuccess(View view);

    @Override // com.kc.openset.ad.base.bridge.AdBridge
    public native void toShowAd(Activity activity, ViewGroup viewGroup);

    public native void viewLoadToShow(View view);
}
