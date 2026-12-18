package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class ax implements Runnable {
    public final /* synthetic */ bv a;
    public final /* synthetic */ kp[] b;

    public /* synthetic */ ax(bv bvVar, kp[] kpVarArr) {
        this.a = bvVar;
        this.b = kpVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bv.k(this.a, this.b);
    }
}
