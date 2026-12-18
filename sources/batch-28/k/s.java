package k;

import com.yk.e.pl.PreloadTask;
import com.yk.e.util.CoreUtils;

/* JADX INFO: compiled from: MainSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class s implements PreloadTask.IPreloadCallback {
    public final /* synthetic */ x a;

    /* JADX INFO: compiled from: MainSplash.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            x xVar = s.this.a;
            if (xVar.K) {
                return;
            }
            xVar.K = true;
            xVar.J = true;
            x.Q(xVar, xVar.F);
        }
    }

    public final void onCancel(int i) {
    }

    public s(x xVar) {
        this.a = xVar;
    }

    public final void onFailed(int i, String str) {
        x xVar = this.a;
        xVar.K = true;
        xVar.m(str);
    }

    public final void onSuccess(int i) {
        x xVar = this.a;
        CoreUtils.addCacheVideoAdsID(xVar.F, ((j.d) xVar).i);
        this.a.F.runOnUiThread(new a());
    }
}
