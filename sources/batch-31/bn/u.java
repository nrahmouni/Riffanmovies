package bn;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: PanglePauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class u extends q {
    public MainMaterialCallback E;
    public d.c F;
    public String G = "";
    public String H = "";
    public final a I = new a();
    public b J = new b();

    /* JADX INFO: compiled from: PanglePauseInterstitial.java */
    public class a implements PAGNativeAdLoadListener {
        public final void onAdLoaded(Object obj) {
            int i;
            int i2;
            PAGNativeAd pAGNativeAd = (PAGNativeAd) obj;
            u uVar = u.this;
            i.e eVar = ((j.d) uVar).j;
            if (eVar == null || (i = eVar.d) == 0) {
                i = 1000;
            }
            if (eVar == null || (i2 = eVar.e) == 0) {
                i2 = 570;
            }
            int i3 = i2;
            ImageView imageView = uVar.F.g;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            u uVar2 = u.this;
            d.c cVar = uVar2.F;
            cVar.b = uVar2.J;
            cVar.d(pAGNativeAd, i, i3, uVar2.A, uVar2.B);
        }

        public a() {
        }

        public final void onError(int i, String str) {
            u.this.B(i + ", " + str);
        }
    }

    /* JADX INFO: compiled from: PanglePauseInterstitial.java */
    public class b implements d.c.a {
        @Override // d.c.a
        public final void onVideoAdPaused() {
        }

        public b() {
        }

        @Override // d.c.a
        public final void IL1Iii() {
            u uVar = u.this;
            uVar.E.onAdShow(aj.l.f(null, ((j.d) uVar).e));
        }

        @Override // d.c.a
        public final void onAdClick() {
            u.this.E.onAdClick();
            u uVar = u.this;
            if (uVar.C) {
                uVar.Q();
                u.this.E.onAdClose();
            }
        }

        @Override // d.c.a
        public final void onAdClose() {
            u.this.E.onAdClose();
        }

        @Override // d.c.a
        public final void onAdLoaded(View view) {
            u.this.E.onAdLoaded(view);
        }

        @Override // d.c.a
        public final void onVideoAdComplete() {
            u.this.E.onAdVideoComplete();
        }

        @Override // d.c.a
        public final void onVideoAdPlay() {
            u.this.E.onAdVideoStart();
        }

        @Override // d.c.a
        public final void onVideoError() {
            u.this.D("");
        }
    }

    @Override // bn.q
    public final void N(Activity activity, j.m.a aVar) {
        this.E = aVar;
        i.e eVar = ((j.d) this).j;
        this.G = eVar.a;
        this.H = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.G);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.H);
        AdLog.d(sbIL1Iii.toString());
        this.F = new d.c(activity);
        ILil.IL1Iii(activity.getApplicationContext(), new bn.a(this, activity), this.G);
    }

    @Override // bn.q
    public final void Q() {
        try {
            d.c cVar = this.F;
            if (cVar != null) {
                aj.w.a(cVar.a());
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }
}
