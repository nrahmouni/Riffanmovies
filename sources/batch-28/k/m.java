package k;

import com.ironsource.mediationsdk.IronSource;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: IronSourceSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class m implements IComCallback {
    public final /* synthetic */ b0 a;

    public m(b0 b0Var) {
        this.a = b0Var;
    }

    public final void onFailed(int i, String str) {
        this.a.B(str);
    }

    public final void onSuccess() {
        IronSource.loadInterstitial();
    }
}
