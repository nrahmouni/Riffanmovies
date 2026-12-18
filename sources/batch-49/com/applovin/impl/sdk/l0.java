package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class l0 implements Runnable {
    public final /* synthetic */ k a;
    public final /* synthetic */ AppLovinSdk.SdkInitializationListener b;

    public /* synthetic */ l0(k kVar, AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        this.a = kVar;
        this.b = sdkInitializationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k.k(this.a, this.b);
    }
}
