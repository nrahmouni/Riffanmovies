package fa;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.wangxiong.sdk.callBack.BannerCallBack;
import com.wangxiong.sdk.view.BannerAd;
import com.yk.e.object.AdInfo;

/* JADX INFO: compiled from: WxDetailBannerAD.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c {
    public Activity a;
    public BannerAd b;
    public fa.a c;

    /* JADX INFO: compiled from: WxDetailBannerAD.java */
    public class a implements BannerCallBack {
        public final /* synthetic */ FrameLayout a;

        public a(FrameLayout frameLayout) {
            this.a = frameLayout;
        }

        public void onAdClick() {
            Log.i("TAG", "banner广告-被点击");
            fa.a aVar = c.this.c;
            if (aVar != null) {
                aVar.a();
            }
        }

        public void onAdClose() {
            Log.i("TAG", "banner广告-关闭");
            fa.a aVar = c.this.c;
            if (aVar != null) {
                aVar.b();
            }
        }

        public void onAdFail(int i, String str) {
            Log.i("TAG", "banner广告-error = " + str);
            fa.a aVar = c.this.c;
            if (aVar != null) {
                aVar.onError(String.valueOf(i), str);
            }
        }

        public void onAdLoaded(View view) {
            Log.i("TAG", "banner广告-缓存成功");
            FrameLayout frameLayout = this.a;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
                this.a.addView(view);
            }
            fa.a aVar = c.this.c;
            if (aVar != null) {
                aVar.onSuccess();
            }
        }

        public void onAdShow(AdInfo adInfo) {
            Log.i("TAG", "banner广告-展示");
            fa.a aVar = c.this.c;
            if (aVar != null) {
                aVar.onAdShow();
            }
        }
    }

    public void a(FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry) {
        try {
            BannerAd bannerAd = new BannerAd(this.a, adInfoDetailEntry.getSdk_ad_id(), new a(frameLayout));
            this.b = bannerAd;
            bannerAd.loadAd();
        } catch (Exception unused) {
        }
    }

    public void b() {
        if (this.b != null) {
            this.b = null;
        }
        if (this.c != null) {
            this.c = null;
        }
    }

    public void c(fa.a aVar) {
        this.c = aVar;
    }

    public c(Activity activity) {
        this.a = activity;
    }
}
