package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class df implements Runnable {
    public final /* synthetic */ y3 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f43b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ df(y3 y3Var, float f, boolean z) {
        this.a = y3Var;
        this.f43b = f;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y3.j(this.a, this.f43b, this.c);
    }
}
