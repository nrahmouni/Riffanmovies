package e;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdListener;
import com.vungle.ads.VungleError;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainWdNativeAdCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;

/* JADX INFO: compiled from: VungleWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class z extends q {
    public Activity K;
    public MainWdNativeAdCallback L;
    public String M = "";
    public String N = "";
    public final a O = new a();

    /* JADX INFO: compiled from: VungleWorldNative.java */
    public class a implements NativeAdListener {
        @Override // com.vungle.ads.BaseAdListener
        public final void onAdEnd(@NonNull BaseAd baseAd) {
        }

        @Override // com.vungle.ads.BaseAdListener
        public final void onAdLeftApplication(@NonNull BaseAd baseAd) {
        }

        @Override // com.vungle.ads.BaseAdListener
        public final void onAdStart(@NonNull BaseAd baseAd) {
        }

        public a() {
        }

        @Override // com.vungle.ads.BaseAdListener
        public final void onAdClicked(@NonNull BaseAd baseAd) {
            z.this.L.onAdClick();
        }

        @Override // com.vungle.ads.BaseAdListener
        public final void onAdFailedToLoad(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            z.this.B(vungleError.getMessage() + ", " + vungleError.getErrorMessage() + ", " + vungleError.getLocalizedMessage());
        }

        @Override // com.vungle.ads.BaseAdListener
        public final void onAdFailedToPlay(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            z.this.B(vungleError.getMessage() + ", " + vungleError.getErrorMessage() + ", " + vungleError.getLocalizedMessage());
        }

        @Override // com.vungle.ads.BaseAdListener
        public final void onAdImpression(@NonNull BaseAd baseAd) {
            z zVar = z.this;
            zVar.L.onAdShow(aj.l.f(null, ((j.d) zVar).e));
        }

        @Override // com.vungle.ads.BaseAdListener
        public final void onAdLoaded(@NonNull BaseAd baseAd) {
            if (baseAd == null || !baseAd.canPlayAd().booleanValue()) {
                z.this.B("");
                return;
            }
            try {
                int dimensionPixelOffset = z.this.K.getResources().getDimensionPixelOffset(IDUtil.getDimen(z.this.K, "dp_135"));
                d.j jVar = new d.j(z.this.K, (NativeAd) baseAd, -1, dimensionPixelOffset, -1, dimensionPixelOffset);
                aj.w.a(jVar.a());
                z.this.L.onAdLoaded(jVar.a());
            } catch (Exception e2) {
                AdLog.e(e2.getMessage(), e2);
                z.this.B("");
            }
        }
    }

    public final void O(Activity activity, j.n.a aVar) {
        this.K = activity;
        this.L = aVar;
        i.e eVar = ((j.d) this).j;
        this.M = eVar.a;
        this.N = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.M);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.N);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity.getApplicationContext(), this.M, new t(this, activity));
    }
}
