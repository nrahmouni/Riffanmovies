package com.applovin.impl;

import androidx.browser.customtabs.CustomTabsSession;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class e8 implements Runnable {
    public final /* synthetic */ a1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.applovin.impl.sdk.ad.b f51b;
    public final /* synthetic */ CustomTabsSession c;

    public /* synthetic */ e8(a1 a1Var, com.applovin.impl.sdk.ad.b bVar, CustomTabsSession customTabsSession) {
        this.a = a1Var;
        this.f51b = bVar;
        this.c = customTabsSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1.c(this.a, this.f51b, this.c);
    }
}
