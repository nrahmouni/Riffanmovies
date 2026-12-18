package c;

import android.app.Activity;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.yk.e.ILil;
import com.yk.e.callBack.MainRewardVideoAdCallBack;

/* JADX INFO: compiled from: UnityRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class p extends s {
    public Activity A;
    public MainRewardVideoAdCallBack B;
    public String C = "";
    public String D = "";
    public a E = new a();
    public b F = new b();

    /* JADX INFO: compiled from: UnityRewardVideo.java */
    public class a implements IUnityAdsLoadListener {
        public a() {
        }

        public final void onUnityAdsAdLoaded(String str) {
            p.this.B.onAdVideoCache();
        }

        public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
            p.this.B(" with error: [" + unityAdsLoadError + "] " + str2);
        }
    }

    /* JADX INFO: compiled from: UnityRewardVideo.java */
    public class b implements IUnityAdsShowListener {
        public b() {
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public final void onUnityAdsShowClick(String str) {
            p.this.B.onAdClick();
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public final void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
            unityAdsShowCompletionState.equals(UnityAds.UnityAdsShowCompletionState.COMPLETED);
            p.this.B.onReward("");
            p.this.B.onAdVideoComplete();
            p.this.B.onAdClose();
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public final void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
            p.this.B(" with error: [" + unityAdsShowError + "] " + str2);
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public final void onUnityAdsShowStart(String str) {
            p pVar = p.this;
            pVar.B.onAdShow(aj.l.f(null, ((j.d) pVar).e));
        }
    }

    @Override // c.s
    public final void L(Activity activity, int i, j.e.a aVar) {
        this.A = activity;
        this.B = aVar;
        i.e eVar = ((j.d) this).j;
        this.C = eVar.a;
        this.D = eVar.c;
        ILil.IL1Iii(activity.getApplicationContext(), this.C, new c0(this));
    }

    @Override // c.s
    public final void M() {
        UnityAds.show(this.A, this.D, new UnityAdsShowOptions(), this.F);
    }
}
