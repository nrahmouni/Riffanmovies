package yc;

import android.app.Activity;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.yk.e.ILil;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: FacebookInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class p extends u {
    public MainInterstitialAdCallBack B;
    public InterstitialAd C;
    public String D = "";
    public a E = new a();

    /* JADX INFO: compiled from: FacebookInterstitial.java */
    public class a implements InterstitialAdListener {
        public final void onInterstitialDisplayed(Ad ad) {
        }

        public a() {
        }

        public final void onAdClicked(Ad ad) {
            p.this.B.onAdClick();
        }

        public final void onAdLoaded(Ad ad) {
            p.this.B.onAdLoaded();
        }

        public final void onError(Ad ad, AdError adError) {
            p.this.B(adError.getErrorCode() + ", " + adError.getErrorMessage());
        }

        public final void onInterstitialDismissed(Ad ad) {
            p.this.B.onAdClose();
        }

        public final void onLoggingImpression(Ad ad) {
            p pVar = p.this;
            pVar.B.onAdShow(aj.l.f(null, ((j.d) pVar).e));
        }
    }

    public final void L(Activity activity, j.p.a aVar) {
        this.B = aVar;
        try {
            this.D = ((j.d) this).j.c;
            AdLog.i("placement_id " + this.D);
            ILil.I1I(activity.getApplicationContext(), new b0(this, activity));
            Constant.addFragmentListener(activity, new e(this));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            D(e.getMessage());
        }
    }

    public final void N() {
        try {
            InterstitialAd interstitialAd = this.C;
            if (interstitialAd == null) {
                B("interstitialAd is null");
            } else if (interstitialAd.isAdInvalidated()) {
                B("interstitialAd is invalidated");
            } else {
                this.C.show();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            D(e.getMessage());
        }
    }
}
