package c;

import com.ironsource.mediationsdk.IronSource;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: IronSourceRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l implements IComCallback {
    public final /* synthetic */ x a;

    public l(x xVar) {
        this.a = xVar;
    }

    public final void onFailed(int i, String str) {
        this.a.B(str);
    }

    public final void onSuccess() {
        IronSource.loadRewardedVideo();
    }
}
