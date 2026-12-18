package com.applovin.impl;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class sd implements Runnable {
    public final /* synthetic */ t7 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeakReference f187b;

    public /* synthetic */ sd(t7 t7Var, WeakReference weakReference) {
        this.a = t7Var;
        this.f187b = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t7.b(this.a, this.f187b);
    }
}
