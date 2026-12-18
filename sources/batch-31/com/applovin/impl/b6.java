package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b6 extends c6 {
    private final t2 g;

    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.g.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.g.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.g.e());
        String strL0 = this.g.l0();
        if (!StringUtils.isValidString(strL0)) {
            strL0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", strL0);
        String strC = this.g.C();
        if (!StringUtils.isValidString(strC)) {
            strC = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", strC);
    }

    public String f() {
        return "2.0/mcr";
    }

    public b6(t2 t2Var, com.applovin.impl.sdk.k kVar) {
        super("TaskReportMaxReward", kVar);
        this.g = t2Var;
    }

    @Override // com.applovin.impl.c6
    public b4 h() {
        return this.g.h0();
    }

    @Override // com.applovin.impl.c6
    public void b(JSONObject jSONObject) {
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Reported reward successfully for mediated ad: " + this.g);
        }
    }

    @Override // com.applovin.impl.c6
    public void i() {
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.b(((w4) this).b, "No reward result was found for mediated ad: " + this.g);
        }
    }

    public void a(int i) {
        super.a(i);
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Failed to report reward for mediated ad: " + this.g + " - error code: " + i);
        }
        ((w4) this).a.P().a(y1.f0, this.g);
    }
}
