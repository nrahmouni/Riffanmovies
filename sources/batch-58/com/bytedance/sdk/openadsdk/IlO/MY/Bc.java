package com.bytedance.sdk.openadsdk.IlO.MY;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class Bc implements vCE {
    private final PAGNativeAdInteractionListener IlO;

    @Override // com.bytedance.sdk.openadsdk.IlO.MY.vCE
    public void IlO(PAGNativeAd pAGNativeAd) {
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.Bc.2
            @Override // java.lang.Runnable
            public void run() {
                if (Bc.this.IlO != null) {
                    Bc.this.IlO.onAdShowed();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IlO.MY.vCE
    public boolean MY() {
        return this.IlO != null;
    }

    public void onAdClicked() {
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.Bc.1
            @Override // java.lang.Runnable
            public void run() {
                if (Bc.this.IlO != null) {
                    Bc.this.IlO.onAdClicked();
                }
            }
        });
    }

    public Bc(PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        this.IlO = pAGNativeAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.IlO.MY.vCE
    public void IlO() {
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.Bc.3
            @Override // java.lang.Runnable
            public void run() {
                if (Bc.this.IlO != null) {
                    Bc.this.IlO.onAdDismissed();
                }
            }
        });
    }
}
