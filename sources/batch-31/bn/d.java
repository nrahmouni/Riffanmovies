package bn;

import android.app.Activity;
import android.view.View;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: AdmobPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d extends q {
    public MainMaterialCallback E;
    public NativeAd F;
    public AdInfo G;
    public d.b H;
    public String I = "";
    public final a J = new a();
    public final b K = new b();

    /* JADX INFO: compiled from: AdmobPauseInterstitial.java */
    public class a extends AdListener {
        public a() {
        }

        public final void onAdFailedToLoad(LoadAdError loadAdError) {
            d.this.B(loadAdError.getCode() + ", " + loadAdError.getMessage());
        }

        public final void onAdClicked() {
            super.onAdClicked();
            d.this.E.onAdClick();
        }

        public final void onAdClosed() {
            super.onAdClosed();
        }

        public final void onAdImpression() {
            super.onAdImpression();
            MainMaterialCallback mainMaterialCallback = d.this.E;
            d dVar = d.this;
            mainMaterialCallback.onAdShow(dVar.n(dVar.G));
        }

        public final void onAdLoaded() {
            super.onAdLoaded();
            if (d.this.H != null) {
                aj.w.a(d.this.H.b());
                d.this.E.onAdLoaded(d.this.H.b());
            }
        }

        public final void onAdOpened() {
            super.onAdOpened();
            d dVar = d.this;
            if (dVar.C) {
                dVar.Q();
                d.this.E.onAdClose();
            }
        }

        public final void onAdSwipeGestureClicked() {
            super.onAdSwipeGestureClicked();
        }
    }

    /* JADX INFO: compiled from: AdmobPauseInterstitial.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d.this.Q();
            d.this.E.onAdClose();
        }
    }

    @Override // bn.q
    public final void N(Activity activity, j.m.a aVar) {
        this.E = aVar;
        this.I = ((j.d) this).j.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("unitID ");
        sbIL1Iii.append(this.I);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity, new g(this, activity));
        Constant.addFragmentListener(activity, new c(this));
    }

    @Override // bn.q
    public final void Q() {
        try {
            d.b bVar = this.H;
            if (bVar != null) {
                aj.w.a(bVar.b());
            }
            NativeAd nativeAd = this.F;
            if (nativeAd != null) {
                nativeAd.destroy();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }
}
