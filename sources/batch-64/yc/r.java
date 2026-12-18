package yc;

import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: UnityInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class r implements IUnityAdsInitializationListener {
    public final /* synthetic */ w a;

    public r(w wVar) {
        this.a = wVar;
    }

    public final void onInitializationComplete() {
        UnityAds.load(w.O(this.a), w.P(this.a));
    }

    public final void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        this.a.D(str);
    }
}
