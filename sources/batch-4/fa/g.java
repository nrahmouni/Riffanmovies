package fa;

import android.app.Activity;
import android.util.Log;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.wangxiong.sdk.callBack.InterstitialAdCallBack;
import com.wangxiong.sdk.view.InterstitialAdLoader;
import com.yk.e.object.AdInfo;

/* JADX INFO: compiled from: WxPauseInterstitialAD.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g {
    public Activity a;
    public InterstitialAdLoader b;

    /* JADX INFO: compiled from: WxPauseInterstitialAD.java */
    public class a implements InterstitialAdCallBack {
        public final /* synthetic */ AdInfoDetailEntry a;
        public final /* synthetic */ int b;

        public void onAdVideoComplete() {
        }

        public void onAdVideoStart() {
        }

        public a(AdInfoDetailEntry adInfoDetailEntry, int i) {
            this.a = adInfoDetailEntry;
            this.b = i;
        }

        public void onAdClick() {
            Log.i("TAG", "banner广告-被点击");
            da.c.c(3, this.a.getAd_type(), this.a.getAd_source_id(), this.b, this.a.getAd_id(), 1, 0, 0);
        }

        public void onAdClose() {
            Log.i("TAG", "banner广告-关闭");
        }

        public void onAdFail(int i, String str) {
            Log.i("TAG", "banner广告-error = " + str);
            da.c.c(1, this.a.getAd_type(), this.a.getAd_source_id(), this.b, this.a.getAd_id(), 0, 0, 0);
            da.c.b("adposition:" + this.b + " Ad_source_id:" + this.a.getAd_source_id() + " +s:" + i + " s1:" + str);
        }

        public void onAdLoaded() {
            Log.i("TAG", "banner广告-缓存成功");
            if (g.this.b != null) {
                g.this.b.showAd();
            }
            da.c.c(4, this.a.getAd_type(), this.a.getAd_source_id(), this.b, this.a.getAd_id(), 1, 0, 0);
        }

        public void onAdShow(AdInfo adInfo) {
            Log.i("TAG", "banner广告-展示");
            da.c.c(2, this.a.getAd_type(), this.a.getAd_source_id(), this.b, this.a.getAd_id(), 1, 0, 0);
        }
    }

    public void b(AdInfoDetailEntry adInfoDetailEntry, int i) {
        try {
            InterstitialAdLoader interstitialAdLoader = new InterstitialAdLoader(this.a, adInfoDetailEntry.getSdk_ad_id(), new a(adInfoDetailEntry, i));
            this.b = interstitialAdLoader;
            interstitialAdLoader.loadAd();
            da.c.c(7, adInfoDetailEntry.getAd_type(), adInfoDetailEntry.getAd_source_id(), i, adInfoDetailEntry.getAd_id(), 0, 0, 0);
        } catch (Exception unused) {
        }
    }

    public void c() {
        if (this.b != null) {
            this.b = null;
        }
    }

    public g(Activity activity) {
        this.a = activity;
    }
}
