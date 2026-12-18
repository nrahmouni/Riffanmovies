package com.kc.openset.ad.base.bridge;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.NativeViewConfig;
import com.kc.openset.ad.base.ViewHolderManager;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@a
public abstract class BaseNativeViewBridge extends BaseViewBridge {
    static {
        OSETSDKProtected.interface11(93);
    }

    public native NativeViewConfig getNativeViewConfig();

    @Deprecated
    public native ViewHolderManager.ViewHolder getViewHolder(Activity activity);

    @Override // com.kc.openset.ad.base.bridge.AdBridge
    public native void toShowAd(Activity activity, ViewGroup viewGroup);

    public native void viewLoadToShow(View view);
}
