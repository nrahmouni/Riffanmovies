package c;

import android.app.Activity;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.yk.e.ILil;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: IronSourceRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x extends s {
    public MainRewardVideoAdCallBack A;
    public String B = "";
    public String C = "";
    public a D = new a();

    /* JADX INFO: compiled from: IronSourceRewardVideo.java */
    public class a implements LevelPlayRewardedVideoManualListener {
        public a() {
        }

        public final void onAdClicked(Placement placement, AdInfo adInfo) {
            x.this.A.onAdClick();
        }

        public final void onAdClosed(AdInfo adInfo) {
            x.this.A.onAdClose();
        }

        public final void onAdLoadFailed(IronSourceError ironSourceError) {
            x.this.B(ironSourceError.getErrorCode() + ", " + ironSourceError.getErrorMessage());
        }

        public final void onAdOpened(AdInfo adInfo) {
            x xVar = x.this;
            xVar.A.onAdShow(aj.l.f(adInfo, ((j.d) xVar).e));
        }

        public final void onAdReady(AdInfo adInfo) {
            x.this.A.onAdVideoCache();
        }

        public final void onAdRewarded(Placement placement, AdInfo adInfo) {
            x.this.A.onReward("");
        }

        public final void onAdShowFailed(IronSourceError ironSourceError, AdInfo adInfo) {
            x.this.B(ironSourceError.getErrorCode() + ", " + ironSourceError.getErrorMessage());
        }
    }

    @Override // c.s
    public final void L(Activity activity, int i, j.e.a aVar) {
        this.A = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            this.B = eVar.a;
            this.C = eVar.c;
            IronSource.setLevelPlayRewardedVideoManualListener(this.D);
            ILil.IL1Iii(activity, this.B, new l(this));
            Constant.addFragmentListener(activity, new m(activity));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            v(e);
        }
    }

    @Override // c.s
    public final void M() {
        try {
            if (IronSource.isRewardedVideoAvailable()) {
                if (!IronSource.isRewardedVideoPlacementCapped(this.C)) {
                    IronSource.showRewardedVideo(this.C);
                } else {
                    B("PlacementCapped!");
                }
            } else {
                B("channelRewardAd is null");
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
