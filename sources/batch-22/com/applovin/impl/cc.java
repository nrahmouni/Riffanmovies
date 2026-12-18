package com.applovin.impl;

import android.app.Activity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class cc implements Runnable {
    public final /* synthetic */ p0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f34b;

    public /* synthetic */ cc(p0 p0Var, Activity activity) {
        this.a = p0Var;
        this.f34b = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p0.f(this.a, this.f34b);
    }
}
