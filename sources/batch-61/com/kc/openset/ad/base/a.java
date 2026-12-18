package com.kc.openset.ad.base;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.listener.OSETBannerListener;
import com.kc.openset.ad.listener.OSETBaseListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class a extends BaseAdLoad {
    private static final AdType b;
    private OSETBannerListener a;

    public static native /* synthetic */ void $r8$lambda$GU3mBbQ54hBTMGEJN3JrnjdIxBQ(a aVar, View view);

    public static native /* synthetic */ void $r8$lambda$RFyWZn8JMQl8DcjswZylIGKhp28(a aVar, View view);

    public static native /* synthetic */ void $r8$lambda$Slec1cqIRpcDQ7hBBdAxpijDa48(a aVar, View view);

    /* JADX INFO: renamed from: $r8$lambda$aBxhuxC4MtK2KN-4CO-qU2yWBis, reason: not valid java name */
    public static native /* synthetic */ void m169$r8$lambda$aBxhuxC4MtK2KN4COqU2yWBis(a aVar, View view);

    static {
        OSETSDKProtected.interface11(77);
        b = AdType.AD_TYPE_BANNER;
    }

    private native /* synthetic */ void a(View view);

    private native /* synthetic */ void b(View view);

    private native /* synthetic */ void c(View view);

    private native /* synthetic */ void d(View view);

    public native void bindListener(OSETBaseListener oSETBaseListener);

    public native void destroy();

    public native void doAdClick(View view);

    public native void doAdClose(View view);

    public native void doAdImp(View view);

    public native void doBidFail(String str);

    public native void doBidSuccess(String str);

    public native AdType getAdType();

    public native boolean isBindActivityLifeCycle();

    public native void showFailNotifyClient(String str, String str2);

    public native void skipNotifyClient();

    public native void toShowAd(Activity activity, ViewGroup viewGroup);

    public native void viewLoadToShow(View view);
}
