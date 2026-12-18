package e;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;

/* JADX INFO: compiled from: PangleWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class y implements PAGSdk.PAGInitCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ a b;

    public y(a aVar, Activity activity) {
        this.b = aVar;
        this.a = activity;
    }

    public final void fail(int i2, String str) {
        this.b.D(i2 + ", " + str);
    }

    public final void success() {
        a.X(this.b).c(this.a);
        PAGNativeAd.loadAd(a.Y(this.b), new PAGNativeRequest(), a.W(this.b));
    }
}
