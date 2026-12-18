package bn;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.NativeBannerAdView;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: FacebookPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e extends q {
    public Activity E;
    public MainMaterialCallback F;
    public NativeBannerAd G;
    public View H;
    public String I = "";
    public a J = new a();
    public b K = new b();

    /* JADX INFO: compiled from: FacebookPauseInterstitial.java */
    public class a implements NativeAdListener {

        /* JADX INFO: renamed from: bn.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FacebookPauseInterstitial.java */
        public class RunnableC0005a implements Runnable {
            public RunnableC0005a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                int i2;
                NativeBannerAdView.Type type;
                e eVar = e.this;
                i.e eVar2 = ((j.d) eVar).j;
                if (eVar2 == null || (i = eVar2.d) == 0) {
                    i = 1056;
                }
                if (eVar2 == null || (i2 = eVar2.e) == 0) {
                    i2 = 465;
                }
                e.T(eVar, eVar.E, i, i2);
                int layoutID = IDUtil.getLayoutID(e.this.E, "main_layout_native_facebook_render");
                e eVar3 = e.this;
                eVar3.H = LayoutInflater.from(eVar3.E).inflate(layoutID, (ViewGroup) null);
                RelativeLayout relativeLayout = (RelativeLayout) e.this.H.findViewById(IDUtil.getViewID(e.this.E, "main_fb_native_root_rl"));
                LinearLayout linearLayout = (LinearLayout) e.this.H.findViewById(IDUtil.getViewID(e.this.E, "main_fb_native_content_ly"));
                ImageView imageView = (ImageView) e.this.H.findViewById(IDUtil.getViewID(e.this.E, "main_fb_native_im_close"));
                e eVar4 = e.this;
                int i3 = eVar4.B;
                if (i3 <= 50) {
                    type = NativeBannerAdView.Type.HEIGHT_50;
                } else {
                    type = i3 <= 100 ? NativeBannerAdView.Type.HEIGHT_100 : NativeBannerAdView.Type.HEIGHT_120;
                }
                linearLayout.addView(NativeBannerAdView.render(eVar4.E, e.this.G, type), -1, -1);
                imageView.setOnClickListener(e.this.K);
                imageView.setVisibility(0);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
                e eVar5 = e.this;
                layoutParams.width = eVar5.A;
                layoutParams.height = eVar5.B;
                eVar5.H.setLayoutParams(layoutParams);
                e.this.F.onAdLoaded(e.this.H);
            }
        }

        public final void onMediaDownloaded(Ad ad) {
        }

        public a() {
        }

        public final void onAdClicked(Ad ad) {
            e.this.F.onAdClick();
            e eVar = e.this;
            if (eVar.C) {
                eVar.Q();
                e.this.F.onAdClose();
            }
        }

        public final void onAdLoaded(Ad ad) {
            try {
                if (e.this.G != null && e.this.G == ad) {
                    if (e.this.G.isAdInvalidated()) {
                        e.this.B("nativeAd is invalidated");
                        return;
                    } else {
                        e.this.E.runOnUiThread(new RunnableC0005a());
                        return;
                    }
                }
                e.this.B("nativeAd is null or nativeAd != ad");
            } catch (Exception e) {
                AdLog.e(e.getMessage(), e);
                e.this.D(e.getMessage());
            }
        }

        public final void onError(Ad ad, AdError adError) {
            e.this.D(adError.getErrorCode() + ", " + adError.getErrorMessage());
        }

        public final void onLoggingImpression(Ad ad) {
            e eVar = e.this;
            eVar.F.onAdShow(aj.l.f(ad, ((j.d) eVar).e));
        }
    }

    /* JADX INFO: compiled from: FacebookPauseInterstitial.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            e.this.Q();
            e.this.F.onAdClose();
        }
    }

    public static void T(e eVar, Activity activity, int i, int i2) {
        int i3 = eVar.A;
        if (i3 == 0) {
            eVar.A = (eVar.B * i) / i2;
        } else {
            int i4 = eVar.B;
            if (i4 == 0) {
                eVar.B = (i3 * i2) / i;
            } else {
                eVar.A = (int) (i * (i4 / i2));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(activity);
        if (eVar.A == 0 && eVar.B == 0) {
            eVar.A = screenWidth;
            eVar.B = (i2 * screenWidth) / i;
        }
        if (eVar.A >= screenWidth) {
            eVar.A = screenWidth;
            eVar.B = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(activity);
        if (eVar.B >= screenHeight) {
            eVar.B = screenHeight;
            eVar.A = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(eVar.A);
        AdLog.d(sbIL1Iii.toString());
        AdLog.d("expressHeight " + eVar.B);
    }

    @Override // bn.q
    public final void N(Activity activity, j.m.a aVar) {
        this.E = activity;
        this.F = aVar;
        try {
            this.I = ((j.d) this).j.c;
            AdLog.i("placement_id " + this.I);
            ILil.I1I(activity.getApplicationContext(), new x(this, activity));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            D(e.getMessage());
        }
    }

    @Override // bn.q
    public final void Q() {
        try {
            View view = this.H;
            if (view != null) {
                aj.w.a(view);
            }
            NativeBannerAd nativeBannerAd = this.G;
            if (nativeBannerAd != null) {
                nativeBannerAd.destroy();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }
}
