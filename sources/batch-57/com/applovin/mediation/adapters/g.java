package com.applovin.mediation.adapters;

import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.unity3d.ads.IUnityAdsTokenListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class g implements IUnityAdsTokenListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UnityAdsMediationAdapter f213a;
    public final /* synthetic */ MaxSignalCollectionListener b;

    public /* synthetic */ g(UnityAdsMediationAdapter unityAdsMediationAdapter, MaxSignalCollectionListener maxSignalCollectionListener) {
        this.f213a = unityAdsMediationAdapter;
        this.b = maxSignalCollectionListener;
    }

    public final void onUnityAdsTokenReady(String str) {
        UnityAdsMediationAdapter.a(this.f213a, this.b, str);
    }
}
