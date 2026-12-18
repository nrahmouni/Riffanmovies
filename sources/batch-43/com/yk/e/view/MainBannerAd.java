package com.yk.e.view;

import android.app.Activity;
import bj.b;
import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MainBannerAd {
    public b IL1Iii;

    public boolean isExpired() {
        b bVar = this.IL1Iii;
        if (bVar != null) {
            return bVar.w();
        }
        AdLog.ad("banner广告实例为空，请先进行实例化！！！");
        return true;
    }

    public void loadAd() {
        b bVar = this.IL1Iii;
        if (bVar != null) {
            bVar.t();
        } else {
            AdLog.ad("banner广告实例为空，请先进行实例化！！！");
        }
    }

    public void setExpressWH(int i, int i2) {
        b bVar = this.IL1Iii;
        if (bVar != null) {
            bVar.W(i, i2);
        } else {
            AdLog.ad("banner广告实例为空，请先进行实例化！！！");
        }
    }

    public void setLoadTimeOut(int i) {
        b bVar = this.IL1Iii;
        if (bVar != null) {
            bVar.f(i);
        } else {
            AdLog.ad("banner广告实例为空，请先进行实例化！！！");
        }
    }

    public MainBannerAd(Activity activity, String str, MainBannerCallBack mainBannerCallBack) {
        this.IL1Iii = new b(activity, str, mainBannerCallBack);
    }
}
