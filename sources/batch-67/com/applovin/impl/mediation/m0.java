package com.applovin.impl.mediation;

import com.applovin.mediation.MaxError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h.b f58a;
    public final /* synthetic */ MaxError b;

    public /* synthetic */ m0(h.b bVar, MaxError maxError) {
        this.f58a = bVar;
        this.b = maxError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.b.d(this.f58a, this.b);
    }
}
