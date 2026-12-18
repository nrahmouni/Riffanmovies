package com.applovin.impl.mediation;

import com.applovin.impl.q2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f171a;
    public final /* synthetic */ q2 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ y(h hVar, q2 q2Var, Runnable runnable) {
        this.f171a = hVar;
        this.b = q2Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.v(this.f171a, this.b, this.c);
    }
}
