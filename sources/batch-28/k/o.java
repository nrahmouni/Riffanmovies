package k;

import android.app.Activity;
import android.view.ViewGroup;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.yk.e.ILil;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: FacebookSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class o extends t {
    public Activity B;
    public MainSplashAdCallBack C;
    public InterstitialAd D;
    public String E = "";
    public a F = new a();

    /* JADX INFO: compiled from: FacebookSplash.java */
    public class a implements InterstitialAdListener {
        public final void onInterstitialDisplayed(Ad ad) {
        }

        public a() {
        }

        public final void onAdClicked(Ad ad) {
            o.this.C.onAdClick();
        }

        public final void onAdLoaded(Ad ad) {
            o.this.C.onAdLoaded();
        }

        public final void onError(Ad ad, AdError adError) {
            o.this.B(adError.getErrorCode() + ", " + adError.getErrorMessage());
        }

        public final void onInterstitialDismissed(Ad ad) {
            o.this.C.onAdClose();
        }

        public final void onLoggingImpression(Ad ad) {
            o oVar = o.this;
            oVar.C.onAdShow(aj.l.f(ad, ((j.d) oVar).e));
        }
    }

    @Override // k.t
    public final void L(Activity activity, ViewGroup viewGroup, j.h.a aVar) {
        this.B = activity;
        this.C = aVar;
        try {
            this.E = ((j.d) this).j.c;
            AdLog.i("placement_id " + this.E);
            ILil.I1I(activity.getApplicationContext(), new d0(this, activity));
            Constant.addFragmentListener(activity, new e(this));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            D(e.getMessage());
        }
    }

    @Override // k.t
    public final void N() {
        try {
            if (this.D != null) {
                Activity activity = this.B;
                if (activity == null || activity.isFinishing()) {
                    B("SplashAD activity is finish!");
                } else {
                    this.D.show();
                }
            } else {
                B("interstitialAd is null");
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
