package com.mbridge.msdk.out;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class NativeAdWithCodeListener implements NativeListener.NativeAdListener {
    public abstract void onAdLoadErrorWithCode(int i, String str);

    public void onAdLoadError(String str) {
        onAdLoadErrorWithCode(com.mbridge.msdk.util.a.a(1000, str), str);
    }
}
