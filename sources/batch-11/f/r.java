package f;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeAdView;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: FacebookBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r extends l {
    public Activity C;
    public MainBannerCallBack D;
    public NativeAd E;
    public String F = "";
    public a G = new a();

    /* JADX INFO: compiled from: FacebookBanner.java */
    public class a implements NativeAdListener {

        /* JADX INFO: renamed from: f.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FacebookBanner.java */
        public class RunnableC0004a implements Runnable {
            public RunnableC0004a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                int i2;
                r rVar = r.this;
                i.e eVar = ((j.d) rVar).j;
                if (eVar == null || (i = eVar.d) == 0) {
                    i = 1000;
                }
                if (eVar == null || (i2 = eVar.e) == 0) {
                    i2 = 570;
                }
                r.Q(rVar, rVar.C, i, i2);
                View viewRender = NativeAdView.render(r.this.C, r.this.E);
                View viewInflate = LayoutInflater.from(r.this.C).inflate(IDUtil.getLayoutID(r.this.C, "main_layout_native_facebook_render"), (ViewGroup) null);
                RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(IDUtil.getViewID(r.this.C, "main_fb_native_root_rl"));
                ((LinearLayout) viewInflate.findViewById(IDUtil.getViewID(r.this.C, "main_fb_native_content_ly"))).addView(viewRender, -1, -1);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
                r rVar2 = r.this;
                layoutParams.width = rVar2.A;
                layoutParams.height = rVar2.B;
                viewInflate.setLayoutParams(layoutParams);
                r.this.D.onAdLoaded(viewInflate);
            }
        }

        public final void onMediaDownloaded(Ad ad) {
        }

        public a() {
        }

        public final void onAdClicked(Ad ad) {
            r.this.D.onAdClick();
        }

        public final void onAdLoaded(Ad ad) {
            try {
                if (r.this.E != null && r.this.E == ad) {
                    if (r.this.E.isAdInvalidated()) {
                        r.this.B("nativeAd is invalidated");
                        return;
                    } else {
                        r.this.C.runOnUiThread(new RunnableC0004a());
                        return;
                    }
                }
                r.this.B("nativeAd is null or nativeAd != ad");
            } catch (Exception e2) {
                AdLog.e(e2.getMessage(), e2);
                r.this.D(e2.getMessage());
            }
        }

        public final void onError(Ad ad, AdError adError) {
            r.this.D(adError.getErrorCode() + ", " + adError.getErrorMessage());
        }

        public final void onLoggingImpression(Ad ad) {
            r rVar = r.this;
            rVar.D.onAdShow(aj.l.f(ad, ((j.d) rVar).e));
        }
    }

    public static void Q(r rVar, Activity activity, int i, int i2) {
        int i3 = rVar.A;
        if (i3 == 0) {
            rVar.A = (rVar.B * i) / i2;
        } else {
            int i5 = rVar.B;
            if (i5 == 0) {
                rVar.B = (i3 * i2) / i;
            } else {
                rVar.A = (int) (i * (i5 / i2));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(activity);
        if (rVar.A == 0 && rVar.B == 0) {
            rVar.A = screenWidth;
            rVar.B = (i2 * screenWidth) / i;
        }
        if (rVar.A >= screenWidth) {
            rVar.A = screenWidth;
            rVar.B = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(activity);
        if (rVar.B >= screenHeight) {
            rVar.B = screenHeight;
            rVar.A = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(rVar.A);
        AdLog.d(sbIL1Iii.toString());
        AdLog.d("expressHeight " + rVar.B);
    }

    @Override // f.l
    public final void M(Activity activity, j.k.a aVar) {
        this.C = activity;
        this.D = aVar;
        try {
            this.F = ((j.d) this).j.c;
            AdLog.i("placement_id " + this.F);
            ILil.I1I(activity.getApplicationContext(), new u(this, activity));
            Constant.addFragmentListener(activity, new f.a(this));
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            D(e2.getMessage());
        }
    }
}
