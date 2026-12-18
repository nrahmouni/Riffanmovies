package com.yk.e.callBack;

import com.yk.e.object.AdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface MainFloatViewCallback extends MainAdCallBack {
    void onAdClose();

    void onAdHide();

    void onAdLoaded();

    void onAdShow(AdInfo adInfo);
}
