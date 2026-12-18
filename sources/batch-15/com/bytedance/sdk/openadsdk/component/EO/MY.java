package com.bytedance.sdk.openadsdk.component.EO;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class MY implements PAGInterstitialAdLoadListener {
    public final PAGInterstitialAdLoadListener IlO;

    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.IlO != null) {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.EO.MY.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = MY.this.IlO;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
                    }
                }
            });
        }
    }

    public void onError(final int i, final String str) {
        if (this.IlO != null) {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.EO.MY.1
                @Override // java.lang.Runnable
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = MY.this.IlO;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onError(i, str);
                    }
                }
            });
        }
    }

    public MY(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.IlO = pAGInterstitialAdLoadListener;
    }
}
