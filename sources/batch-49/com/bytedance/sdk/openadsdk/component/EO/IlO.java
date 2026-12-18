package com.bytedance.sdk.openadsdk.component.EO;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO implements com.bytedance.sdk.openadsdk.IlO.EO.MY {
    private final PAGInterstitialAdInteractionListener IlO;

    public void IlO() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.IlO;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdShowed();
        }
    }

    public void MY() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.IlO;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.IlO;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdClicked();
        }
    }

    public IlO(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.IlO = pAGInterstitialAdInteractionListener;
    }
}
