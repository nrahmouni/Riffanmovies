package fa;

import android.app.Activity;
import android.util.Log;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.wangxiong.sdk.callBack.InterstitialAdCallBack;
import com.wangxiong.sdk.view.InterstitialAdLoader;
import com.yk.e.object.AdInfo;

/* JADX INFO: compiled from: WxInterstitialAD.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f {
    public Activity a;
    public InterstitialAdLoader b;

    /* JADX INFO: compiled from: WxInterstitialAD.java */
    public class a implements InterstitialAdCallBack {
        public final /* synthetic */ AdInfoDetailEntry a;

        public a(AdInfoDetailEntry adInfoDetailEntry) {
            this.a = adInfoDetailEntry;
        }

        public void onAdClick() {
            Log.i("TAG", "插屏广告-被点击");
            da.c.c(3, this.a.getAd_type(), this.a.getAd_source_id(), 9, this.a.getAd_id(), 1, 0, 0);
        }

        public void onAdClose() {
            Log.i("TAG", "插屏广告-关闭");
        }

        public void onAdFail(int i, String str) {
            Log.i("TAG", "插屏广告-error = " + str);
            da.c.c(1, this.a.getAd_type(), this.a.getAd_source_id(), 9, this.a.getAd_id(), 0, 0, 0);
            da.c.b("adposition:9 Ad_source_id:" + this.a.getAd_source_id() + " +s:" + i + " s1:" + str);
        }

        public void onAdLoaded() {
            Log.i("TAG", "插屏广告-缓存完成");
            if (f.this.a != null) {
                f.this.b.showAd();
                da.c.c(4, this.a.getAd_type(), this.a.getAd_source_id(), 9, this.a.getAd_id(), 1, 0, 0);
            }
        }

        public void onAdShow(AdInfo adInfo) {
            Log.i("TAG", "插屏广告-展示");
            da.c.c(2, this.a.getAd_type(), this.a.getAd_source_id(), 9, this.a.getAd_id(), 1, 0, 0);
        }

        public void onAdVideoComplete() {
            Log.i("TAG", "插屏广告-视频播放完成");
        }

        public void onAdVideoStart() {
            Log.i("TAG", "插屏广告-视频开始播放");
        }
    }

    public void b(AdInfoDetailEntry adInfoDetailEntry) {
        try {
            InterstitialAdLoader interstitialAdLoader = new InterstitialAdLoader(this.a, adInfoDetailEntry.getSdk_ad_id(), new a(adInfoDetailEntry));
            this.b = interstitialAdLoader;
            interstitialAdLoader.loadAd();
            da.c.c(7, adInfoDetailEntry.getAd_type(), adInfoDetailEntry.getAd_source_id(), 9, adInfoDetailEntry.getAd_id(), 0, 0, 0);
            this.b.setVideoHasVoice(false);
        } catch (Exception unused) {
        }
    }

    public f(Activity activity) {
        this.a = activity;
    }
}
