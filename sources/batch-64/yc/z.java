package yc;

import android.app.Activity;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.yk.e.ILil;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: IronSourceInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class z extends u {
    public Activity B;
    public MainInterstitialAdCallBack C;
    public String D = "";
    public String E = "";
    public a F = new a();

    /* JADX INFO: compiled from: IronSourceInterstitial.java */
    public class a implements LevelPlayInterstitialListener {
        public final void onAdOpened(AdInfo adInfo) {
        }

        public a() {
        }

        public final void onAdClicked(AdInfo adInfo) {
            z.this.C.onAdClick();
        }

        public final void onAdClosed(AdInfo adInfo) {
            z.this.C.onAdClose();
        }

        public final void onAdLoadFailed(IronSourceError ironSourceError) {
            z.this.B(ironSourceError.getErrorCode() + ", " + ironSourceError.getErrorMessage());
        }

        public final void onAdReady(AdInfo adInfo) {
            z.this.C.onAdLoaded();
        }

        public final void onAdShowFailed(IronSourceError ironSourceError, AdInfo adInfo) {
            z.this.B(ironSourceError.getErrorCode() + ", " + ironSourceError.getErrorMessage());
        }

        public final void onAdShowSucceeded(AdInfo adInfo) {
            z zVar = z.this;
            zVar.C.onAdShow(aj.l.f(null, ((j.d) zVar).e));
        }
    }

    @Override // yc.u
    public final void L(Activity activity, j.p.a aVar) {
        this.B = activity;
        this.C = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            this.D = eVar.a;
            this.E = eVar.c;
            IronSource.setLevelPlayInterstitialListener(this.F);
            ILil.ILil(activity, this.D, new n(this));
            Constant.addFragmentListener(activity, new o(activity));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            v(e);
        }
    }

    @Override // yc.u
    public final void N() {
        try {
            Activity activity = this.B;
            if (activity == null || activity.isFinishing()) {
                B("InterstitialAD activity is finish!");
            } else if (IronSource.isInterstitialPlacementCapped(this.E)) {
                B("InterstitialAD placementCapped");
            } else {
                IronSource.showInterstitial(this.E);
            }
        } catch (Exception e) {
            z(e);
        }
    }
}
