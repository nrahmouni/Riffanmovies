package com.mbridge.msdk.out;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class MBSplashLoadWithCodeListener implements MBSplashLoadListener {
    public abstract void onLoadFailedWithCode(MBridgeIds mBridgeIds, int i, String str, int i2);

    public void onLoadFailed(MBridgeIds mBridgeIds, String str, int i) {
        onLoadFailedWithCode(mBridgeIds, com.mbridge.msdk.util.a.a(5000, str), str, i);
    }
}
