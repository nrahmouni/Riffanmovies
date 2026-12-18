package com.kc.openset.bridge;

import android.app.Activity;
import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@a
public final /* synthetic */ class UnityBridge$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ Activity f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ String f$2;

    static {
        OSETSDKProtected.interface11(268);
    }

    public /* synthetic */ UnityBridge$$ExternalSyntheticLambda3(Activity activity, String str, String str2) {
        this.f$0 = activity;
        this.f$1 = str;
        this.f$2 = str2;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
