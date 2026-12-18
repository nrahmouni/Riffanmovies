package k;

import android.app.Activity;
import android.view.ViewGroup;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.yk.e.ILil;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: UnitySplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g0 extends t {
    public Activity B;
    public MainSplashAdCallBack C;
    public String D = kf.b.ANONYMOUS_REGION_ID;
    public String E = kf.b.ANONYMOUS_REGION_ID;
    public a F = new a();
    public b G = new b();

    /* JADX INFO: compiled from: UnitySplash.java */
    public class a implements IUnityAdsLoadListener {
        public a() {
        }

        public final void onUnityAdsAdLoaded(String str) {
            g0.this.C.onAdLoaded();
        }

        public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
            g0.this.B(" with error: [" + unityAdsLoadError + "] " + str2);
        }
    }

    /* JADX INFO: compiled from: UnitySplash.java */
    public class b implements IUnityAdsShowListener {
        public b() {
        }

        public final void onUnityAdsShowClick(String str) {
            g0.this.C.onAdClick();
        }

        public final void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
            g0.this.C.onAdComplete();
            g0.this.C.onAdClose();
        }

        public final void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
            g0.this.B(" with error: [" + unityAdsShowError + "] " + str2);
        }

        public final void onUnityAdsShowStart(String str) {
            g0 g0Var = g0.this;
            g0Var.C.onAdShow(aj.l.f(null, ((j.d) g0Var).e));
        }
    }

    public final void L(Activity activity, ViewGroup viewGroup, j.h.a aVar) {
        this.B = activity;
        this.C = aVar;
        i.e eVar = ((j.d) this).j;
        this.D = eVar.a;
        this.E = eVar.c;
        ILil.IL1Iii(activity.getApplicationContext(), this.D, new h0(this));
    }

    public final void N() {
        try {
            Activity activity = this.B;
            if (activity == null || activity.isFinishing()) {
                B("SplashAD activity is finish!");
            } else {
                UnityAds.show(this.B, this.E, new UnityAdsShowOptions(), this.G);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
