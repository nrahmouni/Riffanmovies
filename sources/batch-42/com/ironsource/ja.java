package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.p7;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ja<Smash extends p7<?>> extends qw<Smash> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(int i, boolean z, List<? extends Smash> list) {
        super(i, z, list);
        wh.p.g(list, com.ironsource.mediationsdk.d.h);
    }

    public void c(Smash smash) {
        wh.p.g(smash, "smash");
        IronLog.INTERNAL.verbose(smash.g().name() + " - Smash " + smash.k() + " is ready to load");
        smash.a(true);
        c().add(smash);
    }
}
