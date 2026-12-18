package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.util.d0;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0025x implements r {
    public final /* synthetic */ IAConfigManager a;

    public C0025x(IAConfigManager iAConfigManager) {
        this.a = iAConfigManager;
    }

    @Override // com.fyber.inneractive.sdk.config.r
    public final void onGlobalConfigChanged(C0020s c0020s, C0017o c0017o) {
        if (c0017o.a("dv_enabled_v3", 0, 0) == 1) {
            this.a.G.a();
        }
        com.fyber.inneractive.sdk.network.f fVar = this.a.I;
        fVar.getClass();
        int iA = IAConfigManager.O.u.b.a("send_events_batch_interval", 30, -1);
        int i = iA >= 0 ? iA : 30;
        String property = System.getProperty("fyber.marketplace.use_batch_interval");
        int i2 = (property == null || Boolean.getBoolean(property)) ? i : 0;
        fVar.f = true;
        fVar.e = i2;
        d0 d0Var = fVar.d;
        if (d0Var != null && d0Var.hasMessages(12312329)) {
            fVar.d.removeMessages(12312329);
        }
        long j = fVar.e * 1000;
        d0 d0Var2 = fVar.d;
        if (d0Var2 != null) {
            d0Var2.post(new com.fyber.inneractive.sdk.network.c(fVar, 12312329, j));
        }
    }
}
