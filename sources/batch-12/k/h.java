package k;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.util.AdLog;
import java.util.Map;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: InmobiSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h extends t {
    public Activity B;
    public MainSplashAdCallBack C;
    public InMobiInterstitial D;
    public String E = HttpUrl.FRAGMENT_ENCODE_SET;
    public String F = HttpUrl.FRAGMENT_ENCODE_SET;
    public long G = 0L;
    public final a H = new a();

    /* JADX INFO: compiled from: InmobiSplash.java */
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
            hVar.C.onAdShow(aj.l.f((InMobiInterstitial) obj, ((j.d) hVar).e));
        }

        public final void onAdLoadFailed(@NonNull Object obj, @NonNull InMobiAdRequestStatus inMobiAdRequestStatus) {
            h.this.B(inMobiAdRequestStatus.getStatusCode() + ", " + inMobiAdRequestStatus.getMessage());
        }

        public final void onAdLoadSucceeded(@NonNull Object obj, @NonNull AdMetaInfo adMetaInfo) {
            h.this.C.onAdLoaded();
        }
    }

    public final void L(Activity activity, ViewGroup viewGroup, j.h.a aVar) {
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
