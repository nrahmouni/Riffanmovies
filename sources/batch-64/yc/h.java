package yc;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.util.AdLog;
import java.util.Map;

/* JADX INFO: compiled from: InmobiInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class h extends u {
    public Activity B;
    public MainInterstitialAdCallBack C;
    public InMobiInterstitial D;
    public String E = "";
    public String F = "";
    public long G = 0L;
    public final a H = new a();

    /* JADX INFO: compiled from: InmobiInterstitial.java */
    public class a extends InterstitialAdEventListener {
        public final void onAdDisplayed(@NonNull InMobiInterstitial inMobiInterstitial, @NonNull AdMetaInfo adMetaInfo) {
        }

        public final void onAdWillDisplay(@NonNull InMobiInterstitial inMobiInterstitial) {
        }

        public final void onRewardsUnlocked(@NonNull InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
        }

        public final void onUserLeftApplication(@NonNull InMobiInterstitial inMobiInterstitial) {
        }

        public a() {
        }

        public final void onAdClicked(@NonNull Object obj, Map map) {
            h.this.C.onAdClick();
        }

        public final void onAdDismissed(@NonNull InMobiInterstitial inMobiInterstitial) {
            h.this.C.onAdClose();
        }

        public final void onAdDisplayFailed(@NonNull InMobiInterstitial inMobiInterstitial) {
            h.this.B("onAdDisplayFailed");
        }

        public final /* bridge */ /* synthetic */ void onAdFetchSuccessful(@NonNull Object obj, @NonNull AdMetaInfo adMetaInfo) {
        }

        public final void onAdImpression(@NonNull Object obj) {
            h hVar = h.this;
            hVar.C.onAdShow(aj.l.f(null, ((j.d) hVar).e));
        }

        public final void onAdLoadFailed(@NonNull Object obj, @NonNull InMobiAdRequestStatus inMobiAdRequestStatus) {
            h.this.B(inMobiAdRequestStatus.getStatusCode() + ", " + inMobiAdRequestStatus.getMessage());
        }

        public final void onAdLoadSucceeded(@NonNull Object obj, @NonNull AdMetaInfo adMetaInfo) {
            h.this.C.onAdLoaded();
        }
    }

    @Override // yc.u
    public final void L(Activity activity, j.p.a aVar) {
        this.B = activity;
        this.C = aVar;
        try {
            i.e eVar = ((j.d) this).j;
            this.F = eVar.a;
            this.G = Long.parseLong(eVar.c);
            activity.runOnUiThread(new v(this, activity));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            v(e);
        }
    }

    @Override // yc.u
    public final void N() {
        try {
            Activity activity = this.B;
            if (activity != null && !activity.isFinishing()) {
                InMobiInterstitial inMobiInterstitial = this.D;
                if (inMobiInterstitial == null) {
                    B("SplashAd is null!");
                    return;
                } else if (inMobiInterstitial.isReady()) {
                    this.D.show();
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
