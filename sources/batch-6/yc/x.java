package yc;

import android.app.Activity;
import com.yk.e.pl.PreloadTask;
import com.yk.e.util.CoreUtils;

/* JADX INFO: compiled from: MainInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x implements PreloadTask.IPreloadCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: compiled from: MainInterstitial.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            c0 c0Var = x.this.b;
            synchronized (c0Var) {
                z = c0Var.D == 0;
            }
            if (z) {
                c0 c0Var2 = x.this.b;
                synchronized (c0Var2) {
                    c0Var2.D++;
                }
                x xVar = x.this;
                c0.Q(xVar.b, xVar.a);
            }
        }
    }

    public final void onCancel(int i) {
    }

    public x(c0 c0Var, Activity activity) {
        this.b = c0Var;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        boolean z;
        c0 c0Var = this.b;
        synchronized (c0Var) {
            z = c0Var.D == 0;
        }
        if (z) {
            c0 c0Var2 = this.b;
            synchronized (c0Var2) {
                c0Var2.D++;
            }
            this.b.m(str);
        }
    }

    public final void onSuccess(int i) {
        CoreUtils.addCacheVideoAdsID(this.a, c0.P(this.b));
        this.a.runOnUiThread(new a());
    }
}
