package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinSdkInitializationConfiguration;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class m0 implements Runnable {
    public final /* synthetic */ k a;
    public final /* synthetic */ AppLovinSdkInitializationConfiguration b;

    public /* synthetic */ m0(k kVar, AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration) {
        this.a = kVar;
        this.b = appLovinSdkInitializationConfiguration;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k.m(this.a, this.b);
    }
}
