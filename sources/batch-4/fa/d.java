package fa;

import android.app.Activity;
import android.util.Log;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.wangxiong.sdk.view.FloatViewAdLoader;
import com.yk.e.callBack.MainFloatViewCallback;
import com.yk.e.object.AdInfo;

/* JADX INFO: compiled from: WxFloatViewAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d {
    public Activity a;
    public FloatViewAdLoader b;
    public AdInfoDetailEntry c;
    public MainFloatViewCallback d = new a();

    /* JADX INFO: compiled from: WxFloatViewAd.java */
    public class a implements MainFloatViewCallback {
        public a() {
        }

        public void onAdClick() {
            Log.i("TAG", "floatViewAd广告-onAdClick");
            da.c.c(3, d.this.c.getAd_type(), d.this.c.getAd_source_id(), 18, d.this.c.getAd_id(), 1, 0, 0);
        }

        public void onAdClose() {
            Log.i("TAG", "floatViewAd广告-onAdClose");
        }

        public void onAdFail(int i, String str) {
            da.c.c(1, d.this.c.getAd_type(), d.this.c.getAd_source_id(), 18, d.this.c.getAd_id(), 0, 0, 0);
            da.c.b("adposition:18 Ad_source_id:" + d.this.c.getAd_source_id() + " +s:" + i + " s1:" + str);
        }

        public void onAdHide() {
            Log.i("TAG", "floatViewAd广告-onAdHide");
        }

        public void onAdLoaded() {
            d dVar = d.this;
            if (dVar.d != null) {
                dVar.b.show();
            }
            Log.i("TAG", "floatViewAd广告-缓存成功");
            da.c.c(4, d.this.c.getAd_type(), d.this.c.getAd_source_id(), 18, d.this.c.getAd_id(), 1, 0, 0);
        }

        public void onAdShow(AdInfo adInfo) {
            Log.i("TAG", "floatViewAd广告-onAdShow");
            da.c.c(2, d.this.c.getAd_type(), d.this.c.getAd_source_id(), 18, d.this.c.getAd_id(), 1, 0, 0);
        }
    }

    public void c(AdInfoDetailEntry adInfoDetailEntry) {
        try {
            this.c = adInfoDetailEntry;
            FloatViewAdLoader floatViewAdLoader = this.b;
            if (floatViewAdLoader != null) {
                floatViewAdLoader.destroyFloatView();
            }
            this.b = new FloatViewAdLoader(this.a, adInfoDetailEntry.getSdk_ad_id(), this.d);
            da.c.c(7, adInfoDetailEntry.getAd_type(), adInfoDetailEntry.getAd_source_id(), 18, adInfoDetailEntry.getAd_id(), 0, 0, 0);
            this.b.setExpressSize(pb.b.c(80.0f));
            this.b.setLocationY(0.8f);
            this.b.setLocationX(1.0f);
            this.b.loadAd();
        } catch (Exception unused) {
        }
    }

    public void d() {
        FloatViewAdLoader floatViewAdLoader = this.b;
        if (floatViewAdLoader != null) {
            floatViewAdLoader.destroyFloatView();
            this.d = null;
        }
    }

    public d(Activity activity) {
        this.a = activity;
    }
}
