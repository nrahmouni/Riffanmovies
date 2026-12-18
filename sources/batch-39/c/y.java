package c;

import android.app.Activity;
import android.os.Handler;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: ApplovinRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y extends s {
    public MainRewardVideoAdCallBack A;
    public MaxRewardedAd B;
    public boolean C = false;
    public boolean D = false;
    public String E = "";
    public a F = new a();

    /* JADX INFO: compiled from: ApplovinRewardVideo.java */
    public class a implements MaxRewardedAdListener {
        public a() {
        }

        public final void onAdClicked(MaxAd maxAd) {
            y.this.A.onAdClick();
        }

        public final void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            y.this.B(maxError.getCode() + ", " + maxError.getMessage());
        }

        public final void onAdDisplayed(MaxAd maxAd) {
            y yVar = y.this;
            yVar.A.onAdShow(aj.l.f(maxAd, ((j.d) yVar).e));
        }

        public final void onAdHidden(MaxAd maxAd) {
            AdLog.i("applovin load the next ad");
            y.this.B.loadAd();
            y.this.A.onAdClose();
        }

        public final void onAdLoadFailed(String str, MaxError maxError) {
            y.this.B(maxError.getCode() + ", " + maxError.getMessage());
        }

        public final void onAdLoaded(MaxAd maxAd) {
            if (y.this.D) {
                return;
            }
            y.this.A(maxAd);
            y.this.p(maxAd.getRevenue());
            y yVar = y.this;
            StringBuilder sbIL1Iii = I1I.IL1Iii("applovin_");
            sbIL1Iii.append(maxAd.getNetworkName());
            yVar.J(sbIL1Iii.toString());
            aj.k.d().c(y.this.E, maxAd);
            y.this.C = true;
            y.this.A.onAdVideoCache();
        }

        public final void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            y.this.A.onReward("");
        }
    }

    @Override // j.f
    public final boolean C() {
        return false;
    }

    @Override // j.f
    public final boolean E() {
        try {
            MaxRewardedAd maxRewardedAd = this.B;
            if (maxRewardedAd != null) {
                return true ^ maxRewardedAd.isReady();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
        return true;
    }

    @Override // j.f
    public final void B(String str) {
        if (this.D) {
            return;
        }
        this.D = true;
        super.B(str);
    }

    @Override // c.s
    public final void L(Activity activity, int i, j.e.a aVar) {
        this.A = aVar;
        try {
            this.E = ((j.d) this).j.c;
            AdLog.d("unitID " + this.E);
            ILil.ILil(activity.getApplicationContext(), new c(this, activity, aVar));
            if (((j.d) this).r) {
                AdLog.d("refreshAdCache, do not turn on the countdown");
            } else {
                new Handler().postDelayed(new i(this), this.w);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }

    @Override // c.s
    public final void M() {
        try {
            MaxRewardedAd maxRewardedAd = this.B;
            if (maxRewardedAd == null) {
                B("ChannelAD is null!");
            } else if (maxRewardedAd.isReady()) {
                this.B.showAd(((j.d) this).e);
            } else {
                B("ChannelAD is not ready!");
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
