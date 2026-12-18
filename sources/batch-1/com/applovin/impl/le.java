package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class le implements Runnable {
    public final /* synthetic */ com.applovin.impl.adview.l a;
    public final /* synthetic */ long b;

    public /* synthetic */ le(com.applovin.impl.adview.l lVar, long j) {
        this.a = lVar;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w1.c(this.a, this.b);
    }
}
