package yc;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: AdmobInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class g extends u {
    public Activity B;
    public MainInterstitialAdCallBack C;
    public InterstitialAd D;
    public AdInfo E;
    public long F = 0L;
    public String G = "";
    public a H = new a();
    public b I = new b();

    /* JADX INFO: compiled from: AdmobInterstitial.java */
    public class a extends InterstitialAdLoadCallback {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(AdValue adValue) {
            String str;
            g.this.p(adValue.getValueMicros() / 1000000);
            g gVar = g.this;
            StringBuilder sbIL1Iii = I1I.IL1Iii("admob_");
            sbIL1Iii.append(g.this.D.getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
            gVar.J(sbIL1Iii.toString());
            g.this.A(adValue);
            g.this.E = new AdInfo();
            g.this.E.setRevenue(adValue.getValueMicros() / 1000000);
            int precisionType = adValue.getPrecisionType();
            if (precisionType == 0) {
                str = "UNKNOWN";
            } else if (precisionType != 1) {
                str = precisionType != 3 ? "PUBLISHER_PROVIDED" : "PRECISE";
            } else {
                str = "ESTIMATED";
            }
            g.this.E.setRevenuePrecision(str);
            g.this.E.setNetworkName(g.this.D.getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public final void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
            super.onAdLoaded(interstitialAd);
            g.this.D = interstitialAd;
            g.this.F = System.currentTimeMillis();
            g.this.D.setOnPaidEventListener(new f(this));
            g.this.C.onAdLoaded();
        }

        public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            g.this.D(loadAdError.getCode() + ", " + loadAdError.getMessage());
        }
    }

    /* JADX INFO: compiled from: AdmobInterstitial.java */
    public class b extends FullScreenContentCallback {
        public b() {
        }

        public final void onAdClicked() {
            super.onAdClicked();
            g.this.C.onAdClick();
        }

        public final void onAdDismissedFullScreenContent() {
            super.onAdDismissedFullScreenContent();
            g.this.C.onAdClose();
        }

        public final void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
            super.onAdFailedToShowFullScreenContent(adError);
            g.this.B(adError.getCode() + ", " + adError.getMessage());
        }

        public final void onAdImpression() {
            super.onAdImpression();
            MainInterstitialAdCallBack mainInterstitialAdCallBack = g.this.C;
            g gVar = g.this;
            mainInterstitialAdCallBack.onAdShow(gVar.n(gVar.E));
        }

        public final void onAdShowedFullScreenContent() {
            super.onAdShowedFullScreenContent();
        }
    }

    public final boolean C() {
        return true;
    }

    public final boolean E() {
        try {
            return System.currentTimeMillis() - this.F > 3600000;
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return true;
        }
    }

    public final void L(Activity activity, j.p.a aVar) {
        this.B = activity;
        this.C = aVar;
        this.G = ((j.d) this).j.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("unitID ");
        sbIL1Iii.append(this.G);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity, new d(this, activity));
    }

    public final void N() {
        InterstitialAd interstitialAd = this.D;
        if (interstitialAd != null) {
            interstitialAd.setFullScreenContentCallback(this.I);
            this.D.show(this.B);
        }
    }
}
