package l;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;

/* JADX INFO: compiled from: PangleNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class z implements PAGSdk.PAGInitCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ a b;

    public z(a aVar, Activity activity) {
        this.b = aVar;
        this.a = activity;
    }

    public final void fail(int i, String str) {
        this.b.D(i + ", " + str);
    }

    public final void success() {
        this.b.B.c(this.a);
        PAGNativeAd.loadAd(this.b.F, new PAGNativeRequest(), this.b.G);
    }
}
