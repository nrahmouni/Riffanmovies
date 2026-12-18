package com.kc.openset.ad.base;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.listener.OSETBaseListener;
import com.kc.openset.ad.listener.OSETNativeViewListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class g extends BaseAdLoad {
    private static final AdType b;
    private OSETNativeViewListener a;

    public static native /* synthetic */ void $r8$lambda$12siJsOy3vaHQV8mijiSlMKgrxE(g gVar, View view);

    public static native /* synthetic */ void $r8$lambda$VSzmie9a6NTic8yRwYB8dSMMD_0(g gVar, View view);

    /* JADX INFO: renamed from: $r8$lambda$cCspMSrMWdG37TiUgt1lQjs7J-Q, reason: not valid java name */
    public static native /* synthetic */ void m6$r8$lambda$cCspMSrMWdG37TiUgt1lQjs7JQ(g gVar, View view);

    public static native /* synthetic */ void $r8$lambda$gfigVyjAFKO8iDKvZAZy03Oq8E0(g gVar, View view);

    static {
        OSETSDKProtected.interface11(129);
        b = AdType.AD_TYPE_NATIVE;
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

    @Deprecated
    public native ViewHolderManager.ViewHolder getViewHolder(Activity activity);

    public native boolean isBindActivityLifeCycle();

    public native void showFailNotifyClient(String str, String str2);

    public native void skipNotifyClient();

    public native void toShowAd(Activity activity, ViewGroup viewGroup);

    public native void viewLoadToShow(View view);
}
