package k;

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

/* JADX INFO: compiled from: VungleSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z implements InitializationListener {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ u b;

    /* JADX INFO: compiled from: VungleSplash.java */
    public class a implements InterstitialAdListener {
        public final void onAdImpression(@NonNull BaseAd baseAd) {
        }

        public final void onAdLeftApplication(@NonNull BaseAd baseAd) {
        }

        public a() {
        }

        public final void onAdClicked(@NonNull BaseAd baseAd) {
            z.this.b.C.onAdClick();
        }

        public final void onAdEnd(@NonNull BaseAd baseAd) {
            z.this.b.C.onAdClose();
        }

        public final void onAdFailedToLoad(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("LoadAdCallback - onError, Placement Reference ID = ");
            sbIL1Iii.append(baseAd.getPlacementId());
            sbIL1Iii.append(", Error = ");
            sbIL1Iii.append(vungleError.getLocalizedMessage());
            AdLog.e(sbIL1Iii.toString());
            z.this.b.B(vungleError.getLocalizedMessage());
        }

        public final void onAdFailedToPlay(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            u uVar = z.this.b;
            StringBuilder sbIL1Iii = I1I.IL1Iii("PlayAdCallback - onError, Placement Reference ID = ");
            sbIL1Iii.append(baseAd.getPlacementId());
            sbIL1Iii.append(", Error = ");
            sbIL1Iii.append(vungleError.getLocalizedMessage());
            uVar.B(sbIL1Iii.toString());
        }

        public final void onAdLoaded(@NonNull BaseAd baseAd) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("LoadAdCallback - onAdLoad\tPlacement Reference ID = ");
            sbIL1Iii.append(baseAd.getPlacementId());
            AdLog.d(sbIL1Iii.toString());
            if (u.P(z.this.b) == null || !u.P(z.this.b).canPlayAd().booleanValue()) {
                z.this.b.B("channelAd can't play");
                return;
            }
            u.O(z.this.b);
            if (u.V(z.this.b)) {
                return;
            }
            u.R(z.this.b, baseAd.getPlacementId());
            u.U(z.this.b).onAdLoaded();
        }

        public final void onAdStart(@NonNull BaseAd baseAd) {
            u uVar = z.this.b;
            uVar.C.onAdShow(aj.l.f(null, ((j.d) uVar).e));
        }
    }

    public z(u uVar, Activity activity) {
        this.b = uVar;
        this.a = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        u uVar = this.b;
        if (uVar.D) {
            return;
        }
        uVar.B("load ad time out");
        this.b.E = true;
    }

    public final void onError(@NonNull VungleError vungleError) {
        StringBuilder sbIL1Iii = I1I.IL1Iii("Vungle init failed, InitCallback - onError: ");
        sbIL1Iii.append(vungleError.getLocalizedMessage());
        u.T(this.b, sbIL1Iii.toString());
    }

    public final void onSuccess() {
        AdConfig adConfig = new AdConfig();
        adConfig.setAdOrientation(aj.l.t(this.a) ? 1 : 0);
        u uVar = this.b;
        u.Q(uVar, new InterstitialAd(this.a, u.S(uVar), adConfig));
        u.P(this.b).setAdListener(new a());
        u.P(this.b).load(null);
        new Handler().postDelayed(new y(this), u.W(this.b));
    }
}
