package k;

import android.app.Activity;
import com.mbridge.msdk.out.MBSplashHandler;
import com.mbridge.msdk.out.ZoomOutTypeEnum;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: MintegralSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class i0 implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ w b;

    public i0(w wVar, Activity activity) {
        this.b = wVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(i + ", " + str);
    }

    public final void onSuccess() {
        w.Q(this.b, new MBSplashHandler(w.R(this.b), w.O(this.b)));
        w.P(this.b).setSupportZoomOut(true);
        w.P(this.b).createZoomOutByType(ZoomOutTypeEnum.BigView);
        w.P(this.b).setLoadTimeOut(w.T(this.b));
        w.P(this.b).setSplashLoadListener(w.S(this.b));
        w.P(this.b).setSplashShowListener(w.U(this.b));
        w.P(this.b).setOrientation(aj.l.t(this.a) ? 2 : 1);
        w.P(this.b).preLoad();
    }
}
