package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a6 extends c6 {
    private final com.applovin.impl.sdk.ad.b g;

    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "zone_id", this.g.getAdZone().e());
        JsonUtils.putInt(jSONObject, "fire_percent", this.g.Z());
        String clCode = this.g.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    public String f() {
        return "2.0/cr";
    }

    public a6(com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.k kVar) {
        super("TaskReportAppLovinReward", kVar);
        this.g = bVar;
    }

    @Override // com.applovin.impl.c6
    public b4 h() {
        return this.g.i();
    }

    @Override // com.applovin.impl.c6
    public void b(JSONObject jSONObject) {
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Reported reward successfully for ad: " + this.g);
        }
    }

    @Override // com.applovin.impl.c6
    public void i() {
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.b(((w4) this).b, "No reward result was found for ad: " + this.g);
        }
    }

    public void a(int i) {
        super.a(i);
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.b(((w4) this).b, "Failed to report reward for ad: " + this.g + " - error code: " + i);
        }
        ((w4) this).a.g().a(y1.u, this.g);
    }
}
