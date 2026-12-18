package com.kc.openset.ad.base.bridge;

import android.view.View;
import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@a
public abstract class BaseViewBridge extends BaseAdBridge {
    static {
        OSETSDKProtected.interface11(97);
    }

    public native void doAdClick(View view);

    public native void doAdClose(View view);

    public native void doAdImp(View view);
}
