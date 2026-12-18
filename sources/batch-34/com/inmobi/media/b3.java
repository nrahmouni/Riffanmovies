package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b3 implements J2 {
    public final void a(Config config) {
        wh.p.g(config, "config");
        synchronized (this) {
            c3 c3Var = c3.a;
            wh.p.f("c3", "<get-TAG>(...)");
            SignalsConfig signalsConfig = (SignalsConfig) config;
            c3.d = signalsConfig;
            c3.f = a4.a(signalsConfig != null ? signalsConfig.getAK() : null);
            c3Var.b();
            ih.s sVar = ih.s.a;
        }
    }
}
