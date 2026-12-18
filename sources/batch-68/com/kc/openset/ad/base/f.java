package com.kc.openset.ad.base;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.listener.OSETBaseListener;
import com.kc.openset.ad.listener.OSETNativeListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class f extends BaseAdLoad {
    private static final AdType b;
    private OSETNativeListener a;

    public static native /* synthetic */ void $r8$lambda$23Jz9_fYrowYwuqW0NtTZsg7Uoo(f fVar, View view);

    public static native /* synthetic */ void $r8$lambda$ARvynCteEfeUEWadVFmjXnuOzw0(f fVar, View view);

    public static native /* synthetic */ void $r8$lambda$DcwPKR9AHsPnuEDE9lLamhfaYRE(f fVar, View view);

    public static native /* synthetic */ void $r8$lambda$HqB77pdezYcZS8EkYMlO35tTRFE(f fVar, View view);

    public static native /* synthetic */ void $r8$lambda$VpPvuFuQVvVrKeBm_fT9P9tg4LQ(f fVar, View view);

    public static native /* synthetic */ void $r8$lambda$eVT8cgZVcXrROpXL3Ua9z448PDU(f fVar, View view);

    static {
        OSETSDKProtected.interface11(124);
        b = AdType.AD_TYPE_NATIVE;
    }

    private native /* synthetic */ void a(View view);

    private native /* synthetic */ void b(View view);

    private native /* synthetic */ void c(View view);

    private native /* synthetic */ void d(View view);

    private native /* synthetic */ void e(View view);

    private native /* synthetic */ void f(View view);

    public native void bindListener(OSETBaseListener oSETBaseListener);

    public native void destroy();

    public native void doAdClick(View view);

    public native void doAdClose(View view);

    public native void doAdImp(View view);

    public native void doAdRenderFail(View view, String str, String str2);

    public native void doAdRenderSuccess(View view);

    public native void doBidFail(String str);

    public native void doBidSuccess(String str);

    public native AdType getAdType();

    public native boolean isBindActivityLifeCycle();

    public native void showFailNotifyClient(String str, String str2);

    public native void skipNotifyClient();

    public native void toShowAd(Activity activity, ViewGroup viewGroup);

    public native void viewLoadToShow(View view);
}
