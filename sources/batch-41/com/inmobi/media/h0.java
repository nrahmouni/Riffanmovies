package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h0 implements X9 {
    public final /* synthetic */ n0 a;
    public final /* synthetic */ boolean b;

    public h0(n0 n0Var, boolean z) {
        this.a = n0Var;
        this.b = z;
    }

    public final void a(Object obj) {
        ((Boolean) obj).getClass();
        this.a.a("result pushed to queue");
        if (this.b) {
            n0 n0Var = this.a;
            n0Var.a("session end - cleanup");
            n0Var.g = null;
            n0Var.f.clear();
            n0Var.c.set(false);
            n0Var.d.set(false);
        }
    }

    public final void onError(Exception exc) {
        this.a.a(exc, "error in pushing to queue");
    }
}
