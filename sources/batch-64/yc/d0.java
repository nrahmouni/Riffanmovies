package yc;

import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;

/* JADX INFO: compiled from: PangleInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d0 implements PAGSdk.PAGInitCallback {
    public final /* synthetic */ e0 a;

    public d0(e0 e0Var) {
        this.a = e0Var;
    }

    public final void fail(int i, String str) {
        this.a.D(i + ", " + str);
    }

    public final void success() {
        PAGInterstitialAd.loadAd(this.a.F, new PAGInterstitialRequest(), this.a.G);
    }
}
