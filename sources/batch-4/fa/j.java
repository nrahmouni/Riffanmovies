package fa;

import ak.q;
import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.wangxiong.sdk.callBack.NativeAdCallBack;
import com.wangxiong.sdk.view.NativeLoader;
import com.yk.e.object.AdInfo;

/* JADX INFO: compiled from: WxWorldNativeAD.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j {
    public FrameLayout a;
    public Activity b;
    public NativeLoader c;

    /* JADX INFO: compiled from: WxWorldNativeAD.java */
    public class a implements NativeAdCallBack {
        public final /* synthetic */ String a;
        public final /* synthetic */ AdInfoDetailEntry b;
        public final /* synthetic */ int c;
        public final /* synthetic */ FrameLayout d;

        public a(String str, AdInfoDetailEntry adInfoDetailEntry, int i, FrameLayout frameLayout) {
            this.a = str;
            this.b = adInfoDetailEntry;
            this.c = i;
            this.d = frameLayout;
        }

        public void onAdClick() {
            Log.i(this.a, "信息流广告-被点击");
            da.c.c(3, this.b.getAd_type(), this.b.getAd_source_id(), this.c, this.b.getAd_id(), 1, 0, 0);
        }

        public void onAdClose() {
            Log.i(this.a, "信息流广告-被关闭");
        }

        public void onAdFail(int i, String str) {
            Log.i(this.a, "信息流广告-error = " + str);
            da.c.c(1, this.b.getAd_type(), this.b.getAd_source_id(), this.c, this.b.getAd_id(), 0, 0, 0);
            da.c.b("adposition:" + this.c + " Ad_source_id:" + this.b.getAd_source_id() + " +s:" + i + " s1:" + str);
        }

        public void onAdLoaded(View view) {
            Log.i(this.a, "信息流广告-收到数据");
            FrameLayout frameLayout = this.d;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            this.d.addView(view);
            da.c.c(4, this.b.getAd_type(), this.b.getAd_source_id(), this.c, this.b.getAd_id(), 1, 0, 0);
        }

        public void onAdShow(AdInfo adInfo) {
            Log.i(this.a, "信息流广告-展示");
            da.c.c(2, this.b.getAd_type(), this.b.getAd_source_id(), this.c, this.b.getAd_id(), 1, 0, 0);
        }

        public void onAdVideoComplete() {
            Log.i(this.a, "信息流广告-视频播放完成");
        }

        public void onAdVideoStart() {
            Log.i(this.a, "信息流广告-视频开始播放");
        }
    }

    public void a(FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry, int i) {
        try {
            this.a = frameLayout;
            int iA = q.getResources().getDisplayMetrics().widthPixels - ak.c.a(24.0f);
            NativeLoader nativeLoader = new NativeLoader(this.b, adInfoDetailEntry.getSdk_ad_id(), new a("test", adInfoDetailEntry, i, frameLayout));
            this.c = nativeLoader;
            nativeLoader.setExpressWH(iA, 0);
            da.c.c(7, adInfoDetailEntry.getAd_type(), adInfoDetailEntry.getAd_source_id(), i, adInfoDetailEntry.getAd_id(), 0, 0, 0);
            this.c.loadAd();
        } catch (Exception unused) {
        }
    }

    public j(Activity activity) {
        this.b = activity;
    }
}
