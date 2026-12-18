package zi;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainThirdBannerCallBack;
import com.yk.e.object.AdInfo;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: AdmobThirdBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends i {
    public MainThirdBannerCallBack E;
    public AdView F;
    public View G;
    public String D = "AdmobThirdBanner";
    public final AdInfo H = new AdInfo();
    public boolean I = false;
    public String J = "";
    public C0003a K = new C0003a();

    /* JADX INFO: renamed from: zi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdmobThirdBanner.java */
    public class C0003a extends AdListener {

        /* JADX INFO: renamed from: zi.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AdmobThirdBanner.java */
        public class C0004a implements OnPaidEventListener {
            public C0004a() {
            }

            public final void onPaidEvent(@NonNull AdValue adValue) {
                String str;
                a.this.p(adValue.getValueMicros() / 1000000.0d);
                a aVar = a.this;
                StringBuilder sbIL1Iii = I1I.IL1Iii("admob_");
                a aVar2 = a.this;
                sbIL1Iii.append(a.X(aVar2, aVar2.F));
                aVar.J(sbIL1Iii.toString());
                a.this.A(adValue);
                a.this.H.setRevenue(adValue.getValueMicros() / 1000000.0d);
                int precisionType = adValue.getPrecisionType();
                if (precisionType == 0) {
                    str = "UNKNOWN";
                } else if (precisionType != 1) {
                    str = precisionType != 3 ? "PUBLISHER_PROVIDED" : "PRECISE";
                } else {
                    str = "ESTIMATED";
                }
                a.this.H.setRevenuePrecision(str);
                AdInfo adInfo = a.this.H;
                a aVar3 = a.this;
                adInfo.setNetworkName(a.X(aVar3, aVar3.F));
            }
        }

        public C0003a() {
        }

        public final void onAdClicked() {
            super.onAdClicked();
            if (a.this.E != null) {
                a.this.E.onAdClick();
            }
        }

        public final void onAdClosed() {
            super.onAdClosed();
        }

        public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            a.this.B(loadAdError.getCode() + ", " + loadAdError.getMessage());
        }

        public final void onAdImpression() {
            super.onAdImpression();
            if (a.this.E != null) {
                a.this.E.onAdShow(a.this.H);
            }
        }

        public final void onAdLoaded() {
            super.onAdLoaded();
            if (!a.this.I) {
                a.this.I = true;
                a.this.F.setOnPaidEventListener(new C0004a());
                if (a.this.E != null) {
                    a.this.E.onAdLoaded(a.this.G);
                }
            }
        }

        public final void onAdOpened() {
            super.onAdOpened();
        }

        public final void onAdSwipeGestureClicked() {
            super.onAdSwipeGestureClicked();
            a.R(a.this);
        }
    }

    public final boolean C() {
        return false;
    }

    public static void R(a aVar) {
        AdLog.d(aVar.D, "onAdSwipeGestureClicked");
    }

    public static void U(a aVar, Activity activity, int i, int i2) {
        int i3 = ((i) aVar).A;
        if (i3 == 0) {
            ((i) aVar).A = (((i) aVar).B * i) / i2;
        } else {
            int i4 = ((i) aVar).B;
            if (i4 == 0) {
                ((i) aVar).B = (i3 * i2) / i;
            } else {
                ((i) aVar).A = (int) (i * (i4 / i2));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(activity);
        if (((i) aVar).A == 0 && ((i) aVar).B == 0) {
            ((i) aVar).A = screenWidth;
            ((i) aVar).B = (i2 * screenWidth) / i;
        }
        if (((i) aVar).A >= screenWidth) {
            ((i) aVar).A = screenWidth;
            ((i) aVar).B = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(activity);
        if (((i) aVar).B >= screenHeight) {
            ((i) aVar).B = screenHeight;
            ((i) aVar).A = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(((i) aVar).A);
        AdLog.d(aVar.D, sbIL1Iii.toString());
        AdLog.d(aVar.D, "expressHeight " + ((i) aVar).B);
    }

    public final void B(String str) {
        if (this.I) {
            return;
        }
        super.B(str);
    }

    public final void M(Activity activity, j.i.a aVar) {
        try {
            this.E = aVar;
            this.J = ((j.d) this).j.c;
            View viewInflate = LayoutInflater.from(activity).inflate(IDUtil.getLayoutID(activity, "main_layout_banner_admob"), (ViewGroup) null);
            this.G = viewInflate;
            ILil.IL1Iii(activity, new b(this, activity, (LinearLayout) viewInflate.findViewById(IDUtil.getViewID(activity, "main_admob_banner_root_rl"))));
            Constant.addFragmentListener(activity, new e(this));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public static AdSize S(a aVar, int i, int i2) {
        AdSize adSize;
        aVar.getClass();
        try {
            if (i == 1000 && i2 == 570) {
                adSize = AdSize.LARGE_BANNER;
            } else {
                adSize = AdSize.BANNER;
            }
            return adSize;
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            return AdSize.BANNER;
        }
    }

    public static String X(a aVar, AdView adView) {
        aVar.getClass();
        try {
            if (adView.getResponseInfo() != null && adView.getResponseInfo().getLoadedAdapterResponseInfo() != null) {
                return adView.getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
        return "admob";
    }
}
