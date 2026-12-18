package com.yk.e.view;

import android.app.Activity;
import bj.h;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.util.AdLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MainPauseInterstitialAdLoader {
    public h IL1Iii;

    public void destroyView() {
        h hVar = this.IL1Iii;
        if (hVar != null) {
            hVar.Z();
        } else {
            AdLog.ad("暂停插屏广告实例为空，请先进行实例化！！！");
        }
    }

    public boolean isExpired() {
        h hVar = this.IL1Iii;
        if (hVar != null) {
            return hVar.w();
        }
        AdLog.ad("暂停插屏广告实例为空，请先进行实例化！！！");
        return true;
    }

    public void loadAd() {
        h hVar = this.IL1Iii;
        if (hVar != null) {
            hVar.t();
        } else {
            AdLog.ad("暂停插屏广告实例为空，请先进行实例化！！！");
        }
    }

    public void setExpressWH(int i2, int i4) {
        h hVar = this.IL1Iii;
        if (hVar != null) {
            hVar.W(i2, i4);
        } else {
            AdLog.ad("暂停插屏广告实例为空，请先进行实例化！！！");
        }
    }

    public void setLoadTimeOut(int i2) {
        h hVar = this.IL1Iii;
        if (hVar != null) {
            hVar.f(i2);
        } else {
            AdLog.ad("暂停插屏广告实例为空，请先进行实例化！！！");
        }
    }

    public void setRelease(boolean z) {
        h hVar = this.IL1Iii;
        if (hVar != null) {
            hVar.X(z);
        } else {
            AdLog.ad("暂停插屏广告实例为空，请先进行实例化！！！");
        }
    }

    public void setVideoHasVoice(boolean z) {
        h hVar = this.IL1Iii;
        if (hVar != null) {
            hVar.Y(z);
        } else {
            AdLog.ad("暂停插屏广告实例为空，请先进行实例化！！！");
        }
    }

    public MainPauseInterstitialAdLoader(Activity activity, String str, MainMaterialCallback mainMaterialCallback) {
        this.IL1Iii = new h(activity, str, mainMaterialCallback);
    }
}
