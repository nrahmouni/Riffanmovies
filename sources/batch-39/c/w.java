package c;

import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;

/* JADX INFO: compiled from: PangleRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class w implements PAGSdk.PAGInitCallback {
    public final /* synthetic */ b0 a;

    public w(b0 b0Var) {
        this.a = b0Var;
    }

    public final void fail(int i, String str) {
        this.a.D(i + ", " + str);
    }

    public final void success() {
        PAGRewardedAd.loadAd(this.a.E, new PAGRewardedRequest(), this.a.F);
    }
}
