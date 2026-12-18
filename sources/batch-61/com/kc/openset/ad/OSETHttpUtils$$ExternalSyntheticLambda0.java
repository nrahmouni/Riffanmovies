package com.kc.openset.ad;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.util.ThreadUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final /* synthetic */ class OSETHttpUtils$$ExternalSyntheticLambda0 implements ThreadUtils.UICallBack {
    public final /* synthetic */ OSETHttpUtils f$0;
    public final /* synthetic */ AdType f$1;
    public final /* synthetic */ String f$2;
    public final /* synthetic */ OSETHttpUtils.ICallBack f$3;
    public final /* synthetic */ String f$4;

    static {
        OSETSDKProtected.interface11(38);
    }

    public /* synthetic */ OSETHttpUtils$$ExternalSyntheticLambda0(OSETHttpUtils oSETHttpUtils, AdType adType, String str, OSETHttpUtils.ICallBack iCallBack, String str2) {
        this.f$0 = oSETHttpUtils;
        this.f$1 = adType;
        this.f$2 = str;
        this.f$3 = iCallBack;
        this.f$4 = str2;
    }

    public final native void onUIThread();
}
