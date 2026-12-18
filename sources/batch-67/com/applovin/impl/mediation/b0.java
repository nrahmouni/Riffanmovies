package com.applovin.impl.mediation;

import android.app.Activity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f48a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ b0(h hVar, Activity activity) {
        this.f48a = hVar;
        this.b = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.r(this.f48a, this.b);
    }
}
