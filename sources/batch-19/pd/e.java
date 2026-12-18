package pd;

import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.iab.utils.VisibilityTracker;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class e implements VisibilityTracker.Callback {
    public final /* synthetic */ MraidWebView a;

    public /* synthetic */ e(MraidWebView mraidWebView) {
        this.a = mraidWebView;
    }

    public final void onVisibilityChanged(boolean z) {
        MraidWebView.c(this.a, z);
    }
}
