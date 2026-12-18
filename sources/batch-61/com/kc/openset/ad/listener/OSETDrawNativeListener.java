package com.kc.openset.ad.listener;

import android.view.View;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@a
public interface OSETDrawNativeListener extends OSETBaseListener {
    void onClicked(View view);

    void onLoad(View view);

    void onShow(View view);

    void onVideoAdComplete(View view);

    void onVideoAdContinuePlay(View view);

    void onVideoAdPaused(View view);

    void onVideoAdStartPlay(View view);
}
