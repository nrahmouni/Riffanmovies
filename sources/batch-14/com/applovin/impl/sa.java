package com.applovin.impl;

import com.applovin.sdk.AppLovinPostbackListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class sa implements Runnable {
    public final /* synthetic */ AppLovinPostbackListener a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f184c;

    public /* synthetic */ sa(AppLovinPostbackListener appLovinPostbackListener, String str, int i) {
        this.a = appLovinPostbackListener;
        this.f183b = str;
        this.f184c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2.q(this.a, this.f183b, this.f184c);
    }
}
