package com.unity3d.services.ads.operation.show;

import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ ShowOperationState a;
    public final /* synthetic */ UnityAds.UnityAdsShowError b;
    public final /* synthetic */ String c;

    public /* synthetic */ a(ShowOperationState showOperationState, UnityAds.UnityAdsShowError unityAdsShowError, String str) {
        this.a = showOperationState;
        this.b = unityAdsShowError;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ShowModuleDecoratorTimeout.a(this.a, this.b, this.c);
    }
}
