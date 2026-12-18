package com.kc.openset;

import com.kc.openset.ad.listener.OSETBaseListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public interface OSETVideoListener extends OSETBaseListener {
    void onClick();

    void onClose(String str);

    void onLoad();

    void onReward(String str, int i);

    void onServiceResponse(int i);

    void onShow(String str);

    void onVideoEnd(String str);

    void onVideoStart();
}
