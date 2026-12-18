package f;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.nativead.NativeAd;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: AdmobBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends l {
    public MainBannerCallBack C;
    public NativeAd D;
    public d.b E;
    public AdInfo F = null;
    public long G = 0L;
    public String H = "";
    public a I = new a();
    public b J = new b();

    /* JADX INFO: compiled from: AdmobBanner.java */
    public class a implements OnPaidEventListener {
        public a() {
        }

        public final void onPaidEvent(@NonNull AdValue adValue) {
            String str;
            i.this.p(adValue.getValueMicros() / 1000000.0d);
            i iVar = i.this;
            StringBuilder sbIL1Iii = I1I.IL1Iii("admob_");
            sbIL1Iii.append(i.this.D.getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
            iVar.J(sbIL1Iii.toString());
            i.this.F = new AdInfo();
            i.this.F.setRevenue(adValue.getValueMicros() / 1000000.0d);
            int precisionType = adValue.getPrecisionType();
            if (precisionType == 0) {
                str = "UNKNOWN";
            } else if (precisionType != 1) {
                str = precisionType != 3 ? "PUBLISHER_PROVIDED" : "PRECISE";
            } else {
                str = "ESTIMATED";
            }
            i.this.F.setRevenuePrecision(str);
            i.this.F.setNetworkName(i.this.D.getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
            i iVar2 = i.this;
            iVar2.A(iVar2.F);
        }
    }

    /* JADX INFO: compiled from: AdmobBanner.java */
    public class b extends AdListener {
        public b() {
        }

        public final void onAdFailedToLoad(LoadAdError loadAdError) {
            i.this.B(loadAdError.getCode() + ", " + loadAdError.getMessage());
        }

        public final void onAdClicked() {
            super.onAdClicked();
            i.this.C.onAdClick();
        }

        public final void onAdClosed() {
            super.onAdClosed();
        }

        public final void onAdImpression() {
            super.onAdImpression();
            MainBannerCallBack mainBannerCallBack = i.this.C;
            i iVar = i.this;
            mainBannerCallBack.onAdShow(iVar.n(iVar.F));
        }

        public final void onAdLoaded() {
            super.onAdLoaded();
            if (i.this.E != null) {
                aj.w.a(i.this.E.b());
                i.this.C.onAdLoaded(i.this.E.b());
            }
        }
    }

    public final boolean E() {
        try {
            return System.currentTimeMillis() - this.G > 3600000;
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            return true;
        }
    }

    @Override // f.l
    public final void M(Activity activity, j.k.a aVar) {
        this.C = aVar;
        this.H = ((j.d) this).j.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("unitID ");
        sbIL1Iii.append(this.H);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity, new c(this, activity));
        Constant.addFragmentListener(activity, new h(this));
    }
}
