package com.kc.openset.advertisers.max;

import android.os.Handler;
import android.os.Looper;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.advertisers.bash.BaseInit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class d extends BaseInit {
    private static final Handler a;

    public static native /* synthetic */ void $r8$lambda$2rJ2nAqqQM5QEKdKRgHnQ8DTA5g(d dVar, AppLovinSdkConfiguration appLovinSdkConfiguration);

    /* JADX INFO: renamed from: $r8$lambda$E1lh-2u_V3Ogg92fX_eBibpQXbA, reason: not valid java name */
    public static native /* synthetic */ void m2$r8$lambda$E1lh2u_V3Ogg92fX_eBibpQXbA(d dVar);

    static {
        OSETSDKProtected.interface11(203);
        a = new Handler(Looper.getMainLooper());
    }

    private native /* synthetic */ void a();

    private native /* synthetic */ void a(AppLovinSdkConfiguration appLovinSdkConfiguration);

    @Override // com.kc.openset.advertisers.bash.BaseInit
    public native String getCurrentVersion();

    @Override // com.kc.openset.advertisers.bash.BaseInit
    public native void init(String str, String str2);
}
