package k;

import android.app.Activity;
import android.os.Handler;
import android.view.ViewGroup;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.sdk.AppLovinSdk;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: ApplovinSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c0 extends t {
    public Activity B;
    public MainSplashAdCallBack C;
    public MaxAppOpenAd D;
    public boolean E = false;
    public boolean F = false;
    public String G = "";
    public a H = new a();

    /* JADX INFO: compiled from: ApplovinSplash.java */
    public class a implements MaxAdListener {
        public a() {
        }

        public final void onAdClicked(MaxAd maxAd) {
            c0.this.C.onAdClick();
        }

        public final void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            c0.this.B(maxError.getCode() + ", " + maxError.getMessage());
        }

        public final void onAdDisplayed(MaxAd maxAd) {
            c0 c0Var = c0.this;
            c0Var.C.onAdShow(aj.l.f(maxAd, ((j.d) c0Var).e));
        }

        public final void onAdHidden(MaxAd maxAd) {
            c0.this.C.onAdClose();
        }

        public final void onAdLoadFailed(String str, MaxError maxError) {
            c0.this.B(maxError.getCode() + ", " + maxError.getMessage());
        }

        public final void onAdLoaded(MaxAd maxAd) {
            if (c0.this.F) {
                return;
            }
            c0.this.E = true;
            if (c0.this.D == null || !AppLovinSdk.getInstance(c0.this.B).isInitialized()) {
                return;
            }
            if (!c0.this.D.isReady()) {
                c0.this.D.loadAd();
                return;
            }
            c0.this.A(maxAd);
            c0.this.p(maxAd.getRevenue());
            c0 c0Var = c0.this;
            StringBuilder sbIL1Iii = I1I.IL1Iii("applovin_");
            sbIL1Iii.append(maxAd.getNetworkName());
            c0Var.J(sbIL1Iii.toString());
            c0.this.C.onAdLoaded();
        }
    }

    public final boolean E() {
        try {
            MaxAppOpenAd maxAppOpenAd = this.D;
            if (maxAppOpenAd != null) {
                return true ^ maxAppOpenAd.isReady();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
        return true;
    }

    public final void B(String str) {
        if (this.F) {
            return;
        }
        this.F = true;
        super.B(str);
    }

    public final void L(Activity activity, ViewGroup viewGroup, j.h.a aVar) {
        this.B = activity;
        this.C = aVar;
        this.G = ((j.d) this).j.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("unitID ");
        sbIL1Iii.append(this.G);
        AdLog.d(sbIL1Iii.toString());
        ILil.ILil(activity.getApplicationContext(), new c(this, activity));
        if (((j.d) this).r) {
            AdLog.d("refreshAdCache, do not turn on the countdown");
        } else {
            new Handler().postDelayed(new i(this), ((j.f) this).w);
        }
    }

    public final void N() {
        try {
            Activity activity = this.B;
            if (activity != null && !activity.isFinishing() && !this.B.isDestroyed()) {
                MaxAppOpenAd maxAppOpenAd = this.D;
                if (maxAppOpenAd == null) {
                    B("SplashAD is null!");
                    return;
                } else if (maxAppOpenAd.isReady()) {
                    this.D.showAd(((j.d) this).e);
                    return;
                } else {
                    B("SplashAD is not ready!");
                    return;
                }
            }
            B("SplashAD activity is finish!");
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
