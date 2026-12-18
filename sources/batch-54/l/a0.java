package l;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdListener;
import com.vungle.ads.VungleError;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: VungleNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a0 extends r {
    public Activity A;
    public MainNativeAdCallBack B;
    public int C;
    public int D;
    public String E = "";
    public String F = "";
    public final a G = new a();

    /* JADX INFO: compiled from: VungleNative.java */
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
            a0.this.B.onAdClick();
        }

        public final void onAdFailedToLoad(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            a0.this.D(vungleError.getMessage() + ", " + vungleError.getErrorMessage() + ", " + vungleError.getLocalizedMessage());
        }

        public final void onAdFailedToPlay(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
            a0.this.D(vungleError.getMessage() + ", " + vungleError.getErrorMessage() + ", " + vungleError.getLocalizedMessage());
        }

        public final void onAdImpression(@NonNull BaseAd baseAd) {
            a0 a0Var = a0.this;
            a0Var.B.onAdShow(aj.l.f(null, ((j.d) a0Var).e));
        }

        public final void onAdLoaded(@NonNull BaseAd baseAd) {
            int i;
            int i2;
            if (baseAd == null || !baseAd.canPlayAd().booleanValue()) {
                a0.this.B("");
                return;
            }
            try {
                a0 a0Var = a0.this;
                i.e eVar = ((j.d) a0Var).j;
                if (eVar == null || (i = eVar.d) == 0) {
                    i = 1056;
                }
                int i3 = i;
                if (eVar == null || (i2 = eVar.e) == 0) {
                    i2 = 465;
                }
                d.j jVar = new d.j(a0Var.A, (NativeAd) baseAd, i3, i2, a0.this.C, a0.this.D);
                aj.w.a(jVar.a());
                a0.this.B.onAdLoaded(jVar.a());
            } catch (Exception e) {
                AdLog.e(e.getMessage(), e);
                a0.this.z(e);
            }
        }
    }

    public final void L(Activity activity, int i, int i2, j.j.a aVar) {
        this.A = activity;
        this.B = aVar;
        this.C = i;
        this.D = i2;
        i.e eVar = ((j.d) this).j;
        this.E = eVar.a;
        this.F = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.E);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.F);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity.getApplicationContext(), this.E, new u(this, activity));
    }
}
