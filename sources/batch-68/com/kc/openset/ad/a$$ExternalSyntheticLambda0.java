package com.kc.openset.ad;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.listener.AdLoadCacheListener;
import com.kc.openset.util.ThreadUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final /* synthetic */ class a$$ExternalSyntheticLambda0 implements ThreadUtils.UICallBack {
    public final /* synthetic */ a f$0;
    public final /* synthetic */ AdLoadCacheListener f$1;
    public final /* synthetic */ f f$2;
    public final /* synthetic */ String f$3;

    static {
        OSETSDKProtected.interface11(48);
    }

    public /* synthetic */ a$$ExternalSyntheticLambda0(a aVar, AdLoadCacheListener adLoadCacheListener, f fVar, String str) {
        this.f$0 = aVar;
        this.f$1 = adLoadCacheListener;
        this.f$2 = fVar;
        this.f$3 = str;
    }

    public final native void onUIThread();
}
