package c;

import android.app.Activity;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.yk.e.ILil;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: FacebookRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n extends s {
    public MainRewardVideoAdCallBack A;
    public RewardedVideoAd B;
    public String C = "";
    public a D = new a();

    /* JADX INFO: compiled from: FacebookRewardVideo.java */
    public class a implements RewardedVideoAdListener {
        public a() {
        }

        public final void onAdClicked(Ad ad) {
            n.this.A.onAdClick();
        }

        public final void onAdLoaded(Ad ad) {
            n.this.A.onAdVideoCache();
        }

        public final void onError(Ad ad, AdError adError) {
            n.this.B(adError.getErrorCode() + ",  " + adError.getErrorMessage());
        }

        public final void onLoggingImpression(Ad ad) {
            n nVar = n.this;
            nVar.A.onAdShow(aj.l.f(ad, ((j.d) nVar).e));
        }

        public final void onRewardedVideoClosed() {
            n.this.A.onAdClose();
        }

        public final void onRewardedVideoCompleted() {
            n.this.A.onReward("");
            n.this.A.onAdVideoComplete();
        }
    }

    public final void L(Activity activity, int i, j.e.a aVar) {
        this.A = aVar;
        try {
            this.C = ((j.d) this).j.c;
            AdLog.i("placement_id " + this.C);
            ILil.I1I(activity.getApplicationContext(), new z(this, activity));
            Constant.addFragmentListener(activity, new e(this));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            D(e.getMessage());
        }
    }

    public final void M() {
        try {
            RewardedVideoAd rewardedVideoAd = this.B;
            if (rewardedVideoAd == null) {
                B("interstitialAd is null");
                return;
            }
            if (!rewardedVideoAd.isAdLoaded()) {
                B("interstitialAd is not loaded successfully");
            } else if (this.B.isAdInvalidated()) {
                B("interstitialAd is invalidated");
            } else {
                this.B.show();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            D(e.getMessage());
        }
    }
}
