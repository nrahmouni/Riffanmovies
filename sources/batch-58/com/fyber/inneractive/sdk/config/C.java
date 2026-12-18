package com.fyber.inneractive.sdk.config;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C implements Runnable {
    public final /* synthetic */ D a;

    public C(D d) {
        this.a = d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IAConfigManager.O.s.b(this.a.a.B);
    }
}
