package com.kc.openset.ad.base;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.util.ThreadUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final /* synthetic */ class h$$ExternalSyntheticLambda3 implements ThreadUtils.UICallBack {
    public final /* synthetic */ h f$0;
    public final /* synthetic */ int f$1;

    static {
        OSETSDKProtected.interface11(133);
    }

    public /* synthetic */ h$$ExternalSyntheticLambda3(h hVar, int i) {
        this.f$0 = hVar;
        this.f$1 = i;
    }

    public final native void onUIThread();
}
