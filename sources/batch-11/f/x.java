package f;

import android.app.Activity;
import com.mbridge.msdk.out.MBMultiStateEnum;
import com.mbridge.msdk.out.MBNativeAdvancedHandler;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: MintegralBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ q b;

    /* JADX INFO: compiled from: MintegralBanner.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            x xVar = x.this;
            q qVar = xVar.b;
            qVar.E = new MBNativeAdvancedHandler(xVar.a, qVar.H, x.this.b.I);
            MBNativeAdvancedHandler mBNativeAdvancedHandler = x.this.b.E;
            int i = x.this.b.B;
            mBNativeAdvancedHandler.setNativeViewSize((int) (((double) i) * 1.28d), i);
            x.this.b.E.setCloseButtonState(MBMultiStateEnum.negative);
            x.this.b.E.setPlayMuteState(1);
            x.this.b.E.autoLoopPlay(3);
            x.this.b.E.setAdListener(x.this.b.J);
            x.this.b.E.load();
        }
    }

    public x(q qVar, Activity activity) {
        this.b = qVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(i + ", " + str);
    }

    public final void onSuccess() {
        int i;
        int i2;
        q qVar = this.b;
        i.e eVar = ((j.d) qVar).j;
        if (eVar == null || (i = eVar.d) == 0) {
            i = 1000;
        }
        if (eVar == null || (i2 = eVar.e) == 0) {
            i2 = 570;
        }
        q.Q(qVar, i, i2);
        this.a.runOnUiThread(new a());
    }
}
