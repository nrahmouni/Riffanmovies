package com.inmobi.media;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class v9 extends l9 {
    public final u9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(u9 u9Var, f5 f5Var) {
        super(u9Var.c.getBeaconUrl(), f5Var);
        wh.p.g(u9Var, "novatiqData");
        this.y = u9Var;
        ((l9) this).t = false;
        ((l9) this).u = false;
        ((l9) this).x = false;
    }

    public final void f() {
        f5 f5Var = ((l9) this).e;
        if (f5Var != null) {
            this.y.getClass();
            ((g5) f5Var).a("Novatiq", "preparing Novatiq request with data - hyperId - " + this.y.a + " - sspHost - " + this.y.b + " - pubId - inmobi");
        }
        super.f();
        HashMap map = ((l9) this).j;
        if (map != null) {
            map.put("sptoken", this.y.a);
        }
        HashMap map2 = ((l9) this).j;
        if (map2 != null) {
            this.y.getClass();
            map2.put("sspid", "i6i");
        }
        HashMap map3 = ((l9) this).j;
        if (map3 != null) {
            map3.put("ssphost", this.y.b);
        }
        HashMap map4 = ((l9) this).j;
        if (map4 != null) {
            this.y.getClass();
            map4.put("pubid", "inmobi");
        }
    }
}
