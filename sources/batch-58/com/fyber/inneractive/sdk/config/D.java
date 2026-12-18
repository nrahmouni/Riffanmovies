package com.fyber.inneractive.sdk.config;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class D implements Runnable {
    public final /* synthetic */ IAConfigManager a;

    public D(IAConfigManager iAConfigManager) {
        this.a = iAConfigManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IAConfigManager iAConfigManager = this.a;
        if (iAConfigManager.p == null) {
            iAConfigManager.p = AbstractC0012j.a(iAConfigManager.f);
        }
        com.fyber.inneractive.sdk.util.r.b.post(new C(this));
    }
}
