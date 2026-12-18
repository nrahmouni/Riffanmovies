package com.applovin.impl;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class v9 implements Runnable {
    public final /* synthetic */ h2 a;
    public final /* synthetic */ Context b;

    public /* synthetic */ v9(h2 h2Var, Context context) {
        this.a = h2Var;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h2.c(this.a, this.b);
    }
}
