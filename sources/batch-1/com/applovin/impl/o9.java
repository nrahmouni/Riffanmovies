package com.applovin.impl;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class o9 implements Runnable {
    public final /* synthetic */ g4 a;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ g4.b c;

    public /* synthetic */ o9(g4 g4Var, Executor executor, g4.b bVar) {
        this.a = g4Var;
        this.b = executor;
        this.c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g4.a(this.a, this.b, this.c);
    }
}
