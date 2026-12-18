package com.kc.openset.ad.listener;

import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@a
public interface OSETRewardListener extends OSETBaseListener {
    void onClick();

    void onClose(String str);

    void onReward(String str, double d);

    void onServiceResponse(int i);

    void onShow(String str);

    void onVideoEnd(String str);

    void onVideoStart();
}
