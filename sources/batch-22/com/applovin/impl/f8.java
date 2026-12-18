package com.applovin.impl;

import android.app.Activity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class f8 implements Runnable {
    public final /* synthetic */ a1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.applovin.impl.adview.a f61b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ String d;

    public /* synthetic */ f8(a1 a1Var, com.applovin.impl.adview.a aVar, Activity activity, String str) {
        this.a = a1Var;
        this.f61b = aVar;
        this.c = activity;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1.b(this.a, this.f61b, this.c, this.d);
    }
}
