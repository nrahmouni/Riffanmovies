package com.unity3d.services.ads;

import com.unity3d.ads.IUnityAdsLoadListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ IUnityAdsLoadListener a;
    public final /* synthetic */ String b;

    public /* synthetic */ c(IUnityAdsLoadListener iUnityAdsLoadListener, String str) {
        this.a = iUnityAdsLoadListener;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnityAdsImplementation.c(this.a, this.b);
    }
}
