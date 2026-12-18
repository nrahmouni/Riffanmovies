package com.kc.openset.ad.base;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.util.ThreadUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final /* synthetic */ class BaseAdLoad$$ExternalSyntheticLambda2 implements ThreadUtils.UICallBack {
    public final /* synthetic */ BaseAdLoad f$0;
    public final /* synthetic */ com.kc.openset.ad.d f$1;

    static {
        OSETSDKProtected.interface11(61);
    }

    public /* synthetic */ BaseAdLoad$$ExternalSyntheticLambda2(BaseAdLoad baseAdLoad, com.kc.openset.ad.d dVar) {
        this.f$0 = baseAdLoad;
        this.f$1 = dVar;
    }

    public final native void onUIThread();
}
