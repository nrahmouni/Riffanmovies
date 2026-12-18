package l;

import android.app.Activity;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: AdmobNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c extends r {
    public MainNativeAdCallBack A;
    public NativeAd B;
    public d.b C;
    public AdInfo D;
    public long E = 0L;
    public String F = "";
    public final a G = new a();

    /* JADX INFO: compiled from: AdmobNative.java */
    public class a extends AdListener {
        public a() {
        }

        public final void onAdFailedToLoad(LoadAdError loadAdError) {
            c.this.B(loadAdError.getCode() + ", " + loadAdError.getMessage());
        }

        public final void onAdClicked() {
            super.onAdClicked();
            c.this.A.onAdClick();
        }

        public final void onAdClosed() {
            super.onAdClosed();
        }

        public final void onAdImpression() {
            super.onAdImpression();
            MainNativeAdCallBack mainNativeAdCallBack = c.this.A;
            c cVar = c.this;
            mainNativeAdCallBack.onAdShow(cVar.n(cVar.D));
        }

        public final void onAdLoaded() {
            super.onAdLoaded();
            if (c.this.C != null) {
                aj.w.a(c.this.C.b());
                c.this.A.onAdLoaded(c.this.C.b());
            }
        }
    }

    public final boolean C() {
        return true;
    }

    public final boolean E() {
        try {
            return System.currentTimeMillis() - this.E > 3600000;
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return true;
        }
    }

    @Override // l.r
    public final void L(Activity activity, int i, int i2, j.j.a aVar) {
        this.A = aVar;
        this.F = ((j.d) this).j.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("unitID ");
        sbIL1Iii.append(this.F);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity, new f(this, activity, i, i2));
        Constant.addFragmentListener(activity, new h(this));
    }
}
