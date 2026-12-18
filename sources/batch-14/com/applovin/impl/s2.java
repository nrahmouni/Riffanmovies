package com.applovin.impl;

import com.applovin.mediation.MaxAdFormat;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class s2 extends y2 {
    public s2(Map map, JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        super(map, jSONObject, jSONObject2, null, kVar);
    }

    private s2(s2 s2Var, com.applovin.impl.mediation.h hVar) {
        super(s2Var.i(), s2Var.a(), s2Var.g(), hVar, ((a3) s2Var).a);
    }

    @Override // com.applovin.impl.q2
    public q2 a(com.applovin.impl.mediation.h hVar) {
        return new s2(this, hVar);
    }

    public long k0() {
        long jA = a("ad_refresh_ms", -1L);
        return jA >= 0 ? jA : b("ad_refresh_ms", ((Long) ((a3) this).a.a(g3.V6)).longValue());
    }

    public long l0() {
        return a7.e(a("bg_color", null));
    }

    public int m0() {
        int iA = a("ad_view_height", -2);
        if (iA != -2) {
            return iA;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getHeight();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    public long n0() {
        return a("viewability_imp_delay_ms", ((Long) ((a3) this).a.a(l4.l1)).longValue());
    }

    public int o0() {
        int iA = a("ad_view_width", -2);
        if (iA != -2) {
            return iA;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getWidth();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    public boolean q0() {
        return a("proe", (Boolean) ((a3) this).a.a(g3.x7)).booleanValue();
    }

    public boolean p0() {
        if (k0() >= 0) {
            return true;
        }
        return false;
    }
}
