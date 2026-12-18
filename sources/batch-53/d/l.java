package d;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;

/* JADX INFO: compiled from: PangleNativeView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class l implements PAGVideoAdListener {
    public final /* synthetic */ c a;

    public l(c cVar) {
        this.a = cVar;
    }

    public final void onVideoAdComplete() {
        c.a aVar = this.a.b;
        if (aVar != null) {
            aVar.onVideoAdComplete();
        }
    }

    public final void onVideoAdPaused() {
        c.a aVar = this.a.b;
        if (aVar != null) {
            aVar.onVideoAdPaused();
        }
    }

    public final void onVideoAdPlay() {
        c.a aVar = this.a.b;
        if (aVar != null) {
            aVar.onVideoAdPlay();
        }
    }

    public final void onVideoError() {
        c.a aVar = this.a.b;
        if (aVar != null) {
            aVar.onVideoError();
        }
    }
}
