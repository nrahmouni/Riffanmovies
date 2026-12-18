package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class vc implements Runnable {
    public final /* synthetic */ r1 a;
    public final /* synthetic */ b b;
    public final /* synthetic */ g4 c;

    public /* synthetic */ vc(r1 r1Var, b bVar, g4 g4Var) {
        this.a = r1Var;
        this.b = bVar;
        this.c = g4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r1.g(this.a, this.b, this.c);
    }
}
