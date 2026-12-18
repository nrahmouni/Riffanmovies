package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zo {
    private final c2 a;

    public zo(c2 c2Var) {
        wh.p.g(c2Var, "eventsWrapper");
        this.a = c2Var;
    }

    public final void a() {
        this.a.a(z1.OPERATIONAL_LOAD_AD, new HashMap());
    }

    public final void a(double d) {
        this.a.a(z1.OPERATIONAL_SET_CONFIGURATIONS, jh.k0.f(ih.i.a(IronSourceConstants.EVENTS_EXT1, "flooring=" + d)));
    }

    public final void a(long j) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j));
        this.a.a(z1.OPERATIONAL_LOAD_SUCCESS, map);
    }

    public final void a(long j, int i, String str) {
        wh.p.g(str, IronSourceConstants.EVENTS_ERROR_REASON);
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i));
        map.put(IronSourceConstants.EVENTS_ERROR_REASON, str);
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j));
        this.a.a(z1.OPERATIONAL_LOAD_FAILED, map);
    }

    public final void b() {
        this.a.a(z1.PAUSE_AD, null);
    }

    public final void c() {
        this.a.a(z1.RESUME_AD, null);
    }
}
