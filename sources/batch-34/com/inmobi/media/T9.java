package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class T9 extends yd {
    public final AdConfig.ViewabilityConfig n;
    public final int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T9(sd sdVar, AdConfig.ViewabilityConfig viewabilityConfig, byte b, f5 f5Var) {
        super(sdVar, b, f5Var);
        wh.p.g(sdVar, "visibilityChecker");
        this.n = viewabilityConfig;
        this.o = 100;
    }

    public int c() {
        AdConfig.ViewabilityConfig viewabilityConfig = this.n;
        return viewabilityConfig != null ? viewabilityConfig.getVisibilityThrottleMillis() : this.o;
    }

    public final void d() {
        g();
    }
}
