package com.bytedance.sdk.openadsdk.core.EO;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class lEW implements PAGBannerAdWrapperListener {
    private final PAGBannerAdInteractionListener IlO;

    public void onRenderFail(View view, String str, int i) {
    }

    public void onRenderSuccess(View view, float f, float f2) {
    }

    public void onAdClicked() {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.IlO;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdClicked();
        }
    }

    public void onAdDismissed() {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.IlO;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdDismissed();
        }
    }

    public void onAdShow(View view, int i) {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.IlO;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdShowed();
        }
    }

    public lEW(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        this.IlO = pAGBannerAdInteractionListener;
    }
}
