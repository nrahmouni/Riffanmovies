package yc;

import com.ironsource.mediationsdk.IronSource;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: IronSourceInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class n implements IComCallback {
    public final /* synthetic */ z a;

    public n(z zVar) {
        this.a = zVar;
    }

    public final void onFailed(int i, String str) {
        this.a.B(str);
    }

    public final void onSuccess() {
        IronSource.loadInterstitial();
    }
}
