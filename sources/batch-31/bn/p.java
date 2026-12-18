package bn;

import android.app.Activity;
import com.mbridge.msdk.out.MBMultiStateEnum;
import com.mbridge.msdk.out.MBNativeAdvancedHandler;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: MintegralPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class p implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ y b;

    public p(y yVar, Activity activity) {
        this.b = yVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(i + ", " + str);
    }

    public final void onSuccess() {
        int i;
        int i2;
        y yVar = this.b;
        i.e eVar = ((j.d) yVar).j;
        if (eVar == null || (i = eVar.d) == 0) {
            i = 1000;
        }
        if (eVar == null || (i2 = eVar.e) == 0) {
            i2 = 570;
        }
        y.T(yVar, i, i2);
        y yVar2 = this.b;
        y.V(yVar2, new MBNativeAdvancedHandler(this.a, y.Y(yVar2), y.X(this.b)));
        MBNativeAdvancedHandler mBNativeAdvancedHandlerS = y.S(this.b);
        int i3 = this.b.B;
        mBNativeAdvancedHandlerS.setNativeViewSize((int) (((double) i3) * 1.28d), i3);
        y.S(this.b).setCloseButtonState(MBMultiStateEnum.negative);
        y yVar3 = this.b;
        if (yVar3.D) {
            y.S(yVar3).setPlayMuteState(2);
        } else {
            y.S(yVar3).setPlayMuteState(1);
        }
        y.S(this.b).autoLoopPlay(3);
        y.S(this.b).setAdListener(y.c0(this.b));
        y.S(this.b).load();
    }
}
