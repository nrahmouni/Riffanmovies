package com.fyber.inneractive.sdk.player;

import android.app.Application;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.U;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.S;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b {
    public final S a;
    public n b;

    public final a a() {
        U u;
        UnitDisplayType unitDisplayType;
        if (this.b == null) {
            Application application = com.fyber.inneractive.sdk.util.o.a;
            S s = this.a;
            com.fyber.inneractive.sdk.response.g gVar = (com.fyber.inneractive.sdk.response.g) ((x) s).b;
            T t = ((x) s).d;
            InneractiveAdRequest inneractiveAdRequest = ((x) s).a;
            com.fyber.inneractive.sdk.measurement.e eVar = null;
            if (t != null) {
                Boolean boolC = ((com.fyber.inneractive.sdk.config.global.features.m) ((x) s).c.a(com.fyber.inneractive.sdk.config.global.features.m.class)).c("enable");
                boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
                IAlog.a("OMSDK AB %s", new Object[]{String.valueOf(zBooleanValue)});
                if (zBooleanValue && (u = ((com.fyber.inneractive.sdk.config.S) ((x) this.a).d).f) != null && ((unitDisplayType = u.j) == UnitDisplayType.INTERSTITIAL || unitDisplayType == UnitDisplayType.REWARDED)) {
                    eVar = IAConfigManager.O.K;
                }
            }
            this.b = new n(application, gVar, t, inneractiveAdRequest, s, eVar);
        }
        return this.b;
    }

    public b(S s) {
        this.a = s;
    }
}
