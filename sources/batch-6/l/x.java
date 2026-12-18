package l;

import android.app.Activity;
import android.view.View;
import com.applovin.mediation.MaxAd;
import com.yk.e.I1I;
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: ApplovinNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x extends r {
    public MainNativeAdCallBack A;
    public aj.p B;

    /* JADX INFO: compiled from: ApplovinNative.java */
    public class a implements aj.p.e {
        public a() {
        }

        public /* synthetic */ a(x xVar, int i) {
            this();
        }

        public final void onAdClick() {
            MainNativeAdCallBack mainNativeAdCallBack = x.this.A;
            if (mainNativeAdCallBack != null) {
                mainNativeAdCallBack.onAdClick();
            }
        }

        public final void onAdLoaded(View view) {
            MainNativeAdCallBack mainNativeAdCallBack = x.this.A;
            if (mainNativeAdCallBack != null) {
                mainNativeAdCallBack.onAdLoaded(view);
            }
        }

        public final void onAdShow(AdInfo adInfo) {
            MainNativeAdCallBack mainNativeAdCallBack = x.this.A;
            if (mainNativeAdCallBack != null) {
                mainNativeAdCallBack.onAdShow(adInfo);
            }
        }
    }

    public final boolean C() {
        return true;
    }

    public final boolean E() {
        MaxAd maxAdC;
        try {
            aj.p pVar = this.B;
            if (pVar == null || (maxAdC = pVar.c()) == null || maxAdC.getNativeAd() == null) {
                return true;
            }
            return maxAdC.getNativeAd().isExpired();
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("isExpired error, msg = "), e);
            return true;
        }
    }

    public final void L(Activity activity, int i, int i2, j.j.a aVar) {
        int i3;
        int i4;
        try {
            i.e eVar = ((j.d) this).j;
            String str = eVar.c;
            this.A = aVar;
            aj.p pVar = new aj.p(activity, ((j.d) this).h, ((j.d) this).e, str, eVar, ((j.f) this).w, new a(this, 0));
            this.B = pVar;
            pVar.o(((j.d) this).r);
            i.e eVar2 = ((j.d) this).j;
            if (eVar2 == null || (i3 = eVar2.d) == 0) {
                i3 = 1056;
            }
            if (eVar2 == null || (i4 = eVar2.e) == 0) {
                i4 = 465;
            }
            this.B.e(i3, i4, i, i2);
            this.B.f(new j(this));
            this.B.l(activity);
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
