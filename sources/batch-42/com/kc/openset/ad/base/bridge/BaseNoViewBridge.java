package com.kc.openset.ad.base.bridge;

import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@a
public abstract class BaseNoViewBridge extends BaseAdBridge {
    static {
        OSETSDKProtected.interface11(94);
    }

    public native void doAdClick();

    public native void doAdClose();

    public native void doAdImp();
}
