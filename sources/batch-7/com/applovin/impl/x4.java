package com.applovin.impl;

import androidx.core.graphics.drawable.IconCompat;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class x4 extends w4 {

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, JSONObject jSONObject, int i) {
            x4.this.a(jSONObject);
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            n0.a(i, ((w4) this).a);
        }
    }

    public x4(com.applovin.impl.sdk.k kVar) {
        super("TaskApiSubmitData", kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject, "results", new JSONArray()), 0, new JSONObject());
        ((w4) this).a.o0().a(l4.f, JsonUtils.getString(jSONObject2, "device_id", ""));
        ((w4) this).a.o0().a(l4.j, JsonUtils.getString(jSONObject2, "device_token", ""));
        n0.a(jSONObject2, ((w4) this).a);
    }

    private void b(JSONObject jSONObject) {
        com.applovin.impl.sdk.l lVarB = ((w4) this).a.B();
        Map mapN = lVarB.n();
        a7.a("platform", IconCompat.EXTRA_TYPE, mapN);
        a7.a("api_level", "sdk_version", mapN);
        JsonUtils.putObject(jSONObject, "device_info", new JSONObject(mapN));
        Map mapD = lVarB.D();
        a7.a("sdk_version", "applovin_sdk_version", mapD);
        a7.a("ia", "installed_at", mapD);
        JsonUtils.putObject(jSONObject, "app_info", new JSONObject(mapD));
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.d(((w4) this).b, "Submitting user data...");
        }
        Map mapC = n0.c(((w4) this).a);
        JSONObject jSONObject = new JSONObject();
        b(jSONObject);
        if (((Boolean) ((w4) this).a.a(l4.f5)).booleanValue() || ((Boolean) ((w4) this).a.a(l4.Z4)).booleanValue()) {
            JsonUtils.putAll(jSONObject, mapC);
            mapC = null;
        }
        a(mapC, jSONObject);
    }

    private void a(Map map, JSONObject jSONObject) {
        a aVar = new a(com.applovin.impl.sdk.network.a.a(((w4) this).a).b(n0.b("2.0/device", ((w4) this).a)).a(n0.a("2.0/device", ((w4) this).a)).b(map).a(jSONObject).c("POST").b(((Boolean) ((w4) this).a.a(l4.m5)).booleanValue()).a(new JSONObject()).a(((Integer) ((w4) this).a.a(l4.R2)).intValue()).a(i4.a.a(((Integer) ((w4) this).a.a(l4.X4)).intValue())).a(), ((w4) this).a);
        aVar.c(l4.r0);
        aVar.b(l4.s0);
        ((w4) this).a.q0().a(aVar);
    }
}
