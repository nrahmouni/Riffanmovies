package com.kc.openset.bridge;

import android.app.Activity;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.listener.OSETInterstitialListener;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@a
public final /* synthetic */ class UnityBridge$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ Activity f$0;
    public final /* synthetic */ OSETInterstitialListener f$1;

    static {
        OSETSDKProtected.interface11(271);
    }

    public /* synthetic */ UnityBridge$$ExternalSyntheticLambda6(Activity activity, OSETInterstitialListener oSETInterstitialListener) {
        this.f$0 = activity;
        this.f$1 = oSETInterstitialListener;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
