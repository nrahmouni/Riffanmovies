package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class wc implements Runnable {
    public final /* synthetic */ r1 a;
    public final /* synthetic */ String b;

    public /* synthetic */ wc(r1 r1Var, String str) {
        this.a = r1Var;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r1.k(this.a, this.b);
    }
}
