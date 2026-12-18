package com.applovin.impl;

import com.applovin.mediation.MaxError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class rd implements Runnable {
    public final /* synthetic */ t5 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaxError f169b;

    public /* synthetic */ rd(t5 t5Var, MaxError maxError) {
        this.a = t5Var;
        this.f169b = maxError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t5.i(this.a, this.f169b);
    }
}
