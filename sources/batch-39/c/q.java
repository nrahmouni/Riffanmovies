package c;

import com.yk.e.pl.PreloadTask;
import com.yk.e.util.CoreUtils;

/* JADX INFO: compiled from: MainRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q implements PreloadTask.IPreloadCallback {
    public final /* synthetic */ v a;

    /* JADX INFO: compiled from: MainRewardVideo.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            v vVar = q.this.a;
            if (vVar.E) {
                return;
            }
            vVar.E = true;
            vVar.D = true;
            v.O(vVar, vVar.B);
        }
    }

    @Override // com.yk.e.pl.PreloadTask.IPreloadCallback
    public final void onCancel(int i) {
    }

    public q(v vVar) {
        this.a = vVar;
    }

    @Override // com.yk.e.pl.PreloadTask.IPreloadCallback
    public final void onFailed(int i, String str) {
        v vVar = this.a;
        vVar.E = true;
        vVar.m(str);
    }

    @Override // com.yk.e.pl.PreloadTask.IPreloadCallback
    public final void onSuccess(int i) {
        v vVar = this.a;
        CoreUtils.addCacheVideoAdsID(vVar.B, ((j.d) vVar).i);
        this.a.B.runOnUiThread(new a());
    }
}
