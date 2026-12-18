package e;

import android.app.Activity;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainWdNativeAdCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: AdmobWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d extends q {
    public MainWdNativeAdCallback K;
    public NativeAd L;
    public d.b M;
    public AdInfo O;
    public String N = "";
    public final a P = new a();

    /* JADX INFO: compiled from: AdmobWorldNative.java */
    public class a extends AdListener {
        public a() {
        }

        public final void onAdFailedToLoad(LoadAdError loadAdError) {
            d.this.B(loadAdError.getCode() + ", " + loadAdError.getMessage());
        }

        public final void onAdClicked() {
            super.onAdClicked();
            d.this.K.onAdClick();
        }

        public final void onAdClosed() {
            super.onAdClosed();
        }

        public final void onAdImpression() {
            super.onAdImpression();
            MainWdNativeAdCallback mainWdNativeAdCallback = d.this.K;
            d dVar = d.this;
            mainWdNativeAdCallback.onAdShow(dVar.n(dVar.O));
        }

        public final void onAdLoaded() {
            super.onAdLoaded();
            if (d.this.M != null) {
                aj.w.a(d.this.M.b());
                d.this.K.onAdLoaded(d.this.M.b());
            }
        }
    }

    public final void O(Activity activity, j.n.a aVar) {
        this.K = aVar;
        this.N = ((j.d) this).j.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("unitID ");
        sbIL1Iii.append(this.N);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity, new g(this, activity));
        Constant.addFragmentListener(activity, new c(this));
    }
}
