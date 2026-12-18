package c;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.util.AdLog;
import java.util.Map;

/* JADX INFO: compiled from: InmobiRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h extends s {
    public Activity A;
    public MainRewardVideoAdCallBack B;
    public InMobiInterstitial C;
    public String D = "";
    public String E = "";
    public long F = 0L;
    public final a G = new a();

    /* JADX INFO: compiled from: InmobiRewardVideo.java */
    public class a extends InterstitialAdEventListener {
        public final void onUserLeftApplication(@NonNull InMobiInterstitial inMobiInterstitial) {
        }

        public a() {
        }

        public final void onAdClicked(@NonNull Object obj, Map map) {
            h.this.B.onAdClick();
        }

        public final void onAdDismissed(@NonNull InMobiInterstitial inMobiInterstitial) {
            h.this.B.onAdClose();
        }

        public final void onAdDisplayFailed(@NonNull InMobiInterstitial inMobiInterstitial) {
            h.this.B("onAdDisplayFailed");
        }

        public final void onAdDisplayed(@NonNull InMobiInterstitial inMobiInterstitial, @NonNull AdMetaInfo adMetaInfo) {
            AdLog.ad("onAdDisplayed");
        }

        public final /* bridge */ /* synthetic */ void onAdFetchSuccessful(@NonNull Object obj, @NonNull AdMetaInfo adMetaInfo) {
        }

        public final void onAdImpression(@NonNull Object obj) {
            h hVar = h.this;
            hVar.B.onAdShow(aj.l.f((InMobiInterstitial) obj, ((j.d) hVar).e));
        }

        public final void onAdLoadFailed(@NonNull Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
            h.this.B(inMobiAdRequestStatus.getStatusCode() + ", " + inMobiAdRequestStatus.getMessage());
        }

        public final void onAdLoadSucceeded(@NonNull Object obj, @NonNull AdMetaInfo adMetaInfo) {
            h.this.B.onAdVideoCache();
        }

        public final void onAdWillDisplay(@NonNull InMobiInterstitial inMobiInterstitial) {
            AdLog.ad("onAdWillDisplay");
        }

        public final void onRewardsUnlocked(@NonNull InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
            h.this.B.onReward("");
        }
    }

    @Override // c.s
    public final void L(Activity activity, int i, j.e.a aVar) {
        this.A = activity;
        this.B = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            this.E = eVar.a;
            this.F = Long.parseLong(eVar.c);
            activity.runOnUiThread(new t(this, activity));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            v(e);
        }
    }

    @Override // c.s
    public final void M() {
        try {
            Activity activity = this.A;
            if (activity != null && !activity.isFinishing()) {
                InMobiInterstitial inMobiInterstitial = this.C;
                if (inMobiInterstitial == null) {
                    B("SplashAd is null!");
                    return;
                } else if (inMobiInterstitial.isReady()) {
                    this.C.show();
                    return;
                } else {
                    B("SplashAd is not ready!");
                    return;
                }
            }
            B("SplashAD activity is finish!");
        } catch (Exception e) {
            z(e);
        }
    }
}
