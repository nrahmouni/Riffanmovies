package com.kc.openset.ad.base;

import android.app.Activity;
import android.view.View;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.listener.OSETAppOpenListener;
import com.kc.openset.ad.listener.OSETBaseListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class i extends BaseAdLoad {
    private static final AdType b;
    private OSETAppOpenListener a;

    public static native /* synthetic */ void $r8$lambda$F59ZRWWbnslHMd3CYhrVNrknDn0(i iVar);

    public static native /* synthetic */ void $r8$lambda$GzKPhaKUfVu24lZ9wzdXahzKQkw(i iVar);

    /* JADX INFO: renamed from: $r8$lambda$eJYg8uGV1pcdTcb-YMdSwR1R3Lk, reason: not valid java name */
    public static native /* synthetic */ void m10$r8$lambda$eJYg8uGV1pcdTcbYMdSwR1R3Lk(i iVar);

    static {
        OSETSDKProtected.interface11(141);
        b = AdType.AD_TYPE_SPLASH;
    }

    private native /* synthetic */ void d();

    private native /* synthetic */ void e();

    private native /* synthetic */ void f();

    public native void bindListener(OSETBaseListener oSETBaseListener);

    public native void destroy();

    public native void doAdClick(View view);

    public native void doAdClose(View view);

    public native void doAdImp(View view);

    public native void doBidFail(String str);

    public native void doBidSuccess(String str);

    public native AdType getAdType();

    public native int getDefaultLoadTimeout();

    public native void showFailNotifyClient(String str, String str2);

    public native void skipNotifyClient();

    public native void toShowAd(Activity activity);
}
