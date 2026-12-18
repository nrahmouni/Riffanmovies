package com.vungle.ads.internal.presenter;

import com.vungle.ads.VungleError;
import wh.p;

/* JADX INFO: compiled from: AdPlayCallback.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class AdPlayCallbackWrapper implements AdPlayCallback {
    private final AdPlayCallback adPlayCallback;

    public void onAdClick(String str) {
        this.adPlayCallback.onAdClick(str);
    }

    public void onAdEnd(String str) {
        this.adPlayCallback.onAdEnd(str);
    }

    public void onAdImpression(String str) {
        this.adPlayCallback.onAdImpression(str);
    }

    public void onAdLeftApplication(String str) {
        this.adPlayCallback.onAdLeftApplication(str);
    }

    public void onAdRewarded(String str) {
        this.adPlayCallback.onAdRewarded(str);
    }

    public void onAdStart(String str) {
        this.adPlayCallback.onAdStart(str);
    }

    public void onFailure(VungleError vungleError) {
        p.g(vungleError, "error");
        this.adPlayCallback.onFailure(vungleError);
    }

    public AdPlayCallbackWrapper(AdPlayCallback adPlayCallback) {
        p.g(adPlayCallback, "adPlayCallback");
        this.adPlayCallback = adPlayCallback;
    }
}
