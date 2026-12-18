package k;

import android.app.Activity;
import android.view.ViewGroup;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.yk.e.ILil;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: IronSourceSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b0 extends t {
    public Activity B;
    public MainSplashAdCallBack C;
    public String D = "";
    public String E = "";
    public a F = new a();

    /* JADX INFO: compiled from: IronSourceSplash.java */
    public class a implements LevelPlayInterstitialListener {
        public final void onAdOpened(AdInfo adInfo) {
        }

        public a() {
        }

        public final void onAdClicked(AdInfo adInfo) {
            b0.this.C.onAdClick();
        }

        public final void onAdClosed(AdInfo adInfo) {
            b0.this.C.onAdClose();
        }

        public final void onAdLoadFailed(IronSourceError ironSourceError) {
            b0.this.B(ironSourceError.getErrorCode() + ", " + ironSourceError.getErrorMessage());
        }

        public final void onAdReady(AdInfo adInfo) {
            b0.this.C.onAdLoaded();
        }

        public final void onAdShowFailed(IronSourceError ironSourceError, AdInfo adInfo) {
            b0.this.B(ironSourceError.getErrorCode() + ", " + ironSourceError.getErrorMessage());
        }

        public final void onAdShowSucceeded(AdInfo adInfo) {
            b0 b0Var = b0.this;
            b0Var.C.onAdShow(aj.l.f(adInfo, ((j.d) b0Var).e));
        }
    }

    public final void L(Activity activity, ViewGroup viewGroup, j.h.a aVar) {
        this.B = activity;
        this.C = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            this.D = eVar.a;
            this.E = eVar.c;
            IronSource.setLevelPlayInterstitialListener(this.F);
            ILil.ILil(activity, this.D, new m(this));
            Constant.addFragmentListener(activity, new n(activity));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            v(e);
        }
    }

    public final void N() {
        try {
            Activity activity = this.B;
            if (activity == null || activity.isFinishing()) {
                B("SplashAD activity is finish!");
            } else if (IronSource.isInterstitialPlacementCapped(this.E)) {
                B("SplashAD placementCapped");
            } else {
                IronSource.showInterstitial(this.E);
            }
        } catch (Exception e) {
            z(e);
        }
    }
}
