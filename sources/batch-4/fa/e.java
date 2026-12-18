package fa;

import ak.q;
import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.wangxiong.sdk.callBack.BannerCallBack;
import com.wangxiong.sdk.view.BannerAd;
import com.yk.e.object.AdInfo;

/* JADX INFO: compiled from: WxHome3BannerAD.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {
    public Activity a;
    public BannerAd b;

    /* JADX INFO: compiled from: WxHome3BannerAD.java */
    public class a implements BannerCallBack {
        public final /* synthetic */ FrameLayout a;
        public final /* synthetic */ AdInfoDetailEntry b;
        public final /* synthetic */ int c;

        public a(FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry, int i) {
            this.a = frameLayout;
            this.b = adInfoDetailEntry;
            this.c = i;
        }

        public void onAdClick() {
            Log.i("TAG", "banner广告-被点击");
            da.c.c(3, this.b.getAd_type(), this.b.getAd_source_id(), this.c, this.b.getAd_id(), 1, 0, 0);
        }

        public void onAdClose() {
            Log.i("TAG", "banner广告-关闭");
            FrameLayout frameLayout = this.a;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
        }

        public void onAdFail(int i, String str) {
            Log.i("TAG", "banner广告-error = " + str);
            da.c.c(1, this.b.getAd_type(), this.b.getAd_source_id(), this.c, this.b.getAd_id(), 0, 0, 0);
            da.c.b("adposition:" + this.c + " Ad_source_id:" + this.b.getAd_source_id() + " +s:" + i + " s1:" + str);
        }

        public void onAdLoaded(View view) {
            Log.i("TAG", "banner广告-缓存成功");
            this.a.removeAllViews();
            this.a.addView(view);
            da.c.c(4, this.b.getAd_type(), this.b.getAd_source_id(), this.c, this.b.getAd_id(), 1, 0, 0);
        }

        public void onAdShow(AdInfo adInfo) {
            Log.i("TAG", "banner广告-展示");
            da.c.c(2, this.b.getAd_type(), this.b.getAd_source_id(), this.c, this.b.getAd_id(), 1, 0, 0);
        }
    }

    public void a(FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry, int i) {
        try {
            this.b = new BannerAd(this.a, adInfoDetailEntry.getSdk_ad_id(), new a(frameLayout, adInfoDetailEntry, i));
            this.b.setExpressWH(q.getResources().getDisplayMetrics().widthPixels - ak.c.a(25.0f), 0);
            this.b.loadAd();
            da.c.c(7, adInfoDetailEntry.getAd_type(), adInfoDetailEntry.getAd_source_id(), i, adInfoDetailEntry.getAd_id(), 0, 0, 0);
        } catch (Exception unused) {
        }
    }

    public e(Activity activity) {
        this.a = activity;
    }
}
