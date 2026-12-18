package com.applovin.impl;

import androidx.browser.customtabs.CustomTabsSession;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class g8 implements Runnable {
    public final /* synthetic */ a1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f65b;
    public final /* synthetic */ CustomTabsSession c;

    public /* synthetic */ g8(a1 a1Var, List list, CustomTabsSession customTabsSession) {
        this.a = a1Var;
        this.f65b = list;
        this.c = customTabsSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1.a(this.a, this.f65b, this.c);
    }
}
