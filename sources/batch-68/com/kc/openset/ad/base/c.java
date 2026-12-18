package com.kc.openset.ad.base;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.listener.OSETBaseListener;
import com.kc.openset.ad.listener.OSETFullVideoListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class c extends BaseAdLoad {
    private static final AdType b;
    private OSETFullVideoListener a;

    public static native /* synthetic */ void $r8$lambda$9sNW8LxbVcpmwHE9VUvDyWPOBeY(c cVar);

    /* JADX INFO: renamed from: $r8$lambda$HtWOwo-DXUoVJ_OICAoM1WW0GnU, reason: not valid java name */
    public static native /* synthetic */ void m0$r8$lambda$HtWOwoDXUoVJ_OICAoM1WW0GnU(c cVar);

    public static native /* synthetic */ void $r8$lambda$bexAQtdH_g18_zqFcs7vG7dbR38(c cVar);

    /* JADX INFO: renamed from: $r8$lambda$oAyRN6T12XM-isPU__I2epf5u98, reason: not valid java name */
    public static native /* synthetic */ void m1$r8$lambda$oAyRN6T12XMisPU__I2epf5u98(c cVar);

    public static native /* synthetic */ void $r8$lambda$tGpl8LWC2cCYzegr8gQmHcMaBlQ(c cVar);

    static {
        OSETSDKProtected.interface11(109);
        b = AdType.AD_TYPE_FULL_VIDEO;
    }

    private native /* synthetic */ void d();

    private native /* synthetic */ void e();

    private native /* synthetic */ void f();

    private native /* synthetic */ void g();

    private native /* synthetic */ void h();

    public native void bindListener(OSETBaseListener oSETBaseListener);

    public native void destroy();

    public native void doAdClick(View view);

    public native void doAdClose(View view);

    public native void doAdImp(View view);

    public native void doAdVideoEnd();

    public native void doAdVideoStart();

    public native void doBidFail(String str);

    public native void doBidSuccess(String str);

    public native AdType getAdType();

    public native void showFailNotifyClient(String str, String str2);

    public native void skipNotifyClient();

    public native void toShowAd(Activity activity, ViewGroup viewGroup);
}
