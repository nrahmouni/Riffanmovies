package yc;

import android.app.Activity;
import com.vungle.ads.InterstitialAd;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: VungleInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class k extends u {
    public Activity B;
    public MainInterstitialAdCallBack C;
    public InterstitialAd F;
    public boolean D = false;
    public boolean E = false;
    public String G = "";
    public String H = "";

    public final void B(String str) {
        if (this.E) {
            return;
        }
        super.B(str);
    }

    @Override // yc.u
    public final void L(Activity activity, j.p.a aVar) {
        this.B = activity;
        this.C = aVar;
        i.e eVar = ((j.d) this).j;
        this.G = eVar.a;
        this.H = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.G);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.H);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity.getApplicationContext(), this.G, new m(this, activity));
    }

    @Override // yc.u
    public final void N() {
        try {
            InterstitialAd interstitialAd = this.F;
            if (interstitialAd == null || !interstitialAd.canPlayAd().booleanValue()) {
                B("interstitialAd cannot play!");
            } else {
                this.F.play(this.B);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
