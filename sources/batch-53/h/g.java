package h;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.vungle.ads.internal.Constants;
import com.yk.e.I1I;
import com.yk.e.callBack.MainMRECCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.IL1Iii;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: ApplovinMREC.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g extends i {
    public MainMRECCallBack E;
    public MaxAdView F;
    public MaxAd G;
    public String D = "MaxMREC";
    public boolean H = false;
    public boolean I = false;
    public boolean J = false;
    public String K = "";

    /* JADX INFO: compiled from: ApplovinMREC.java */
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
            MainMRECCallBack mainMRECCallBack = g.this.E;
            if (mainMRECCallBack != null) {
                mainMRECCallBack.onAdClick();
            }
        }

        public final void onAdDisplayFailed(@NonNull MaxAd maxAd, @NonNull MaxError maxError) {
            g.this.B(maxError.getCode() + " " + maxError.getMessage());
        }

        public final void onAdDisplayed(@NonNull MaxAd maxAd) {
            g gVar = g.this;
            gVar.G = maxAd;
            MainMRECCallBack mainMRECCallBack = gVar.E;
            if (mainMRECCallBack == null || !gVar.C) {
                return;
            }
            mainMRECCallBack.onAdShow(aj.l.f(maxAd, ((j.d) gVar).e));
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

    @Override // h.i
    public final void M(Activity activity, j.c.a aVar) {
        int i;
        int i2;
        try {
            this.K = ((j.d) this).j.c;
            this.E = aVar;
            View viewInflate = LayoutInflater.from(activity).inflate(IDUtil.getLayoutID(activity, "main_layout_banner_applovin"), (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(IDUtil.getViewID(activity, "main_applovin_banner_root_rl"));
            MaxAdView maxAdView = new MaxAdView(this.K, MaxAdFormat.MREC, activity);
            this.F = maxAdView;
            maxAdView.setListener(new a(viewInflate));
            this.F.setRevenueListener(new f());
            int iDpToPx = AppLovinSdkUtils.dpToPx(activity, com.safedk.android.internal.d.a);
            int iDpToPx2 = AppLovinSdkUtils.dpToPx(activity, 250);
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
            layoutParams.width = this.A;
            layoutParams.height = this.B;
            viewInflate.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iDpToPx, iDpToPx2);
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
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            z(e2);
        }
    }

    @Override // h.i
    public final void O() {
        AdLog.d(this.D, "resAutoRefresh");
        if (!((j.d) this).j.h.equals(Constants.AD_VISIBILITY_INVISIBLE) || this.F == null) {
            return;
        }
        AdLog.d(this.D, "startAutoRefresh");
        this.F.startAutoRefresh();
    }

    @Override // h.i
    public final void P() {
        MainMRECCallBack mainMRECCallBack = this.E;
        if (mainMRECCallBack != null) {
            mainMRECCallBack.onAdShow(aj.l.f(this.G, ((j.d) this).e));
        }
    }

    public final void S(Activity activity, int i, int i2) {
        int i3 = this.A;
        if (i3 == 0) {
            this.A = (this.B * i) / i2;
        } else {
            int i4 = this.B;
            if (i4 == 0) {
                this.B = (i3 * i2) / i;
            } else {
                this.A = (int) (i * (i4 / i2));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(activity);
        if (this.A == 0 && this.B == 0) {
            this.A = screenWidth;
            this.B = (i2 * screenWidth) / i;
        }
        if (this.A >= screenWidth) {
            this.A = screenWidth;
            this.B = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(activity);
        if (this.B >= screenHeight) {
            this.B = screenHeight;
            this.A = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(this.A);
        AdLog.d(this.D, sbIL1Iii.toString());
        AdLog.d(this.D, "expressHeight " + this.B);
    }

    public final void Y() {
        if (this.F != null) {
            AdLog.d(this.D, "stopAutoRefresh");
            this.F.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
            this.F.stopAutoRefresh();
        }
    }
}
