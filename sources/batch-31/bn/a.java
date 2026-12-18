package bn;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;

/* JADX INFO: compiled from: PanglePauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a implements PAGSdk.PAGInitCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ u b;

    public a(u uVar, Activity activity) {
        this.b = uVar;
        this.a = activity;
    }

    public final void fail(int i, String str) {
        this.b.D(i + ", " + str);
    }

    public final void success() {
        this.b.F.c(this.a);
        PAGNativeAd.loadAd(this.b.H, new PAGNativeRequest(), this.b.I);
    }
}
