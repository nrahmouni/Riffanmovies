package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class t9 implements Runnable {
    public final /* synthetic */ h2 a;
    public final /* synthetic */ int b;

    public /* synthetic */ t9(h2 h2Var, int i) {
        this.a = h2Var;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h2.d(this.a, this.b);
    }
}
