package bn;

import com.yk.e.pl.BaseAdPlayer;
import com.yk.e.pl.PreloadTask;

/* JADX INFO: compiled from: MainPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class k implements PreloadTask.IPreloadCallback {
    public final /* synthetic */ o a;

    /* JADX INFO: compiled from: MainPauseInterstitial.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: bn.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MainPauseInterstitial.java */
        public class C0003a implements BaseAdPlayer.IPreparedCallback {
            public C0003a() {
            }

            public final void onPrepared() {
                k.this.a.G();
                o oVar = k.this.a;
                o.V(oVar, ((j.d) oVar).i);
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            o oVar = k.this.a;
            if (oVar.I) {
                return;
            }
            oVar.I = true;
            oVar.H = true;
            oVar.G.IL1Iii(oVar.F, ((j.d) oVar).i, ((q) oVar).D, new C0003a());
        }
    }

    public final void onCancel(int i) {
    }

    public k(o oVar) {
        this.a = oVar;
    }

    public final void onFailed(int i, String str) {
        o oVar = this.a;
        oVar.I = true;
        oVar.m(str);
    }

    public final void onSuccess(int i) {
        this.a.F.runOnUiThread(new a());
    }
}
