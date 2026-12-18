package yc;

import android.app.Activity;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.yk.e.ILil;
import com.yk.e.callBack.MainInterstitialAdCallBack;

/* JADX INFO: compiled from: UnityInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class w extends u {
    public Activity B;
    public MainInterstitialAdCallBack C;
    public String D = "";
    public String E = "";
    public a F = new a();
    public b G = new b();

    /* JADX INFO: compiled from: UnityInterstitial.java */
    public class a implements IUnityAdsLoadListener {
        public a() {
        }

        public final void onUnityAdsAdLoaded(String str) {
            w.this.C.onAdLoaded();
        }

        public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
            w.this.B(" with error: [" + unityAdsLoadError + "] " + str2);
        }
    }

    /* JADX INFO: compiled from: UnityInterstitial.java */
    public class b implements IUnityAdsShowListener {
        public b() {
        }

        public final void onUnityAdsShowClick(String str) {
            w.this.C.onAdClick();
        }

        public final void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
            w.this.C.onAdClose();
        }

        public final void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
            w.this.B(" with error: [" + unityAdsShowError + "] " + str2);
        }

        public final void onUnityAdsShowStart(String str) {
            w wVar = w.this;
            wVar.C.onAdShow(aj.l.f(null, ((j.d) wVar).e));
        }
    }

    public final void L(Activity activity, j.p.a aVar) {
        this.B = activity;
        this.C = aVar;
        i.e eVar = ((j.d) this).j;
        this.D = eVar.a;
        this.E = eVar.c;
        ILil.IL1Iii(activity.getApplicationContext(), this.D, new r(this));
    }

    public final void N() {
        UnityAds.show(this.B, this.E, new UnityAdsShowOptions(), this.G);
    }
}
