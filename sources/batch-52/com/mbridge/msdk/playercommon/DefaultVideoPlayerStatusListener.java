package com.mbridge.msdk.playercommon;

import com.mbridge.msdk.foundation.tools.o0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DefaultVideoPlayerStatusListener implements VideoPlayerStatusListener {
    public static final String TAG = "DefaultVideoPlayerStatusListener";

    public void onBufferingEnd() {
        o0.a(TAG, "OnBufferingEnd");
    }

    public void onBufferingStart(String str) {
        o0.a(TAG, "OnBufferingStart:" + str);
    }

    public void onBufferingTimeOut(String str) {
        o0.a(TAG, "onBufferingTimeOut:" + str);
    }

    public void onPlayCompleted() {
        o0.a(TAG, "onPlayCompleted");
    }

    public void onPlayError(String str) {
        o0.a(TAG, "onPlayError:" + str);
    }

    public void onPlayProgress(int i, int i2) {
        o0.a(TAG, "onPlayProgress:" + i + ",allDuration:" + i2);
    }

    public void onPlayProgressMS(int i, int i2) {
        o0.a(TAG, "onPlayProgressMS:");
    }

    public void onPlaySetDataSourceError(String str) {
        o0.a(TAG, "onPlaySetDataSourceError:" + str);
    }

    public void onPlayStarted(int i) {
        o0.a(TAG, "onPlayStarted:" + i);
    }
}
