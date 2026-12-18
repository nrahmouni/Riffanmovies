package com.kc.openset.ad.base;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.util.ThreadUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final /* synthetic */ class BaseAdLoad$$ExternalSyntheticLambda6 implements ThreadUtils.UICallBack {
    public final /* synthetic */ BaseAdLoad f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ String f$2;

    static {
        OSETSDKProtected.interface11(65);
    }

    public /* synthetic */ BaseAdLoad$$ExternalSyntheticLambda6(BaseAdLoad baseAdLoad, String str, String str2) {
        this.f$0 = baseAdLoad;
        this.f$1 = str;
        this.f$2 = str2;
    }

    public final native void onUIThread();
}
