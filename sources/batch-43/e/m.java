package e;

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
import com.yk.e.ILil;
import com.yk.e.callBack.MainWdNativeAdCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;

/* JADX INFO: compiled from: FacebookWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class m extends q {
    public Activity K;
    public MainWdNativeAdCallback L;
    public NativeBannerAd M;
    public String N = "";
    public a O = new a();

    /* JADX INFO: compiled from: FacebookWorldNative.java */
    public class a implements NativeAdListener {

        /* JADX INFO: renamed from: e.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FacebookWorldNative.java */
        public class RunnableC0018a implements Runnable {
            public RunnableC0018a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                int dimensionPixelOffset = m.this.K.getResources().getDimensionPixelOffset(IDUtil.getDimen(m.this.K, "dp_135"));
                View viewInflate = LayoutInflater.from(m.this.K).inflate(IDUtil.getLayoutID(m.this.K, "main_layout_native_facebook_render"), (ViewGroup) null);
                RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(IDUtil.getViewID(m.this.K, "main_fb_native_root_rl"));
                ((LinearLayout) viewInflate.findViewById(IDUtil.getViewID(m.this.K, "main_fb_native_content_ly"))).addView(NativeBannerAdView.render(m.this.K, m.this.M, NativeBannerAdView.Type.HEIGHT_100), -1, -1);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = dimensionPixelOffset;
                viewInflate.setLayoutParams(layoutParams);
                m.this.L.onAdLoaded(viewInflate);
            }
        }

        public final void onMediaDownloaded(Ad ad) {
        }

        public a() {
        }

        public final void onAdClicked(Ad ad) {
            m.this.L.onAdClick();
        }

        public final void onAdLoaded(Ad ad) {
            try {
                if (m.this.M != null && m.this.M == ad) {
                    if (m.this.M.isAdInvalidated()) {
                        m.this.B("nativeAd is invalidated");
                        return;
                    } else {
                        m.this.K.runOnUiThread(new RunnableC0018a());
                        return;
                    }
                }
                m.this.B("nativeAd is null or nativeAd != ad");
            } catch (Exception e2) {
                AdLog.e(e2.getMessage(), e2);
                m.this.D(e2.getMessage());
            }
        }

        public final void onError(Ad ad, AdError adError) {
            m.this.D(adError.getErrorCode() + ", " + adError.getErrorMessage());
        }

        public final void onLoggingImpression(Ad ad) {
            m mVar = m.this;
            mVar.L.onAdShow(aj.l.f(ad, ((j.d) mVar).e));
        }
    }

    public final void O(Activity activity, j.n.a aVar) {
        this.K = activity;
        this.L = aVar;
        try {
            this.N = ((j.d) this).j.c;
            AdLog.i("placement_id " + this.N);
            ILil.I1I(activity.getApplicationContext(), new x(this, activity));
            Constant.addFragmentListener(activity, new e(this));
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            D(e2.getMessage());
        }
    }
}
