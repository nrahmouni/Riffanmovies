package com.kc.openset.ad;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.util.ThreadUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final /* synthetic */ class OSETHttpUtils$$ExternalSyntheticLambda1 implements ThreadUtils.UICallBack {
    public final /* synthetic */ OSETHttpUtils.ICallBack f$0;
    public final /* synthetic */ b f$1;
    public final /* synthetic */ boolean f$2;
    public final /* synthetic */ String f$3;
    public final /* synthetic */ String f$4;

    static {
        OSETSDKProtected.interface11(39);
    }

    public /* synthetic */ OSETHttpUtils$$ExternalSyntheticLambda1(OSETHttpUtils.ICallBack iCallBack, b bVar, boolean z, String str, String str2) {
        this.f$0 = iCallBack;
        this.f$1 = bVar;
        this.f$2 = z;
        this.f$3 = str;
        this.f$4 = str2;
    }

    public final native void onUIThread();
}
