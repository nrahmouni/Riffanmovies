package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Bc implements PAGRewardedAdLoadListener {
    public final PAGRewardedAdLoadListener IlO;

    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.IlO != null) {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Bc.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = Bc.this.IlO;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
                    }
                }
            });
        }
    }

    public void onError(final int i, final String str) {
        if (this.IlO != null) {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Bc.1
                @Override // java.lang.Runnable
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = Bc.this.IlO;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onError(i, str);
                    }
                }
            });
        }
    }

    public Bc(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.IlO = pAGRewardedAdLoadListener;
    }
}
