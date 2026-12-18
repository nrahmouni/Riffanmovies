package com.mbridge.msdk.dycreator.baseview.videoview.listener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface VideoViewEventListener {
    void onBufferingEnd();

    void onBufferingFail(String str);

    void onBufferingStart();

    void onPlayCompleted();

    void onPlayProgress(int i, int i2);

    void onPlayStart(String str);

    void onPlayerError(int i, String str);
}
