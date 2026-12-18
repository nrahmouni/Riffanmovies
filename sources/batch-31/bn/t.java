package bn;

import com.yk.e.adview.PauseInterstitialView;
import com.yk.e.callBack.MainMaterialCallback;

/* JADX INFO: compiled from: MainPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class t implements PauseInterstitialView.ILil {
    public final /* synthetic */ o a;

    public t(o oVar) {
        this.a = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        MainMaterialCallback mainMaterialCallback = this.a.E;
        if (mainMaterialCallback != null) {
            mainMaterialCallback.onAdClick();
        }
    }

    public final void b() {
        this.a.E.onAdVideoStart();
        this.a.w(new Runnable() { // from class: bn.s
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        });
    }

    public final void d() {
        o oVar = this.a;
        oVar.E.onAdShow(aj.l.f(null, ((j.d) oVar).e));
    }

    public final void e() {
        this.a.E.onAdClose();
    }
}
