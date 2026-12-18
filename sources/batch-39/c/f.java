package c;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: AdmobRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f extends s {
    public Activity A;
    public MainRewardVideoAdCallBack B;
    public RewardedAd C;
    public AdInfo D;
    public long E = 0L;
    public String F = "";
    public final b G = new b();
    public final c H = new c();

    /* JADX INFO: compiled from: AdmobRewardVideo.java */
    public class a implements OnUserEarnedRewardListener {
        public a() {
        }

        public final void onUserEarnedReward(@NonNull RewardItem rewardItem) {
            f.this.B.onReward("");
        }
    }

    /* JADX INFO: compiled from: AdmobRewardVideo.java */
    public class b extends FullScreenContentCallback {
        public b() {
        }

        public final void onAdClicked() {
            super.onAdClicked();
            f.this.B.onAdClick();
        }

        public final void onAdDismissedFullScreenContent() {
            super.onAdDismissedFullScreenContent();
            f.this.B.onAdClose();
        }

        public final void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
            super.onAdFailedToShowFullScreenContent(adError);
            f.this.B(adError.getCode() + ", " + adError.getMessage());
        }

        public final void onAdImpression() {
            super.onAdImpression();
            MainRewardVideoAdCallBack mainRewardVideoAdCallBack = f.this.B;
            f fVar = f.this;
            mainRewardVideoAdCallBack.onAdShow(fVar.n(fVar.D));
        }

        public final void onAdShowedFullScreenContent() {
            super.onAdShowedFullScreenContent();
        }
    }

    /* JADX INFO: compiled from: AdmobRewardVideo.java */
    public class c extends RewardedAdLoadCallback {
        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(AdValue adValue) {
            String str;
            f.this.p(adValue.getValueMicros() / 1000000);
            f fVar = f.this;
            StringBuilder sbIL1Iii = I1I.IL1Iii("admob_");
            sbIL1Iii.append(f.this.C.getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
            fVar.J(sbIL1Iii.toString());
            f.this.A(adValue);
            f.this.D = new AdInfo();
            f.this.D.setRevenue(adValue.getValueMicros() / 1000000);
            int precisionType = adValue.getPrecisionType();
            if (precisionType == 0) {
                str = "UNKNOWN";
            } else if (precisionType != 1) {
                str = precisionType != 3 ? "PUBLISHER_PROVIDED" : "PRECISE";
            } else {
                str = "ESTIMATED";
            }
            f.this.D.setRevenuePrecision(str);
            f.this.D.setNetworkName(f.this.C.getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public final void onAdLoaded(@NonNull RewardedAd rewardedAd) {
            super.onAdLoaded(rewardedAd);
            f.this.C = rewardedAd;
            f.this.E = System.currentTimeMillis();
            f.this.C.setOnPaidEventListener(new OnPaidEventListener() { // from class: c.g
                public final void onPaidEvent(AdValue adValue) {
                    this.a.b(adValue);
                }
            });
            f.this.B.onAdVideoCache();
        }

        public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            f.this.D(loadAdError.getCode() + ", " + loadAdError.getMessage());
        }
    }

    @Override // j.f
    public final boolean C() {
        return true;
    }

    @Override // j.f
    public final boolean E() {
        try {
            return System.currentTimeMillis() - this.E > 3600000;
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return true;
        }
    }

    @Override // c.s
    public final void L(Activity activity, int i, j.e.a aVar) {
        this.A = activity;
        this.B = aVar;
        this.F = ((j.d) this).j.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("unitID ");
        sbIL1Iii.append(this.F);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity, new d(this, activity));
    }

    @Override // c.s
    public final void M() {
        RewardedAd rewardedAd = this.C;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(this.G);
            this.C.show(this.A, new a());
        }
    }
}
