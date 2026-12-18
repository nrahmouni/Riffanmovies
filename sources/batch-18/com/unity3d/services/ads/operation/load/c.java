package com.unity3d.services.ads.operation.load;

import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ LoadOperationState a;
    public final /* synthetic */ UnityAds.UnityAdsLoadError b;
    public final /* synthetic */ String c;

    public /* synthetic */ c(LoadOperationState loadOperationState, UnityAds.UnityAdsLoadError unityAdsLoadError, String str) {
        this.a = loadOperationState;
        this.b = unityAdsLoadError;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LoadOperationState.b(this.a, this.b, this.c);
    }
}
