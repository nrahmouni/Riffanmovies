package l;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.NativeBannerAdView;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: FacebookNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class n extends r {
    public Activity A;
    public MainNativeAdCallBack B;
    public NativeBannerAd C;
    public int D;
    public int E;
    public String F = "";
    public a G = new a();

    /* JADX INFO: compiled from: FacebookNative.java */
    public class a implements NativeAdListener {

        /* JADX INFO: renamed from: l.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FacebookNative.java */
        public class RunnableC0009a implements Runnable {
            public RunnableC0009a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                int i2;
                NativeBannerAdView.Type type;
                n nVar = n.this;
                i.e eVar = ((j.d) nVar).j;
                if (eVar == null || (i = eVar.d) == 0) {
                    i = 1056;
                }
                if (eVar == null || (i2 = eVar.e) == 0) {
                    i2 = 465;
                }
                n.O(nVar, nVar.A, i, i2);
                View viewInflate = LayoutInflater.from(n.this.A).inflate(IDUtil.getLayoutID(n.this.A, "main_layout_native_facebook_render"), (ViewGroup) null);
                RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(IDUtil.getViewID(n.this.A, "main_fb_native_root_rl"));
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(IDUtil.getViewID(n.this.A, "main_fb_native_content_ly"));
                if (n.this.E <= 50) {
                    type = NativeBannerAdView.Type.HEIGHT_50;
                } else {
                    type = n.this.E <= 100 ? NativeBannerAdView.Type.HEIGHT_100 : NativeBannerAdView.Type.HEIGHT_120;
                }
                linearLayout.addView(NativeBannerAdView.render(n.this.A, n.this.C, type), -1, -1);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
                layoutParams.width = n.this.D;
                layoutParams.height = n.this.E;
                viewInflate.setLayoutParams(layoutParams);
                n.this.B.onAdLoaded(viewInflate);
            }
        }

        public final void onMediaDownloaded(Ad ad) {
        }

        public a() {
        }

        public final void onAdClicked(Ad ad) {
            n.this.B.onAdClick();
        }

        public final void onAdLoaded(Ad ad) {
            try {
                if (n.this.C != null && n.this.C == ad) {
                    if (n.this.C.isAdInvalidated()) {
                        n.this.B("nativeAd is invalidated");
                        return;
                    } else {
                        n.this.A.runOnUiThread(new RunnableC0009a());
                        return;
                    }
                }
                n.this.B("nativeAd is null or nativeAd != ad");
            } catch (Exception e) {
                AdLog.e(e.getMessage(), e);
                n.this.D(e.getMessage());
            }
        }

        public final void onError(Ad ad, AdError adError) {
            n.this.D(adError.getErrorCode() + ", " + adError.getErrorMessage());
        }

        public final void onLoggingImpression(Ad ad) {
            n nVar = n.this;
            nVar.B.onAdShow(aj.l.f(ad, ((j.d) nVar).e));
        }
    }

    public static void O(n nVar, Activity activity, int i, int i2) {
        int i3 = nVar.D;
        if (i3 == 0) {
            nVar.D = (nVar.E * i) / i2;
        } else {
            int i4 = nVar.E;
            if (i4 == 0) {
                nVar.E = (i3 * i2) / i;
            } else {
                nVar.D = (int) (i * (i4 / i2));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(activity);
        if (nVar.D == 0 && nVar.E == 0) {
            nVar.D = screenWidth;
            nVar.E = (i2 * screenWidth) / i;
        }
        if (nVar.D >= screenWidth) {
            nVar.D = screenWidth;
            nVar.E = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(activity);
        if (nVar.E >= screenHeight) {
            nVar.E = screenHeight;
            nVar.D = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(nVar.D);
        AdLog.d(sbIL1Iii.toString());
        AdLog.d("expressHeight " + nVar.E);
    }

    @Override // l.r
    public final void L(Activity activity, int i, int i2, j.j.a aVar) {
        this.A = activity;
        this.B = aVar;
        this.D = i;
        this.E = i2;
        try {
            this.F = ((j.d) this).j.c;
            AdLog.i("placement_id " + this.F);
            ILil.I1I(activity.getApplicationContext(), new y(this, activity));
            Constant.addFragmentListener(activity, new g(this));
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            D(e.getMessage());
        }
    }
}
