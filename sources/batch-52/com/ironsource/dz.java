package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class dz implements Runnable {
    public final /* synthetic */ hj a;
    public final /* synthetic */ vj b;

    public /* synthetic */ dz(hj hjVar, vj vjVar) {
        this.a = hjVar;
        this.b = vjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hj.c(this.a, this.b);
    }
}
