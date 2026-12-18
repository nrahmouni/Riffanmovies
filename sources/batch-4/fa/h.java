package fa;

import android.app.Activity;
import android.util.Log;
import com.mgs.carparking.netbean.AdInfoDetailEntry;
import com.wangxiong.sdk.callBack.RewardVideoAdCallBack;
import com.wangxiong.sdk.view.RewardVideoLoader;
import com.yk.e.object.AdInfo;

/* JADX INFO: compiled from: WxRewardAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h {
    public i a;
    public RewardVideoLoader b;
    public String c = "Wxtest";
    public RewardVideoAdCallBack d = new a();

    /* JADX INFO: compiled from: WxRewardAd.java */
    public class a implements RewardVideoAdCallBack {
        public a() {
        }

        public void onAdClick() {
            Log.i(h.this.c, "激励视频广告被点击");
            i iVar = h.this.a;
            if (iVar != null) {
                iVar.a();
            }
        }

        public void onAdClose() {
            Log.i(h.this.c, "激励视频广告关闭");
            i iVar = h.this.a;
            if (iVar != null) {
                iVar.b();
            }
        }

        public void onAdFail(int i, String str) {
            Log.i(h.this.c, "激励视频广告加载失败:" + str);
            i iVar = h.this.a;
            if (iVar != null) {
                iVar.onError(String.valueOf(i), str);
            }
        }

        public void onAdShow(AdInfo adInfo) {
            Log.i(h.this.c, "激励视频广告展示");
            i iVar = h.this.a;
            if (iVar != null) {
                iVar.onAdShow();
            }
        }

        public void onAdVideoCache() {
            Log.i(h.this.c, "激励视频广告收到数据");
            i iVar = h.this.a;
            if (iVar != null) {
                iVar.c();
            }
        }

        public void onAdVideoComplete() {
            Log.i(h.this.c, "激励视频广告播放完成");
        }

        public void onReward(String str) {
            Log.i(h.this.c, "可以发放奖励了,trans_id = " + str);
        }
    }

    public void a() {
        if (this.d != null) {
            this.d = null;
        }
        if (this.b != null) {
            this.b = null;
        }
        if (this.a != null) {
            this.a = null;
        }
    }

    public void b(i iVar) {
        this.a = iVar;
    }

    public h(Activity activity, AdInfoDetailEntry adInfoDetailEntry) {
        this.b = new RewardVideoLoader(activity, adInfoDetailEntry.getSdk_ad_id(), this.d);
    }
}
