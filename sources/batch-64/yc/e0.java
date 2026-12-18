package yc;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: PangleInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e0 extends u {
    public Activity B;
    public MainInterstitialAdCallBack C;
    public PAGInterstitialAd D;
    public String E = "";
    public String F = "";
    public a G = new a();
    public b H = new b();

    /* JADX INFO: compiled from: PangleInterstitial.java */
    public class a implements PAGInterstitialAdLoadListener {
        public a() {
        }

        public final void onAdLoaded(Object obj) {
            e0.this.D = (PAGInterstitialAd) obj;
            e0.this.D.setAdInteractionListener(e0.this.H);
            e0.this.C.onAdLoaded();
        }

        public final void onError(int i, String str) {
            e0.this.B(i + ", " + str);
        }
    }

    /* JADX INFO: compiled from: PangleInterstitial.java */
    public class b extends PAGInterstitialAdInteractionCallback {
        public b() {
        }

        public final void onAdClicked() {
            super.onAdClicked();
            e0.this.C.onAdClick();
        }

        public final void onAdDismissed() {
            super.onAdDismissed();
            e0.this.C.onAdClose();
        }

        public final void onAdShowFailed(@NonNull PAGErrorModel pAGErrorModel) {
            super.onAdShowFailed(pAGErrorModel);
            e0.this.B(pAGErrorModel.getErrorCode() + ", " + pAGErrorModel.getErrorMessage());
        }

        public final void onAdShowed() {
            super.onAdShowed();
            e0.this.C.onAdShow(e0.this.n(null));
        }
    }

    @Override // yc.u
    public final void L(Activity activity, j.p.a aVar) {
        this.B = activity;
        this.C = aVar;
        i.e eVar = ((j.d) this).j;
        this.E = eVar.a;
        this.F = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.E);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.F);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity.getApplicationContext(), new d0(this), this.E);
    }

    @Override // yc.u
    public final void N() {
        PAGInterstitialAd pAGInterstitialAd = this.D;
        if (pAGInterstitialAd != null) {
            pAGInterstitialAd.show(this.B);
        }
    }
}
