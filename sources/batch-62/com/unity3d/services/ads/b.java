package com.unity3d.services.ads;

import com.unity3d.ads.IUnityAdsTokenListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ IUnityAdsTokenListener a;

    public /* synthetic */ b(IUnityAdsTokenListener iUnityAdsTokenListener) {
        this.a = iUnityAdsTokenListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnityAdsImplementation.b(this.a);
    }
}
