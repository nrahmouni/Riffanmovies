package com.kc.openset.ad.base;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.listener.OSETBaseListener;
import com.kc.openset.ad.listener.OSETDrawNativeListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b extends BaseAdLoad {
    private static final AdType b;
    private OSETDrawNativeListener a;

    /* JADX INFO: renamed from: $r8$lambda$4E5VNaSrT-lbzYou9fYVL_G4KjE, reason: not valid java name */
    public static native /* synthetic */ void m170$r8$lambda$4E5VNaSrTlbzYou9fYVL_G4KjE(b bVar, View view);

    /* JADX INFO: renamed from: $r8$lambda$4zDEgIF2x6Q2vUIBAaUQX9KFy-o, reason: not valid java name */
    public static native /* synthetic */ void m171$r8$lambda$4zDEgIF2x6Q2vUIBAaUQX9KFyo(b bVar, View view);

    /* JADX INFO: renamed from: $r8$lambda$HTpyqVj-AjNquDgUYP6wO3cp3-w, reason: not valid java name */
    public static native /* synthetic */ void m172$r8$lambda$HTpyqVjAjNquDgUYP6wO3cp3w(b bVar, View view);

    public static native /* synthetic */ void $r8$lambda$_DOlrCtsMkrN985WEvBmI2Mq750(b bVar, View view);

    public static native /* synthetic */ void $r8$lambda$fzeMHiB8rrjDil6quJ_O5cLJmdE(b bVar, View view);

    public static native /* synthetic */ void $r8$lambda$jM997sYBYlcsN3NqNICpkOIQrMo(b bVar, View view);

    public static native /* synthetic */ void $r8$lambda$qpBGzpmskhqPtZ6V8U715gNOOtQ(b bVar, View view);

    static {
        OSETSDKProtected.interface11(85);
        b = AdType.AD_TYPE_DRAW_NATIVE;
    }

    private native /* synthetic */ void a(View view);

    private native /* synthetic */ void b(View view);

    private native /* synthetic */ void c(View view);

    private native /* synthetic */ void d(View view);

    private native /* synthetic */ void e(View view);

    private native /* synthetic */ void f(View view);

    private native /* synthetic */ void g(View view);

    public native void bindListener(OSETBaseListener oSETBaseListener);

    public native void destroy();

    public native void doAdClick(View view);

    public native void doAdClose(View view);

    public native void doAdImp(View view);

    public native void doAdVideoComplete(View view);

    public native void doAdVideoContinuePlay(View view);

    public native void doAdVideoPause(View view);

    public native void doAdVideoStart(View view);

    public native void doBidFail(String str);

    public native void doBidSuccess(String str);

    public native AdType getAdType();

    public native boolean isBindActivityLifeCycle();

    public native void showFailNotifyClient(String str, String str2);

    public native void skipNotifyClient();

    public native void toShowAd(Activity activity, ViewGroup viewGroup);

    public native void viewLoadToShow(View view);
}
