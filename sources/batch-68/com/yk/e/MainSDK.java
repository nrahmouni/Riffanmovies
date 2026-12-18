package com.yk.e;

import aj.c;
import aj.d0;
import aj.j;
import aj.l;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.yk.e.callBack.MainInitSdkCallback;
import com.yk.e.callBack.MainPreloadAdCallback;
import com.yk.e.pl.OktAndroidMediaPlayerFactory;
import com.yk.e.util.Constant;
import com.yk.e.util.CoreUtils;
import com.yk.e.util.UsLocalSaveHelper;
import com.yk.e.util.XLogHandler;
import i.d;
import j7.r;
import ym.e;
import ym.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class MainSDK {
    public static MainSDK wxSDK;
    public j IL1Iii;
    public String appID = "";
    public String appKey = "";

    public void statAd(d dVar) {
        this.IL1Iii.s(dVar, null);
    }

    public static MainSDK getInstance() {
        synchronized (MainSDK.class) {
            if (wxSDK == null) {
                MainSDK mainSDK = new MainSDK();
                wxSDK = mainSDK;
                mainSDK.IL1Iii = j.d();
            }
        }
        return wxSDK;
    }

    public void reqBannerAd(Context context, int i, String str, String str2, j.f fVar) {
        this.IL1Iii.m(context, i, str, str2, fVar);
    }

    public void reqFloatViewAd(Context context, int i, String str, String str2, j.f fVar) {
        this.IL1Iii.z(context, i, str, str2, fVar);
    }

    public void reqInternalAd(Context context, int i, String str, String str2, j.f fVar) {
        this.IL1Iii.c(context, i, str, str2, fVar);
    }

    public void reqInterstitialAd(Context context, int i, String str, String str2, j.f fVar) {
        this.IL1Iii.E(context, i, str, str2, fVar);
    }

    public void reqMrec(Context context, int i, String str, String str2, j.f fVar) {
        this.IL1Iii.B(context, i, str, str2, fVar);
    }

    public void reqNaturalAd(Context context, int i, String str, String str2, j.f fVar) {
        this.IL1Iii.J(context, i, str, str2, fVar);
    }

    public void reqPauseInterstitialAd(Context context, int i, String str, String str2, j.f fVar) {
        this.IL1Iii.H(context, i, str, str2, fVar);
    }

    public void reqRewardVideoAd(Context context, int i, String str, String str2, int i3, j.f fVar) {
        this.IL1Iii.k(context, i, str, str2, i3, fVar);
    }

    public void reqSplashAd(Context context, int i, String str, String str2, int i3, j.f fVar) {
        this.IL1Iii.x(context, i, str, str2, i3, fVar);
    }

    public void reqThirdBanner(Context context, int i, String str, String str2, j.f fVar) {
        this.IL1Iii.F(context, i, str, str2, fVar);
    }

    public void reqWorldNativeAd(Context context, int i, String str, String str2, j.f fVar) {
        this.IL1Iii.G(context, i, str, str2, fVar);
    }

    public void setDebugFlag(boolean z) {
        Constant.debugFlag = z;
    }

    public String getDeviceID() {
        return UsLocalSaveHelper.getInstance().getDeviceID();
    }

    public void initAdCache(Activity activity) {
        a.d.b().j(activity);
    }

    public void initSdk(Context context, MainInitSdkCallback mainInitSdkCallback) {
        if (context.getPackageName().equals(CoreUtils.getCurProcessName(context))) {
            XLogHandler.getInstance().init(context, "okt_sdk", Constant.PATH_LOG);
            r.g((Application) context);
            f.d(e.a().k(OktAndroidMediaPlayerFactory.create()).j());
            c.a().b(context);
            d0.a().b(context);
            this.appID = l.u(context);
            this.appKey = l.B(context);
            if (!TextUtils.isEmpty(this.appID)) {
                if (!TextUtils.isEmpty(this.appKey)) {
                    this.IL1Iii.n(context, mainInitSdkCallback);
                    return;
                }
                throw new RuntimeException("appKey must not be empty !!");
            }
            throw new RuntimeException("appid must not be empty !!");
        }
    }

    public void preloadBannerAd(MainPreloadAdCallback mainPreloadAdCallback) {
        a.d.b().l(mainPreloadAdCallback);
    }

    public void preloadInterstitialAd(MainPreloadAdCallback mainPreloadAdCallback) {
        a.d.b().s(mainPreloadAdCallback);
    }

    public void preloadNativeAd(MainPreloadAdCallback mainPreloadAdCallback) {
        a.d.b().a(mainPreloadAdCallback);
    }

    public void preloadRewardAd(MainPreloadAdCallback mainPreloadAdCallback) {
        a.d.b().t(mainPreloadAdCallback);
    }

    public void statAd(d dVar, j.f fVar) {
        this.IL1Iii.s(dVar, fVar);
    }
}
