package k;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: AdmobSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class g extends t {
    public static String I = "";
    public Activity B;
    public MainSplashAdCallBack C;
    public AppOpenAd D;
    public AdInfo F;
    public long E = 0L;
    public a G = new a();
    public b H = new b();

    /* JADX INFO: compiled from: AdmobSplash.java */
    public class a extends AppOpenAd.AppOpenAdLoadCallback {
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
            g.this.F = new AdInfo();
            g.this.F.setRevenue(adValue.getValueMicros() / 1000000);
            int precisionType = adValue.getPrecisionType();
            if (precisionType == 0) {
                str = "UNKNOWN";
            } else if (precisionType != 1) {
                str = precisionType != 3 ? "PUBLISHER_PROVIDED" : "PRECISE";
            } else {
                str = "ESTIMATED";
            }
            g.this.F.setRevenuePrecision(str);
            g.this.F.setNetworkName(g.this.D.getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public final void onAdLoaded(@NonNull AppOpenAd appOpenAd) {
            super.onAdLoaded(appOpenAd);
            g.this.D = appOpenAd;
            g.this.E = System.currentTimeMillis();
            g.this.D.setOnPaidEventListener(new OnPaidEventListener() { // from class: k.f
                public final void onPaidEvent(AdValue adValue) {
                    this.a.b(adValue);
                }
            });
            g.this.C.onAdLoaded();
        }

        public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            g.this.D(loadAdError.getCode() + ", " + loadAdError.getMessage());
        }
    }

    /* JADX INFO: compiled from: AdmobSplash.java */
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
            g.this.D(adError.getCode() + ", " + adError.getMessage());
        }

        public final void onAdImpression() {
            super.onAdImpression();
            MainSplashAdCallBack mainSplashAdCallBack = g.this.C;
            g gVar = g.this;
            mainSplashAdCallBack.onAdShow(gVar.n(gVar.F));
        }

        public final void onAdShowedFullScreenContent() {
            super.onAdShowedFullScreenContent();
        }
    }

    public final boolean E() {
        try {
            return System.currentTimeMillis() - this.E > 3600000;
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return true;
        }
    }

    @Override // k.t
    public final void L(Activity activity, ViewGroup viewGroup, j.h.a aVar) {
        this.B = activity;
        this.C = aVar;
        I = ((j.d) this).j.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("unitID ");
        sbIL1Iii.append(I);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity, new d(this, activity));
    }

    @Override // k.t
    public final void N() {
        try {
            this.D.setFullScreenContentCallback(this.H);
            Activity activity = this.B;
            if (activity == null || activity.isFinishing()) {
                B("SplashAD activity is finish!");
            } else {
                this.D.show(this.B);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
