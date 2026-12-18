package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ng implements l4 {
    @Override // com.ironsource.l4
    public void a(qk qkVar) {
        wh.p.g(qkVar, "observer");
        IronLog.INTERNAL.verbose("Adding lifecycle event observer");
        com.ironsource.lifecycle.b.d().a(qkVar);
    }

    @Override // com.ironsource.l4
    public void b(qk qkVar) {
        wh.p.g(qkVar, "observer");
        IronLog.INTERNAL.verbose("Removing lifecycle event observer");
        com.ironsource.lifecycle.b.d().b(qkVar);
    }
}
