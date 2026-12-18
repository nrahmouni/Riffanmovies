package c;

import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: UnityRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c0 implements IUnityAdsInitializationListener {
    public final /* synthetic */ p a;

    public c0(p pVar) {
        this.a = pVar;
    }

    public final void onInitializationComplete() {
        UnityAds.load(this.a.D, this.a.E);
    }

    public final void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        this.a.D(str);
    }
}
