package com.yk.e.view;

import android.app.Activity;
import bj.f;
import com.yk.e.callBack.MainThirdBannerCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class MainThirdBannerAd {
    public f IL1Iii;

    public boolean isExpired() {
        f fVar = this.IL1Iii;
        if (fVar != null) {
            return fVar.w();
        }
        AdLog.ad("thirdBanner广告实例为空，请先进行实例化！！！");
        return true;
    }

    public void loadAd() {
        f fVar = this.IL1Iii;
        if (fVar != null) {
            fVar.t();
        } else {
            AdLog.ad("thirdBanner广告实例为空，请先进行实例化！！！");
        }
    }

    public void setExpressWH(int i, int i3) {
        f fVar = this.IL1Iii;
        if (fVar != null) {
            fVar.W(i, i3);
        } else {
            AdLog.ad("thirdBanner广告实例为空，请先进行实例化！！！");
        }
    }

    public void setLoadTimeOut(int i) {
        f fVar = this.IL1Iii;
        if (fVar != null) {
            fVar.f(i);
        } else {
            AdLog.ad("thirdBanner广告实例为空，请先进行实例化！！！");
        }
    }

    public MainThirdBannerAd(Activity activity, String str, MainThirdBannerCallBack mainThirdBannerCallBack) {
        this.IL1Iii = new f(activity, str, mainThirdBannerCallBack);
    }
}
