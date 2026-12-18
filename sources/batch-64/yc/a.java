package yc;

import android.app.Activity;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: MintegralInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ y b;

    public a(y yVar, Activity activity) {
        this.b = yVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(i + ", " + str);
    }

    public final void onSuccess() {
        y yVar = this.b;
        y.Q(yVar, new MBNewInterstitialHandler(this.a, y.R(yVar), y.O(this.b)));
        y yVar2 = this.b;
        if (yVar2.A) {
            y.P(yVar2).playVideoMute(2);
        } else {
            y.P(yVar2).playVideoMute(1);
        }
        y.P(this.b).setInterstitialVideoListener(y.S(this.b));
        y.P(this.b).load();
    }
}
