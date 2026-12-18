package com.kc.openset.ad.base;

import android.app.Activity;
import android.view.ViewGroup;
import com.kc.openset.ad.listener.OSETBaseListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public interface AdCoreAction {
    void biddingFail(com.kc.openset.ad.d dVar, boolean z);

    void biddingSuccess(com.kc.openset.ad.d dVar);

    void destroy();

    double getEcpm();

    boolean isUsable();

    void loadAd();

    boolean showAd(Activity activity, ViewGroup viewGroup, OSETBaseListener oSETBaseListener);

    boolean showAd(Activity activity, OSETBaseListener oSETBaseListener);
}
