package com.applovin.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c5 extends w4 {
    private final a g;

    public interface a {
        void a(u.a aVar);
    }

    public c5(com.applovin.impl.sdk.k kVar, a aVar) {
        super("TaskCollectAdvertisingId", kVar, true);
        this.g = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.g.a(((w4) this).a.B().f());
    }
}
