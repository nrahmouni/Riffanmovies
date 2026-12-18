package d3;

import com.google.ads.mediation.unity.UnityMediationAdapter;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import com.unity3d.ads.IUnityAdsTokenListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class g implements IUnityAdsTokenListener {
    public final /* synthetic */ SignalCallbacks a;

    public /* synthetic */ g(SignalCallbacks signalCallbacks) {
        this.a = signalCallbacks;
    }

    public final void onUnityAdsTokenReady(String str) {
        UnityMediationAdapter.a(this.a, str);
    }
}
