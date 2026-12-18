package d;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;

/* JADX INFO: compiled from: PangleNativeView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h extends PAGNativeAdInteractionCallback {
    public final /* synthetic */ c a;

    public h(c cVar) {
        this.a = cVar;
    }

    public final void onAdClicked() {
        super.onAdClicked();
        if (c.b(this.a) != null) {
            c.b(this.a).onAdClick();
        }
    }

    public final void onAdDismissed() {
        super.onAdDismissed();
        if (c.b(this.a) != null) {
            c.b(this.a).onAdClose();
        }
    }

    public final void onAdShowed() {
        super.onAdShowed();
        if (c.b(this.a) != null) {
            c.b(this.a).IL1Iii();
        }
    }
}
