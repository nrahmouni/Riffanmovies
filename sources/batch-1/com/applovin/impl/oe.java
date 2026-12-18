package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class oe implements Runnable {
    public final /* synthetic */ w4 a;
    public final /* synthetic */ Thread b;
    public final /* synthetic */ long c;

    public /* synthetic */ oe(w4 w4Var, Thread thread, long j) {
        this.a = w4Var;
        this.b = thread;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w4.a(this.a, this.b, this.c);
    }
}
