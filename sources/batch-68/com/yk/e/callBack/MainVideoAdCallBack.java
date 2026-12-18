package com.yk.e.callBack;

import com.yk.e.object.AdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface MainVideoAdCallBack extends MainAdCallBack {
    void onAdClose();

    void onAdShow(AdInfo adInfo);

    void onAdVideoCache();

    void onAdVideoComplete();
}
