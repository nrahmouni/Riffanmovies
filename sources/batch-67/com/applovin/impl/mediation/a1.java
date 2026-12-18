package com.applovin.impl.mediation;

import android.os.Bundle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class a1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h.b f47a;
    public final /* synthetic */ Bundle b;

    public /* synthetic */ a1(h.b bVar, Bundle bundle) {
        this.f47a = bVar;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.b.f(this.f47a, this.b);
    }
}
