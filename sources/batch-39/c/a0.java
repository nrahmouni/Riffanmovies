package c;

import android.app.Activity;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: MintegralRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a0 implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ a b;

    public a0(a aVar, Activity activity) {
        this.b = aVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(i + ", " + str);
    }

    public final void onSuccess() {
        a aVar = this.b;
        a.P(aVar, new MBRewardVideoHandler(this.a, a.Q(aVar), a.N(this.b)));
        a.O(this.b).setRewardVideoListener(a.S(this.b));
        a.O(this.b).playVideoMute(2);
        a.O(this.b).load();
    }
}
