package com.inmobi.media;

import com.google.android.gms.internal.ads.zzbch$zzq;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class F4 extends T9 {
    public final int p;

    /* JADX WARN: Illegal instructions before constructor call */
    public F4(AdConfig.ViewabilityConfig viewabilityConfig, byte b, f5 f5Var) {
        z4 z4Var = C4.k;
        wh.p.g(z4Var, "visibilityChecker");
        super(z4Var, viewabilityConfig, b, f5Var);
        this.p = zzbch$zzq.zzf;
    }

    public final int c() {
        AdConfig.ViewabilityConfig viewabilityConfig = ((T9) this).n;
        return viewabilityConfig != null ? viewabilityConfig.getWebVisibilityThrottleMillis() : this.p;
    }
}
