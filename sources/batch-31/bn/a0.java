package bn;

import android.app.Activity;
import android.view.View;
import androidx.annotation.NonNull;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdListener;
import com.vungle.ads.VungleError;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: VunglePauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a0 extends q {
    public Activity E;
    public MainMaterialCallback F;
    public d.j G;
    public String H = "";
    public String I = "";
    public final a J = new a();
    public final b K = new b();

    /* JADX INFO: compiled from: VunglePauseInterstitial.java */
    public class a implements NativeAdListener {
        public final void onAdEnd(@NonNull BaseAd baseAd) {
        }

        public final void onAdLeftApplication(@NonNull BaseAd baseAd) {
        }

        public final void onAdStart(@NonNull BaseAd baseAd) {
        }

        public a() {
        }

        public final void onAdClicked(@NonNull BaseAd baseAd) {
            a0 a0Var = a0.this;
            if (a0Var.C) {
                a0Var.Q();
                a0.this.F.onAdClose();
            }
            a0.this.F.onAdClick();
        }

        public final void onAdFailedToLoad(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            a0.this.D(vungleError.getMessage() + ", " + vungleError.getErrorMessage() + ", " + vungleError.getLocalizedMessage());
        }

        public final void onAdFailedToPlay(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            a0.this.D(vungleError.getMessage() + ", " + vungleError.getErrorMessage() + ", " + vungleError.getLocalizedMessage());
        }

        public final void onAdImpression(@NonNull BaseAd baseAd) {
            a0 a0Var = a0.this;
            a0Var.F.onAdShow(aj.l.f(null, ((j.d) a0Var).e));
        }

        public final void onAdLoaded(@NonNull BaseAd baseAd) {
            int i;
            int i2;
            if (!baseAd.canPlayAd().booleanValue()) {
                a0.this.B("");
                return;
            }
            try {
                a0 a0Var = a0.this;
                i.e eVar = ((j.d) a0Var).j;
                if (eVar == null || (i = eVar.d) == 0) {
                    i = 1000;
                }
                int i3 = i;
                if (eVar == null || (i2 = eVar.e) == 0) {
                    i2 = 570;
                }
                Activity activity = a0Var.E;
                NativeAd nativeAd = (NativeAd) baseAd;
                a0 a0Var2 = a0.this;
                a0Var.G = new d.j(activity, nativeAd, i3, i2, a0Var2.A, a0Var2.B);
                a0.this.G.d();
                a0.this.G.c(a0.this.K);
                aj.w.a(a0.this.G.a());
                a0.this.F.onAdLoaded(a0.this.G.a());
            } catch (Exception e) {
                AdLog.e(e.getMessage(), e);
                a0.this.B("");
            }
        }
    }

    /* JADX INFO: compiled from: VunglePauseInterstitial.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a0.this.Q();
            a0.this.F.onAdClose();
        }
    }

    @Override // bn.q
    public final void N(Activity activity, j.m.a aVar) {
        this.E = activity;
        this.F = aVar;
        i.e eVar = ((j.d) this).j;
        this.H = eVar.a;
        this.I = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.H);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.I);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity.getApplicationContext(), this.H, new z(this, activity));
    }

    @Override // bn.q
    public final void Q() {
        try {
            d.j jVar = this.G;
            if (jVar != null) {
                aj.w.a(jVar.a());
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }
}
