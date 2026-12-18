package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Qb {
    public static final Qb a = new Qb();

    /* JADX WARN: Code duplicated, block: B:10:0x0053 */
    public final synchronized void a() {
        wh.p.f("Qb", "TAG");
        LinkedHashMap linkedHashMap = K2.a;
        I2.a("signals", Kb.b(), null);
        Pb pb = Pb.a;
        boolean zIsSessionEnabled = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getIceConfig().isSessionEnabled();
        pb.getClass();
        Pb.e = zIsSessionEnabled;
        if (!zIsSessionEnabled) {
            Pb.d = null;
        }
        Pb.c();
        String strH = Kb.a.h();
        if (strH != null) {
            Config configA = I2.a("signals", strH, null);
            wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
            if (((SignalsConfig) configA).getIceConfig().isLocationEnabled()) {
                y6.a.d();
            }
        } else {
            y6.a.d();
        }
    }
}
