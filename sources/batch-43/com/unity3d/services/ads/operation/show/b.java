package com.unity3d.services.ads.operation.show;

import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ ShowOperationState a;
    public final /* synthetic */ UnityAds.UnityAdsShowCompletionState b;

    public /* synthetic */ b(ShowOperationState showOperationState, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
        this.a = showOperationState;
        this.b = unityAdsShowCompletionState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ShowOperationState.a(this.a, this.b);
    }
}
