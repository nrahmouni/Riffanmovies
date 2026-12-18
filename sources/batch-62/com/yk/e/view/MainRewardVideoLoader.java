package com.yk.e.view;

import android.app.Activity;
import bj.g;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MainRewardVideoLoader {
    public g IL1Iii;

    public boolean isExpired() {
        g gVar = this.IL1Iii;
        if (gVar != null) {
            return gVar.w();
        }
        AdLog.ad("激励视频广告实例为空，请先进行实例化！！！");
        return true;
    }

    public void loadAd() {
        g gVar = this.IL1Iii;
        if (gVar != null) {
            gVar.t();
        } else {
            AdLog.ad("激励视频广告实例为空，请先进行实例化！！！");
        }
    }

    public void setExtraMsg(String str) {
        g gVar = this.IL1Iii;
        if (gVar != null) {
            gVar.Z(str);
        } else {
            AdLog.ad("激励视频广告实例为空，请先进行实例化！！！");
        }
    }

    public void setLoadTimeOut(int i2) {
        g gVar = this.IL1Iii;
        if (gVar != null) {
            gVar.f(i2);
        } else {
            AdLog.ad("激励视频广告实例为空，请先进行实例化！！！");
        }
    }

    public void setOrientation(int i2) {
        g gVar = this.IL1Iii;
        if (gVar != null) {
            gVar.W(i2);
        } else {
            AdLog.ad("激励视频广告实例为空，请先进行实例化！！！");
        }
    }

    public void setUserID(String str) {
        g gVar = this.IL1Iii;
        if (gVar != null) {
            gVar.X(str);
        } else {
            AdLog.ad("激励视频广告实例为空，请先进行实例化！！！");
        }
    }

    public void showAd() {
        g gVar = this.IL1Iii;
        if (gVar != null) {
            gVar.Y();
        } else {
            AdLog.ad("激励视频广告实例为空，请先进行实例化！！！");
        }
    }

    public MainRewardVideoLoader(Activity activity, String str, MainRewardVideoAdCallBack mainRewardVideoAdCallBack) {
        this.IL1Iii = new g(activity, str, mainRewardVideoAdCallBack);
    }
}
