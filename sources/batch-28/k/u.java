package k;

import android.app.Activity;
import android.view.ViewGroup;
import com.vungle.ads.InterstitialAd;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: VungleSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class u extends t {
    public Activity B;
    public MainSplashAdCallBack C;
    public boolean D = false;
    public boolean E = false;
    public String F = "";
    public String G = "";
    public InterstitialAd H;

    public final void B(String str) {
        if (this.E) {
            return;
        }
        super.B(str);
    }

    @Override // k.t
    public final void L(Activity activity, ViewGroup viewGroup, j.h.a aVar) {
        this.B = activity;
        this.C = aVar;
        this.D = false;
        this.E = false;
        i.e eVar = ((j.d) this).j;
        this.F = eVar.a;
        this.G = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.F);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.G);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity.getApplicationContext(), this.F, new z(this, activity));
    }

    @Override // k.t
    public final void N() {
        try {
            Activity activity = this.B;
            if (activity == null || activity.isFinishing()) {
                B("SplashAD activity is finish!");
            } else {
                InterstitialAd interstitialAd = this.H;
                if (interstitialAd == null || !interstitialAd.canPlayAd().booleanValue()) {
                    B("SplashAD cannot play!");
                } else {
                    this.H.play(this.B);
                }
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
