package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class j9 implements Runnable {
    public final /* synthetic */ e3 a;

    public /* synthetic */ j9(e3 e3Var) {
        this.a = e3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.notifyDataSetChanged();
    }
}
