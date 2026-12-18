package com.yk.e.view;

import android.app.Activity;
import bj.d;
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MainNativeLoader {
    public d IL1Iii;

    public boolean isExpired() {
        d dVar = this.IL1Iii;
        if (dVar != null) {
            return dVar.w();
        }
        AdLog.ad("原生广告实例为空，请先进行实例化！！！");
        return true;
    }

    public void loadAd() {
        d dVar = this.IL1Iii;
        if (dVar != null) {
            dVar.t();
        } else {
            AdLog.ad("原生广告实例为空，请先进行实例化！！！");
        }
    }

    public void setExpressWH(int i, int i2) {
        d dVar = this.IL1Iii;
        if (dVar != null) {
            dVar.W(i, i2);
        } else {
            AdLog.ad("原生广告实例为空，请先进行实例化！！！");
        }
    }

    public void setLoadTimeOut(int i) {
        d dVar = this.IL1Iii;
        if (dVar != null) {
            dVar.f(i);
        } else {
            AdLog.ad("原生广告实例为空，请先进行实例化！！！");
        }
    }

    public MainNativeLoader(Activity activity, String str, MainNativeAdCallBack mainNativeAdCallBack) {
        this.IL1Iii = new d(activity, str, mainNativeAdCallBack);
    }
}
