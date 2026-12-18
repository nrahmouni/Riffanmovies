package com.unity3d.services.core.properties;

import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ IUnityAdsInitializationListener a;
    public final /* synthetic */ UnityAds.UnityAdsInitializationError b;
    public final /* synthetic */ String c;

    public /* synthetic */ b(IUnityAdsInitializationListener iUnityAdsInitializationListener, UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        this.a = iUnityAdsInitializationListener;
        this.b = unityAdsInitializationError;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SdkProperties.a(this.a, this.b, this.c);
    }
}
