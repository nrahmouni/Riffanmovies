package com.applovin.impl.mediation;

import android.app.Activity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f172a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ z(h hVar, Activity activity) {
        this.f172a = hVar;
        this.b = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.n(this.f172a, this.b);
    }
}
