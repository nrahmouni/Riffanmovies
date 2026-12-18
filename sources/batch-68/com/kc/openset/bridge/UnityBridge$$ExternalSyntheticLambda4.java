package com.kc.openset.bridge;

import android.app.Activity;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.listener.OSETRewardListener;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@a
public final /* synthetic */ class UnityBridge$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ String f$0;
    public final /* synthetic */ Activity f$1;
    public final /* synthetic */ OSETRewardListener f$2;

    static {
        OSETSDKProtected.interface11(269);
    }

    public /* synthetic */ UnityBridge$$ExternalSyntheticLambda4(String str, Activity activity, OSETRewardListener oSETRewardListener) {
        this.f$0 = str;
        this.f$1 = activity;
        this.f$2 = oSETRewardListener;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
