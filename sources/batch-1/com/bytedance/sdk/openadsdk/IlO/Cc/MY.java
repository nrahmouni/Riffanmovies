package com.bytedance.sdk.openadsdk.IlO.Cc;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class MY implements PAGRewardedAdLoadListener {
    private final PAGRewardedAdLoadListener IlO;

    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.IlO.Cc.MY.2
            @Override // java.lang.Runnable
            public void run() {
                if (MY.this.IlO != null) {
                    MY.this.IlO.onAdLoaded(pAGRewardedAd);
                }
            }
        });
    }

    public void onError(final int i, final String str) {
        if (this.IlO == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.IlO.Cc.MY.1
            @Override // java.lang.Runnable
            public void run() {
                if (MY.this.IlO != null) {
                    MY.this.IlO.onError(i, str);
                }
            }
        });
    }

    public MY(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.IlO = pAGRewardedAdLoadListener;
    }
}
