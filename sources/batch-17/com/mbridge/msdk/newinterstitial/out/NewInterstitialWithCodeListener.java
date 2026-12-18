package com.mbridge.msdk.newinterstitial.out;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.util.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class NewInterstitialWithCodeListener implements NewInterstitialListener {
    public abstract void onResourceLoadFailWithCode(MBridgeIds mBridgeIds, int i, String str);

    public abstract void onShowFailWithCode(MBridgeIds mBridgeIds, int i, String str);

    public void onResourceLoadFail(MBridgeIds mBridgeIds, String str) {
        onResourceLoadFailWithCode(mBridgeIds, a.a(IronSourceError.ERROR_CAPPING_VALIDATION_FAILED, str), str);
    }

    public void onShowFail(MBridgeIds mBridgeIds, String str) {
        onShowFailWithCode(mBridgeIds, a.b(IronSourceError.ERROR_CAPPING_VALIDATION_FAILED, str), str);
    }
}
