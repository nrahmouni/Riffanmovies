package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class de implements Runnable {
    public final /* synthetic */ v1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f42b;

    public /* synthetic */ de(v1 v1Var, String str) {
        this.a = v1Var;
        this.f42b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v1.K(this.a, this.f42b);
    }
}
