package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.IronSourceNetwork;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class rn implements qn {
    @Override // com.ironsource.qn
    public void a(vj vjVar) {
        wh.p.g(vjVar, "adInstance");
        try {
            IronSourceNetwork.destroyAd(vjVar);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.ADAPTER_API.verbose("destroy ad with identifier: " + vjVar.e() + " failed. error: " + e.getMessage());
        }
    }
}
