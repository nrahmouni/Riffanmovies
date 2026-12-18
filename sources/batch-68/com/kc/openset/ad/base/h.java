package com.kc.openset.ad.base;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.OnServiceRewardListener;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.listener.OSETBaseListener;
import com.kc.openset.ad.listener.OSETRewardListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class h extends BaseAdLoad implements OnServiceRewardListener {
    private static final AdType b;
    private OSETRewardListener a;

    public static native /* synthetic */ void $r8$lambda$2gfyJiViPsXIh4zKCoBIozmhBQw(h hVar);

    public static native /* synthetic */ void $r8$lambda$2weXDb4EpSPnhFY_5WKFpma0nRM(h hVar);

    public static native /* synthetic */ void $r8$lambda$QV173BeEhyGOoKtvKBmzSw8sTcY(h hVar);

    public static native /* synthetic */ void $r8$lambda$XFrZMNuyfNoK4oev8ZWrledMUd4(h hVar);

    /* JADX INFO: renamed from: $r8$lambda$bU3wh4BoWC-EHZSDUv9YIIPceXQ, reason: not valid java name */
    public static native /* synthetic */ void m7$r8$lambda$bU3wh4BoWCEHZSDUv9YIIPceXQ(h hVar);

    /* JADX INFO: renamed from: $r8$lambda$w7AiNc3_W-vM0ckz9aVgGLopdXI, reason: not valid java name */
    public static native /* synthetic */ void m8$r8$lambda$w7AiNc3_WvM0ckz9aVgGLopdXI(h hVar, int i);

    /* JADX INFO: renamed from: $r8$lambda$zcQaR26_Sw305u68BLg_Oa-vYwI, reason: not valid java name */
    public static native /* synthetic */ void m9$r8$lambda$zcQaR26_Sw305u68BLg_OavYwI(h hVar);

    static {
        OSETSDKProtected.interface11(137);
        b = AdType.AD_TYPE_REWARD;
    }

    private native /* synthetic */ void a(int i);

    private native /* synthetic */ void d();

    private native /* synthetic */ void e();

    private native /* synthetic */ void f();

    private native /* synthetic */ void g();

    private native /* synthetic */ void h();

    private native /* synthetic */ void i();

    private native void k();

    private native void l();

    public native void bindListener(OSETBaseListener oSETBaseListener);

    public native void destroy();

    public native void doAdClick(View view);

    public native void doAdClose(View view);

    public native void doAdImp(View view);

    public native void doAdReward();

    public native void doAdVideoEnd();

    public native void doAdVideoStart();

    public native void doBidFail(String str);

    public native void doBidSuccess(String str);

    public native Map<String, Object> getADNServicesInfo();

    public native AdType getAdType();

    public native void j();

    public native void serviceReward(int i);

    public native void showFailNotifyClient(String str, String str2);

    public native void skipNotifyClient();

    public native void toShowAd(Activity activity, ViewGroup viewGroup);
}
