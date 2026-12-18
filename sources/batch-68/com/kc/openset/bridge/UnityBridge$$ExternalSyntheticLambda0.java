package com.kc.openset.bridge;

import android.app.Activity;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.listener.OSETAppOpenListener;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@a
public final /* synthetic */ class UnityBridge$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ Activity f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ OSETAppOpenListener f$2;

    static {
        OSETSDKProtected.interface11(265);
    }

    public /* synthetic */ UnityBridge$$ExternalSyntheticLambda0(Activity activity, String str, OSETAppOpenListener oSETAppOpenListener) {
        this.f$0 = activity;
        this.f$1 = str;
        this.f$2 = oSETAppOpenListener;
    }

    @Override // java.lang.Runnable
    public final native void run();
}
