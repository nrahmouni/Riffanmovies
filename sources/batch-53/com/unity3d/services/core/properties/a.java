package com.unity3d.services.core.properties;

import com.unity3d.ads.IUnityAdsInitializationListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ IUnityAdsInitializationListener a;

    public /* synthetic */ a(IUnityAdsInitializationListener iUnityAdsInitializationListener) {
        this.a = iUnityAdsInitializationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onInitializationComplete();
    }
}
