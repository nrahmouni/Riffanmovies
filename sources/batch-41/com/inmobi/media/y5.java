package com.inmobi.media;

import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y5 {
    public final Fb a;
    public final Fb b;
    public final Fb c;
    public final Fb d;

    public y5(CrashConfig crashConfig) {
        wh.p.g(crashConfig, "config");
        this.a = new Fb(crashConfig.getCrashConfig().getSamplingPercent());
        this.b = new Fb(crashConfig.getCatchConfig().getSamplingPercent());
        this.c = new Fb(crashConfig.getANRConfig().getWatchdog().getSamplingPercent());
        this.d = new Fb(crashConfig.getANRConfig().getAppExitReason().getSamplingPercent());
    }
}
