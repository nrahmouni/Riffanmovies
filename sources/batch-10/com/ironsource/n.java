package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n extends cc {
    private final IronSource.AD_UNIT a;
    private final UUID b;
    private final String c;

    public n(IronSource.AD_UNIT ad_unit, UUID uuid, String str) {
        wh.p.g(ad_unit, "adFormat");
        wh.p.g(uuid, "adId");
        wh.p.g(str, "adUnitId");
        this.a = ad_unit;
        this.b = uuid;
        this.c = str;
    }

    public Map<String, Object> a(z1 z1Var) {
        return a(new e1(this.a, this.b, this.c, null, null, null, 56, null));
    }
}
