package bn;

import android.app.Activity;
import android.view.View;
import androidx.annotation.NonNull;
import com.yk.e.ILil;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.util.AdLog;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.NativeAd;

/* JADX INFO: compiled from: BigoPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class n extends q {
    public MainMaterialCallback E;
    public NativeAd F;
    public d.a G;
    public String H = "";
    public a I = new a();
    public b J = new b();

    /* JADX INFO: compiled from: BigoPauseInterstitial.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            n.this.Q();
            n.this.E.onAdClose();
        }
    }

    /* JADX INFO: compiled from: BigoPauseInterstitial.java */
    public class b implements AdInteractionListener {
        public final void onAdOpened() {
        }

        public b() {
        }

        public final void onAdClicked() {
            n.this.E.onAdClick();
            n nVar = n.this;
            if (nVar.C) {
                nVar.Q();
                n.this.E.onAdClose();
            }
        }

        public final void onAdClosed() {
            n.this.E.onAdClose();
        }

        public final void onAdError(@NonNull AdError adError) {
            n.this.B(adError.getCode() + ", " + adError.getMessage());
        }

        public final void onAdImpression() {
            n nVar = n.this;
            nVar.E.onAdShow(aj.l.f(null, ((j.d) nVar).e));
        }
    }

    @Override // bn.q
    public final void N(Activity activity, j.m.a aVar) {
        this.E = aVar;
        i.e eVar = ((j.d) this).j;
        String str = eVar.a;
        this.H = eVar.c;
        ILil.IL1Iii(activity, str, new j(this, activity));
    }

    @Override // bn.q
    public final void Q() {
        try {
            d.a aVar = this.G;
            if (aVar != null) {
                aj.w.a(aVar.b());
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
