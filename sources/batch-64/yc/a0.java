package yc;

import aj.i0;
import android.app.Activity;
import android.os.Handler;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: ApplovinInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a0 extends u {
    public MainInterstitialAdCallBack B;
    public MaxInterstitialAd C;
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public String G = "";
    public a H = new a();

    /* JADX INFO: compiled from: ApplovinInterstitial.java */
    public class a implements MaxAdListener {
        public a() {
        }

        public final void onAdClicked(MaxAd maxAd) {
            a0.this.B.onAdClick();
        }

        public final void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            a0.this.B(maxError.getCode() + ", " + maxError.getMessage());
        }

        public final void onAdDisplayed(MaxAd maxAd) {
            a0 a0Var = a0.this;
            a0Var.B.onAdShow(aj.l.f(maxAd, ((j.d) a0Var).e));
        }

        public final void onAdHidden(MaxAd maxAd) {
            AdLog.d("interstitialAd load next ad");
            a0.this.C.loadAd();
            a0.this.F = true;
            a0.this.B.onAdClose();
        }

        public final void onAdLoadFailed(String str, MaxError maxError) {
            a0.this.B(maxError.getCode() + ", " + maxError.getMessage());
        }

        public final void onAdLoaded(MaxAd maxAd) {
            if (a0.this.E) {
                return;
            }
            a0.this.D = true;
            a0.this.p(maxAd.getRevenue());
            a0 a0Var = a0.this;
            StringBuilder sbIL1Iii = I1I.IL1Iii("applovin_");
            sbIL1Iii.append(maxAd.getNetworkName());
            a0Var.J(sbIL1Iii.toString());
            a0.this.A(maxAd);
            if (!a0.this.F) {
                a0.this.B.onAdLoaded();
                return;
            }
            i0.a aVar = new i0.a();
            aVar.c(a0.this.C);
            aVar.b(maxAd);
            i0.b().c(a0.this.G, aVar);
            a0.this.F = false;
        }
    }

    public final boolean C() {
        return true;
    }

    public final boolean E() {
        try {
            MaxInterstitialAd maxInterstitialAd = this.C;
            if (maxInterstitialAd != null) {
                return true ^ maxInterstitialAd.isReady();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
        return true;
    }

    public final void B(String str) {
        if (this.E || this.F) {
            return;
        }
        this.E = true;
        super.B(str);
    }

    @Override // yc.u
    public final void L(Activity activity, j.p.a aVar) {
        this.B = aVar;
        try {
            this.G = ((j.d) this).j.c;
            AdLog.d("unitID " + this.G);
            ILil.ILil(activity.getApplicationContext(), new c(this, activity));
            if (((j.d) this).r) {
                AdLog.d("refreshAdCache, do not turn on the countdown");
            } else {
                new Handler().postDelayed(new i(this), ((j.f) this).w);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }

    @Override // yc.u
    public final void N() {
        try {
            MaxInterstitialAd maxInterstitialAd = this.C;
            if (maxInterstitialAd == null) {
                B("ChannelAD is null!");
            } else if (maxInterstitialAd.isReady()) {
                this.C.showAd(((j.d) this).e);
            } else {
                B("ChannelAD is not ready!");
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
