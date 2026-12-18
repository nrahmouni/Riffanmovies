package c;

import android.app.Activity;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.RewardedAd;
import com.vungle.ads.RewardedAdListener;
import com.vungle.ads.VungleError;
import com.yk.e.I1I;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: VungleRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class u implements InitializationListener {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ MainRewardVideoAdCallBack b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f13c;

    /* JADX INFO: compiled from: VungleRewardVideo.java */
    public class a implements RewardedAdListener {
        public final void onAdImpression(@NonNull BaseAd baseAd) {
        }

        public final void onAdLeftApplication(@NonNull BaseAd baseAd) {
        }

        public a() {
        }

        public final void onAdClicked(@NonNull BaseAd baseAd) {
            u.this.b.onAdClick();
        }

        public final void onAdEnd(@NonNull BaseAd baseAd) {
            u.this.b.onAdClose();
        }

        public final void onAdFailedToLoad(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("LoadAdCallback - onError, Placement Reference ID = ");
            sbIL1Iii.append(baseAd.getPlacementId());
            sbIL1Iii.append(", Error = ");
            sbIL1Iii.append(vungleError.getLocalizedMessage());
            AdLog.e(sbIL1Iii.toString());
            u.this.f13c.B(vungleError.getLocalizedMessage());
        }

        public final void onAdFailedToPlay(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            k kVar = u.this.f13c;
            StringBuilder sbIL1Iii = I1I.IL1Iii("PlayAdCallback - onError, Placement Reference ID = ");
            sbIL1Iii.append(baseAd.getPlacementId());
            sbIL1Iii.append(", Error = ");
            sbIL1Iii.append(vungleError.getLocalizedMessage());
            kVar.B(sbIL1Iii.toString());
        }

        public final void onAdLoaded(@NonNull BaseAd baseAd) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("LoadAdCallback - onAdLoad\tPlacement Reference ID = ");
            sbIL1Iii.append(baseAd.getPlacementId());
            AdLog.d(sbIL1Iii.toString());
            if (u.this.f13c.G == null || !u.this.f13c.G.canPlayAd().booleanValue()) {
                u.this.f13c.B("");
                return;
            }
            u.this.f13c.A = true;
            if (u.this.f13c.D) {
                return;
            }
            k kVar = u.this.f13c;
            baseAd.getPlacementId();
            kVar.getClass();
            u.this.b.onAdVideoCache();
        }

        public final void onAdRewarded(@NonNull BaseAd baseAd) {
            u.this.b.onReward("");
        }

        public final void onAdStart(@NonNull BaseAd baseAd) {
            u uVar = u.this;
            uVar.b.onAdShow(aj.l.f(null, ((j.d) uVar.f13c).e));
        }
    }

    /* JADX INFO: compiled from: VungleRewardVideo.java */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            k kVar = u.this.f13c;
            if (kVar.A) {
                return;
            }
            kVar.B("load ad time out");
            u.this.f13c.D = true;
        }
    }

    public u(k kVar, Activity activity, j.e.a aVar) {
        this.f13c = kVar;
        this.a = activity;
        this.b = aVar;
    }

    public final void onError(@NonNull VungleError vungleError) {
        StringBuilder sbIL1Iii = I1I.IL1Iii("Vungle init failed, InitCallback - onError: ");
        sbIL1Iii.append(vungleError.getLocalizedMessage());
        this.f13c.D(sbIL1Iii.toString());
    }

    public final void onSuccess() {
        AdConfig adConfig = new AdConfig();
        adConfig.setAdOrientation(aj.l.t(this.a) ? 1 : 0);
        k kVar = this.f13c;
        kVar.G = new RewardedAd(this.a, kVar.F, adConfig);
        this.f13c.G.setAdListener(new a());
        this.f13c.G.load(null);
        new Handler().postDelayed(new b(), this.f13c.w);
    }
}
