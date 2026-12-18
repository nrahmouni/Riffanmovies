package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x9 {
    public final Q0 a;

    public x9(Q0 q0) {
        wh.p.g(q0, "adUnit");
        this.a = q0;
    }

    public final byte[] a() {
        S sH0 = this.a.h0();
        HashMap mapJ = kotlin.collections.a.j(new Pair[]{ih.i.a("h-user-agent", Kb.k())});
        if (mapJ != null) {
            HashMap map = sH0.k;
            if (map != null) {
                map.putAll(mapJ);
            }
        } else {
            sH0.getClass();
        }
        sH0.f();
        LinkedHashMap linkedHashMap = K2.a;
        Config configA = I2.a("root", Kb.b(), null);
        RootConfig rootConfig = configA instanceof RootConfig ? (RootConfig) configA : null;
        if (rootConfig != null && rootConfig.isMonetizationDisabled()) {
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED), (short) 2012);
        }
        if (!sH0.d) {
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), (short) 2141);
        }
        byte[] bytes = sH0.c().getBytes(fi.c.b);
        wh.p.f(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }
}
