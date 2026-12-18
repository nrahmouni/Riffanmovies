package com.yk.e.view;

import android.app.Activity;
import android.view.ViewGroup;
import bj.e;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class MainSplashAd {
    public e IL1Iii;

    public void destroy() {
        e eVar = this.IL1Iii;
        if (eVar != null) {
            eVar.Y();
        } else {
            AdLog.ad("开屏广告实例为空，请先进行实例化！！！");
        }
    }

    public boolean isExpired() {
        e eVar = this.IL1Iii;
        if (eVar != null) {
            return eVar.w();
        }
        AdLog.ad("开屏广告实例为空，请先进行实例化！！！");
        return true;
    }

    public void loadAd() {
        e eVar = this.IL1Iii;
        if (eVar != null) {
            eVar.t();
        } else {
            AdLog.ad("开屏广告实例为空，请先进行实例化！！！");
        }
    }

    public void setLoadTimeOut(int i) {
        e eVar = this.IL1Iii;
        if (eVar != null) {
            eVar.f(i);
        } else {
            AdLog.ad("开屏广告实例为空，请先进行实例化！！！");
        }
    }

    public void setVideoHasVoice(boolean z) {
        e eVar = this.IL1Iii;
        if (eVar != null) {
            eVar.W(z);
        } else {
            AdLog.ad("开屏广告实例为空，请先进行实例化！！！");
        }
    }

    public void showAd() {
        e eVar = this.IL1Iii;
        if (eVar != null) {
            eVar.X();
        } else {
            AdLog.ad("开屏广告实例为空，请先进行实例化！！！");
        }
    }

    public MainSplashAd(Activity activity, String str, ViewGroup viewGroup, MainSplashAdCallBack mainSplashAdCallBack) {
        this.IL1Iii = new e(activity, str, viewGroup, mainSplashAdCallBack);
    }
}
