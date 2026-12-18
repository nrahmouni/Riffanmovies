package com.applovin.impl;

import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class tf implements Runnable {
    public final /* synthetic */ z1 a;
    public final /* synthetic */ y1 b;
    public final /* synthetic */ List c;

    public /* synthetic */ tf(z1 z1Var, y1 y1Var, List list) {
        this.a = z1Var;
        this.b = y1Var;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z1.a(this.a, this.b, this.c);
    }
}
