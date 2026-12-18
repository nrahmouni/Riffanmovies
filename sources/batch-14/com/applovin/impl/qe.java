package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class qe implements Runnable {
    public final /* synthetic */ y0 a;

    public /* synthetic */ qe(y0 y0Var) {
        this.a = y0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.notifyDataSetChanged();
    }
}
