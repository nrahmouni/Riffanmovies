package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class re implements Runnable {
    public final /* synthetic */ y3 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f170b;

    public /* synthetic */ re(y3 y3Var, boolean z) {
        this.a = y3Var;
        this.f170b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y3.l(this.a, this.f170b);
    }
}
