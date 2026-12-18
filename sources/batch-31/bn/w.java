package bn;

import android.app.Activity;
import android.view.View;
import com.applovin.mediation.MaxAd;
import com.yk.e.I1I;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: ApplovinPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class w extends q {
    public aj.p E;
    public MainMaterialCallback F;
    public a G = new a();

    /* JADX INFO: compiled from: ApplovinPauseInterstitial.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            w.this.Q();
            MainMaterialCallback mainMaterialCallback = w.this.F;
            if (mainMaterialCallback != null) {
                mainMaterialCallback.onAdClose();
            }
        }
    }

    /* JADX INFO: compiled from: ApplovinPauseInterstitial.java */
    public class b implements aj.p.e {
        public b() {
        }

        public /* synthetic */ b(w wVar, int i) {
            this();
        }

        public final void onAdClick() {
            MainMaterialCallback mainMaterialCallback = w.this.F;
            if (mainMaterialCallback != null) {
                mainMaterialCallback.onAdClick();
            }
        }

        public final void onAdLoaded(View view) {
            MainMaterialCallback mainMaterialCallback = w.this.F;
            if (mainMaterialCallback != null) {
                mainMaterialCallback.onAdLoaded(view);
            }
        }

        public final void onAdShow(AdInfo adInfo) {
            MainMaterialCallback mainMaterialCallback = w.this.F;
            if (mainMaterialCallback != null) {
                mainMaterialCallback.onAdShow(adInfo);
            }
        }
    }

    public final boolean C() {
        return true;
    }

    public final boolean E() {
        MaxAd maxAdC;
        try {
            aj.p pVar = this.E;
            if (pVar == null || (maxAdC = pVar.c()) == null || maxAdC.getNativeAd() == null) {
                return true;
            }
            return maxAdC.getNativeAd().isExpired();
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("isExpired error, msg = "), e);
            return true;
        }
    }

    @Override // bn.q
    public final void N(Activity activity, j.m.a aVar) {
        int i;
        int i2;
        try {
            i.e eVar = ((j.d) this).j;
            String str = eVar.c;
            this.F = aVar;
            aj.p pVar = new aj.p(activity, ((j.d) this).h, ((j.d) this).e, str, eVar, ((j.f) this).w, new b(this, 0));
            this.E = pVar;
            pVar.o(((j.d) this).r);
            i.e eVar2 = ((j.d) this).j;
            if (eVar2 == null || (i = eVar2.d) == 0) {
                i = 1000;
            }
            if (eVar2 == null || (i2 = eVar2.e) == 0) {
                i2 = 570;
            }
            this.E.e(i, i2, this.A, this.B);
            this.E.f(new i(this));
            this.E.w();
            this.E.m(this.G);
            this.E.l(activity);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }

    @Override // bn.q
    public final void Q() {
        try {
            d.d dVarQ = this.E.q();
            if (dVarQ != null) {
                aj.w.a(dVarQ.b());
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }
}
