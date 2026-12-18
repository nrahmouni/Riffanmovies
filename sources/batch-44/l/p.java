package l;

import android.app.Activity;
import com.mbridge.msdk.out.MBMultiStateEnum;
import com.mbridge.msdk.out.MBNativeAdvancedHandler;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: MintegralNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class p implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ b b;

    public p(b bVar, Activity activity) {
        this.b = bVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(i + ", " + str);
    }

    public final void onSuccess() {
        int i;
        int i2;
        b bVar = this.b;
        i.e eVar = ((j.d) bVar).j;
        if (eVar == null || (i = eVar.d) == 0) {
            i = 1056;
        }
        if (eVar == null || (i2 = eVar.e) == 0) {
            i2 = 465;
        }
        b.O(bVar, i, i2);
        b bVar2 = this.b;
        b.P(bVar2, new MBNativeAdvancedHandler(this.a, b.S(bVar2), b.R(this.b)));
        b.N(this.b).setNativeViewSize((int) (((double) b.W(this.b)) * 1.28d), b.W(this.b));
        b.N(this.b).setCloseButtonState(MBMultiStateEnum.negative);
        b.N(this.b).setPlayMuteState(1);
        b.N(this.b).autoLoopPlay(3);
        b.N(this.b).setAdListener(b.V(this.b));
        b.N(this.b).load();
    }
}
