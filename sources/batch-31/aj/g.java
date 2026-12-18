package aj;

import android.app.Activity;
import com.yk.e.I1I;
import com.yk.e.object.MainParams;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: ComUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Activity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainParams f22c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f23d;
    public final /* synthetic */ Runnable e;

    public g(int i, Activity activity, MainParams mainParams, Runnable runnable, String str) {
        this.a = i;
        this.b = activity;
        this.f22c = mainParams;
        this.f23d = str;
        this.e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sbIL1Iii = I1I.IL1Iii("forceAdClick adType ");
        sbIL1Iii.append(this.a);
        AdLog.d(sbIL1Iii.toString());
        h.a().b(this.b, this.a, this.f22c, this.f23d);
        Runnable runnable = this.e;
        if (runnable != null) {
            runnable.run();
        }
    }
}
