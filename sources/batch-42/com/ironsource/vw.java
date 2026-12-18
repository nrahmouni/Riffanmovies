package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class vw implements Runnable {
    public final /* synthetic */ av a;
    public final /* synthetic */ kp[] b;

    public /* synthetic */ vw(av avVar, kp[] kpVarArr) {
        this.a = avVar;
        this.b = kpVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        av.k(this.a, this.b);
    }
}
