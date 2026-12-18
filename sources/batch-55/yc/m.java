package yc;

import android.app.Activity;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.InterstitialAdListener;
import com.vungle.ads.VungleError;
import com.yk.e.I1I;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: VungleInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class m implements InitializationListener {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ k b;

    /* JADX INFO: compiled from: VungleInterstitial.java */
    public class a implements InterstitialAdListener {
        public final void onAdImpression(@NonNull BaseAd baseAd) {
        }

        public final void onAdLeftApplication(@NonNull BaseAd baseAd) {
        }

        public a() {
        }

        public final void onAdClicked(@NonNull BaseAd baseAd) {
            m.this.b.C.onAdClick();
        }

        public final void onAdEnd(@NonNull BaseAd baseAd) {
            m.this.b.C.onAdClose();
        }

        public final void onAdFailedToLoad(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("LoadAdCallback - onError, Placement Reference ID = ");
            sbIL1Iii.append(baseAd.getPlacementId());
            sbIL1Iii.append(", Error = ");
            sbIL1Iii.append(vungleError.getLocalizedMessage());
            AdLog.e(sbIL1Iii.toString());
            m.this.b.B(vungleError.getLocalizedMessage());
        }

        public final void onAdFailedToPlay(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            k kVar = m.this.b;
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
            if (k.P(m.this.b) == null || !k.P(m.this.b).canPlayAd().booleanValue()) {
                m.this.b.B("");
                return;
            }
            k.O(m.this.b);
            if (k.V(m.this.b)) {
                return;
            }
            k.R(m.this.b, baseAd.getPlacementId());
            k.U(m.this.b).onAdLoaded();
        }

        public final void onAdStart(@NonNull BaseAd baseAd) {
            k kVar = m.this.b;
            kVar.C.onAdShow(aj.l.f(null, ((j.d) kVar).e));
        }
    }

    public m(k kVar, Activity activity) {
        this.b = kVar;
        this.a = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        k kVar = this.b;
        if (kVar.D) {
            return;
        }
        kVar.B("load ad time out");
        this.b.E = true;
    }

    public final void onError(@NonNull VungleError vungleError) {
        StringBuilder sbIL1Iii = I1I.IL1Iii("Vungle init failed, InitCallback - onError: ");
        sbIL1Iii.append(vungleError.getLocalizedMessage());
        k.T(this.b, sbIL1Iii.toString());
    }

    public final void onSuccess() {
        AdConfig adConfig = new AdConfig();
        adConfig.setAdOrientation(aj.l.t(this.a) ? 1 : 0);
        k kVar = this.b;
        k.Q(kVar, new InterstitialAd(this.a, k.S(kVar), adConfig));
        k.P(this.b).setAdListener(new a());
        k.P(this.b).load(null);
        new Handler().postDelayed(new l(this), k.W(this.b));
    }
}
