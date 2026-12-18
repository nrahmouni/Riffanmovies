package zi;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.yk.e.I1I;
import com.yk.e.callBack.MainThirdBannerCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.IL1Iii;
import com.yk.e.util.PixValue;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: ApplovinThirdBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g extends i {
    public MainThirdBannerCallBack E;
    public MaxAdView F;
    public MaxAd G;
    public String D = "MaxThirdBanner";
    public boolean H = false;
    public boolean I = false;
    public boolean J = false;
    public String K = "";

    /* JADX INFO: compiled from: ApplovinThirdBanner.java */
    public class a implements MaxAdViewAdListener {
        public final View a;

        public final void onAdCollapsed(@NonNull MaxAd maxAd) {
        }

        public final void onAdExpanded(@NonNull MaxAd maxAd) {
        }

        public final void onAdHidden(@NonNull MaxAd maxAd) {
        }

        public a(View view) {
            this.a = view;
        }

        public final void onAdClicked(@NonNull MaxAd maxAd) {
            MainThirdBannerCallBack mainThirdBannerCallBack = g.this.E;
            if (mainThirdBannerCallBack != null) {
                mainThirdBannerCallBack.onAdClick();
            }
        }

        public final void onAdDisplayFailed(@NonNull MaxAd maxAd, @NonNull MaxError maxError) {
            g.this.B(maxError.getCode() + " " + maxError.getMessage());
        }

        public final void onAdDisplayed(@NonNull MaxAd maxAd) {
            g gVar = g.this;
            gVar.G = maxAd;
            MainThirdBannerCallBack mainThirdBannerCallBack = gVar.E;
            if (mainThirdBannerCallBack == null || !((i) gVar).C) {
                return;
            }
            mainThirdBannerCallBack.onAdShow(aj.l.f(maxAd, ((j.d) gVar).e));
        }

        public final void onAdLoadFailed(@NonNull String str, @NonNull MaxError maxError) {
            g gVar = g.this;
            StringBuilder sbIL1Iii = I1I.IL1Iii("thirdBanner, applovin load failed, msg = ");
            sbIL1Iii.append(maxError.getCode());
            sbIL1Iii.append(" ");
            sbIL1Iii.append(maxError.getMessage());
            g.T(gVar, sbIL1Iii.toString());
            g.this.B(maxError.getCode() + " " + maxError.getMessage());
        }

        public final void onAdLoaded(@NonNull MaxAd maxAd) {
            if (g.this.I || g.this.H) {
                return;
            }
            g.this.H = true;
            g.this.p(maxAd.getRevenue());
            if (g.this.E != null) {
                g.this.E.onAdLoaded(this.a);
            }
        }
    }

    public final boolean C() {
        return false;
    }

    public static void T(g gVar, String str) {
        AdLog.d(gVar.D, str);
    }

    public static void X(g gVar) {
        if (gVar.F != null) {
            AdLog.d(gVar.D, "destroyAdView");
            gVar.F.destroy();
        }
    }

    public final void B(String str) {
        if (this.H || this.I) {
            return;
        }
        this.I = true;
        super.B(str);
    }

    public final void M(Activity activity, j.i.a aVar) {
        int i;
        int i2;
        try {
            this.K = ((j.d) this).j.c;
            this.E = aVar;
            View viewInflate = LayoutInflater.from(activity).inflate(IDUtil.getLayoutID(activity, "main_layout_banner_applovin"), (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(IDUtil.getViewID(activity, "main_applovin_banner_root_rl"));
            MaxAdView maxAdView = new MaxAdView(this.K, activity);
            this.F = maxAdView;
            maxAdView.setListener(new a(viewInflate));
            this.F.setRevenueListener(new f());
            int iValueOf = PixValue.dip.valueOf(50.0f);
            this.F.setBackgroundColor(-16777216);
            i.e eVar = ((j.d) this).j;
            if (eVar == null || (i = eVar.d) == 0) {
                i = 1000;
            }
            if (eVar == null || (i2 = eVar.e) == 0) {
                i2 = 570;
            }
            S(activity, i, i2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams.width = ((i) this).A;
            layoutParams.height = ((i) this).B;
            viewInflate.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, iValueOf);
            layoutParams2.gravity = 17;
            this.F.setLayoutParams(layoutParams2);
            linearLayout.addView(this.F);
            if (((j.d) this).j.h.equals("0")) {
                Y();
            }
            if (!Q()) {
                Y();
            }
            this.F.loadAd();
            new IL1Iii((int) (((j.f) this).w / 1000), new k(this)).IL1Iii();
            Constant.addFragmentListener(activity, new j(this));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }

    public final void O() {
        AdLog.d(this.D, "resAutoRefresh");
        if (!((j.d) this).j.h.equals("1") || this.F == null) {
            return;
        }
        AdLog.d(this.D, "startAutoRefresh");
        this.F.startAutoRefresh();
    }

    public final void P() {
        MainThirdBannerCallBack mainThirdBannerCallBack = this.E;
        if (mainThirdBannerCallBack != null) {
            mainThirdBannerCallBack.onAdShow(aj.l.f(this.G, ((j.d) this).e));
        }
    }

    public final void S(Activity activity, int i, int i2) {
        int i3 = ((i) this).A;
        if (i3 == 0) {
            ((i) this).A = (((i) this).B * i) / i2;
        } else {
            int i4 = ((i) this).B;
            if (i4 == 0) {
                ((i) this).B = (i3 * i2) / i;
            } else {
                ((i) this).A = (int) (i * (i4 / i2));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(activity);
        if (((i) this).A == 0 && ((i) this).B == 0) {
            ((i) this).A = screenWidth;
            ((i) this).B = (i2 * screenWidth) / i;
        }
        if (((i) this).A >= screenWidth) {
            ((i) this).A = screenWidth;
            ((i) this).B = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(activity);
        if (((i) this).B >= screenHeight) {
            ((i) this).B = screenHeight;
            ((i) this).A = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(((i) this).A);
        AdLog.d(this.D, sbIL1Iii.toString());
        AdLog.d(this.D, "expressHeight " + ((i) this).B);
    }

    public final void Y() {
        if (this.F != null) {
            AdLog.d(this.D, "stopAutoRefresh");
            this.F.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
            this.F.stopAutoRefresh();
        }
    }
}
