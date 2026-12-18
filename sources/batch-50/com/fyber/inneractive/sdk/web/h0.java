package com.fyber.inneractive.sdk.web;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h0 implements Runnable {
    public final /* synthetic */ j0 a;

    public h0(j0 j0Var) {
        this.a = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.inneractive.sdk.measurement.tracker.f fVar;
        j0 j0Var = this.a;
        if (j0Var.H == null || (fVar = j0Var.I) == null) {
            return;
        }
        fVar.c();
    }
}
