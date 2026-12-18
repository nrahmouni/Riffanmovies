package e;

import android.app.Activity;
import android.view.View;
import com.applovin.mediation.MaxAd;
import com.yk.e.I1I;
import com.yk.e.callBack.MainWdNativeAdCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;

/* JADX INFO: compiled from: ApplovinWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class w extends q {
    public aj.p K;
    public MainWdNativeAdCallback L;

    /* JADX INFO: compiled from: ApplovinWorldNative.java */
    public class a implements aj.p.e {
        public a() {
        }

        public /* synthetic */ a(w wVar, int i) {
            this();
        }

        public final void onAdClick() {
            MainWdNativeAdCallback mainWdNativeAdCallback = w.this.L;
            if (mainWdNativeAdCallback != null) {
                mainWdNativeAdCallback.onAdClick();
            }
        }

        public final void onAdLoaded(View view) {
            MainWdNativeAdCallback mainWdNativeAdCallback = w.this.L;
            if (mainWdNativeAdCallback != null) {
                mainWdNativeAdCallback.onAdLoaded(view);
            }
        }

        public final void onAdShow(AdInfo adInfo) {
            MainWdNativeAdCallback mainWdNativeAdCallback = w.this.L;
            if (mainWdNativeAdCallback != null) {
                mainWdNativeAdCallback.onAdShow(adInfo);
            }
        }
    }

    public final boolean C() {
        return true;
    }

    public final boolean E() {
        MaxAd maxAdC;
        try {
            aj.p pVar = this.K;
            if (pVar == null || (maxAdC = pVar.c()) == null || maxAdC.getNativeAd() == null) {
                return true;
            }
            return maxAdC.getNativeAd().isExpired();
        } catch (Exception e2) {
            b.d.a(e2, I1I.IL1Iii("isExpired error, msg = "), e2);
            return true;
        }
    }

    public final void O(Activity activity, j.n.a aVar) {
        try {
            i.e eVar = ((j.d) this).j;
            String str = eVar.c;
            this.L = aVar;
            aj.p pVar = new aj.p(activity, ((j.d) this).h, ((j.d) this).e, str, eVar, ((j.f) this).w, new a(this, 0));
            this.K = pVar;
            pVar.o(((j.d) this).r);
            int dimensionPixelOffset = activity.getResources().getDimensionPixelOffset(IDUtil.getDimen(activity, "dp_135"));
            this.K.e(-1, dimensionPixelOffset, -1, dimensionPixelOffset);
            this.K.f(new i(this));
            this.K.a();
            this.K.l(activity);
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            z(e2);
        }
    }
}
