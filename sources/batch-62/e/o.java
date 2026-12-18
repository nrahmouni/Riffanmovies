package e;

import android.app.Activity;
import com.mbridge.msdk.out.MBMultiStateEnum;
import com.mbridge.msdk.out.MBNativeAdvancedHandler;
import com.yk.e.inf.IComCallback;
import com.yk.e.util.IDUtil;

/* JADX INFO: compiled from: MintegralWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class o implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ b b;

    public o(b bVar, Activity activity) {
        this.b = bVar;
        this.a = activity;
    }

    public final void onFailed(int i2, String str) {
        this.b.B(i2 + ", " + str);
    }

    public final void onSuccess() {
        int dimensionPixelOffset = this.a.getResources().getDimensionPixelOffset(IDUtil.getDimen(this.a, "dp_135"));
        b.Y(this.b, dimensionPixelOffset);
        b bVar = this.b;
        b.Z(bVar, new MBNativeAdvancedHandler(this.a, b.a0(bVar), b.W(this.b)));
        b.X(this.b).setNativeViewSize((int) (((double) dimensionPixelOffset) * 1.28d), dimensionPixelOffset);
        b.X(this.b).setCloseButtonState(MBMultiStateEnum.negative);
        b.X(this.b).setPlayMuteState(1);
        b.X(this.b).autoLoopPlay(3);
        b.X(this.b).setAdListener(b.c0(this.b));
        b.X(this.b).load();
    }
}
