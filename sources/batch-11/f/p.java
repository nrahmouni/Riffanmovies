package f;

import android.app.Activity;
import android.view.View;
import com.applovin.mediation.MaxAd;
import com.yk.e.I1I;
import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: ApplovinBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p extends l {
    public aj.p C;
    public MainBannerCallBack D;

    /* JADX INFO: compiled from: ApplovinBanner.java */
    public class a implements aj.p.e {
        public a() {
        }

        public /* synthetic */ a(p pVar, int i) {
            this();
        }

        public final void onAdClick() {
            MainBannerCallBack mainBannerCallBack = p.this.D;
            if (mainBannerCallBack != null) {
                mainBannerCallBack.onAdClick();
            }
        }

        public final void onAdLoaded(View view) {
            MainBannerCallBack mainBannerCallBack = p.this.D;
            if (mainBannerCallBack != null) {
                mainBannerCallBack.onAdLoaded(view);
            }
        }

        public final void onAdShow(AdInfo adInfo) {
            MainBannerCallBack mainBannerCallBack = p.this.D;
            if (mainBannerCallBack != null) {
                mainBannerCallBack.onAdShow(adInfo);
            }
        }
    }

    public final boolean C() {
        return true;
    }

    public final boolean E() {
        MaxAd maxAdC;
        try {
            aj.p pVar = this.C;
            if (pVar == null || (maxAdC = pVar.c()) == null || maxAdC.getNativeAd() == null) {
                return true;
            }
            return maxAdC.getNativeAd().isExpired();
        } catch (Exception e2) {
            b.d.a(e2, I1I.IL1Iii("isExpired error, msg = "), e2);
            return true;
        }
    }

    @Override // f.l
    public final void M(Activity activity, j.k.a aVar) {
        int i;
        int i2;
        try {
            i.e eVar = ((j.d) this).j;
            String str = eVar.c;
            this.D = aVar;
            aj.p pVar = new aj.p(activity, ((j.d) this).h, ((j.d) this).e, str, eVar, ((j.f) this).w, new a(this, 0));
            this.C = pVar;
            pVar.o(((j.d) this).r);
            i.e eVar2 = ((j.d) this).j;
            if (eVar2 == null || (i = eVar2.d) == 0) {
                i = 1000;
            }
            if (eVar2 == null || (i2 = eVar2.e) == 0) {
                i2 = 570;
            }
            this.C.e(i, i2, this.A, this.B);
            this.C.f(new s(this));
            this.C.l(activity);
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            z(e2);
        }
    }
}
