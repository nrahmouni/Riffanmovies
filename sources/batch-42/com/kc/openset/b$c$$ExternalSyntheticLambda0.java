package com.kc.openset;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.listener.OSETRequestCallback;
import com.kc.openset.util.ThreadUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public final /* synthetic */ class b$c$$ExternalSyntheticLambda0 implements ThreadUtils.UICallBack {
    public final /* synthetic */ OSETRequestCallback f$0;
    public final /* synthetic */ String f$1;

    static {
        OSETSDKProtected.interface11(220);
    }

    public /* synthetic */ b$c$$ExternalSyntheticLambda0(OSETRequestCallback oSETRequestCallback, String str) {
        this.f$0 = oSETRequestCallback;
        this.f$1 = str;
    }

    public final native void onUIThread();
}
