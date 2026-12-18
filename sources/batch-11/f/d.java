package f;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdListener;
import com.vungle.ads.VungleError;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: VungleBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d extends l {
    public Activity C;
    public MainBannerCallBack D;
    public String E = "";
    public String F = "";
    public final a G = new a();

    /* JADX INFO: compiled from: VungleBanner.java */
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
            d.this.D.onAdClick();
        }

        public final void onAdFailedToLoad(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            d.this.D(vungleError.getMessage() + ", " + vungleError.getErrorMessage() + ", " + vungleError.getLocalizedMessage());
        }

        public final void onAdFailedToPlay(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            d.this.D(vungleError.getMessage() + ", " + vungleError.getErrorMessage() + ", " + vungleError.getLocalizedMessage());
        }

        public final void onAdImpression(@NonNull BaseAd baseAd) {
            d dVar = d.this;
            dVar.D.onAdShow(aj.l.f(null, ((j.d) dVar).e));
        }

        public final void onAdLoaded(@NonNull BaseAd baseAd) {
            int i;
            int i2;
            if (!baseAd.canPlayAd().booleanValue()) {
                d.this.B("");
                return;
            }
            try {
                d dVar = d.this;
                i.e eVar = ((j.d) dVar).j;
                if (eVar == null || (i = eVar.d) == 0) {
                    i = 1000;
                }
                int i3 = i;
                if (eVar == null || (i2 = eVar.e) == 0) {
                    i2 = 570;
                }
                Activity activity = dVar.C;
                NativeAd nativeAd = (NativeAd) baseAd;
                d dVar2 = d.this;
                d.j jVar = new d.j(activity, nativeAd, i3, i2, dVar2.A, dVar2.B);
                aj.w.a(jVar.a());
                d.this.D.onAdLoaded(jVar.a());
            } catch (Exception e2) {
                AdLog.e(e2.getMessage(), e2);
                d.this.B("");
            }
        }
    }

    @Override // f.l
    public final void M(Activity activity, j.k.a aVar) {
        this.C = activity;
        this.D = aVar;
        i.e eVar = ((j.d) this).j;
        this.E = eVar.a;
        this.F = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.E);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.F);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity.getApplicationContext(), this.E, new t(this, activity));
    }
}
