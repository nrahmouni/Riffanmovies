package com.yk.e.view;

import android.app.Activity;
import bj.a;
import com.yk.e.callBack.MainMRECCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class MainMRECAd {
    public a IL1Iii;

    public boolean isExpired() {
        a aVar = this.IL1Iii;
        if (aVar != null) {
            return aVar.w();
        }
        AdLog.ad("MREC广告实例为空，请先进行实例化！！！");
        return true;
    }

    public void loadAd() {
        a aVar = this.IL1Iii;
        if (aVar != null) {
            aVar.t();
        } else {
            AdLog.ad("MREC广告实例为空，请先进行实例化！！！");
        }
    }

    public void setExpressWH(int i, int i2) {
        a aVar = this.IL1Iii;
        if (aVar != null) {
            aVar.W(i, i2);
        } else {
            AdLog.ad("MREC广告实例为空，请先进行实例化！！！");
        }
    }

    public void setLoadTimeOut(int i) {
        a aVar = this.IL1Iii;
        if (aVar != null) {
            aVar.f(i);
        } else {
            AdLog.ad("MREC广告实例为空，请先进行实例化！！！");
        }
    }

    public MainMRECAd(Activity activity, String str, MainMRECCallBack mainMRECCallBack) {
        this.IL1Iii = new a(activity, str, mainMRECCallBack);
    }
}
