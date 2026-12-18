package ea;

import android.app.Activity;
import android.util.Log;
import com.kc.openset.ad.listener.OSETRewardListener;
import com.kc.openset.ad.reward.OSETRewardVideo;

/* JADX INFO: compiled from: OSETRewardedManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c {
    public String a;
    public final Activity b;
    public ea.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OSETRewardListener f98d = new a();

    /* JADX INFO: compiled from: OSETRewardedManager.java */
    public class a implements OSETRewardListener {
        public void onReward(String str, double d2) {
        }

        public void onVideoEnd(String str) {
        }

        public void onVideoStart() {
        }

        public a() {
        }

        public void onClick() {
            ea.a aVar = c.this.c;
            if (aVar != null) {
                aVar.a();
            }
        }

        public void onClose(String str) {
            ea.a aVar = c.this.c;
            if (aVar != null) {
                aVar.b();
            }
        }

        public void onError(String str, String str2) {
            Log.e("adset", "onError()" + str + str2);
            ea.a aVar = c.this.c;
            if (aVar != null) {
                aVar.onError(str, str2);
            }
        }

        public void onServiceResponse(int i) {
            Log.e("adset", "onLoad()");
            ea.a aVar = c.this.c;
            if (aVar != null) {
                aVar.c();
            }
        }

        public void onShow(String str) {
            ea.a aVar = c.this.c;
            if (aVar != null) {
                aVar.onAdShow();
            }
        }
    }

    public void a() {
        if (this.c != null) {
            this.c = null;
        }
    }

    public void b(ea.a aVar) {
        this.c = aVar;
    }

    public c(Activity activity, String str) {
        Log.e("ExampleRewardedManager", str);
        this.b = activity;
        this.a = str;
    }

    public void c() {
        ((OSETRewardVideo) OSETRewardVideo.getInstance().setPosId(this.a)).showAd(this.b, this.f98d);
    }
}
