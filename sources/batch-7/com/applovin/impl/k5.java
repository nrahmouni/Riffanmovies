package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class k5 extends w4 {
    private final m0.e g;

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, boolean z) {
            super(aVar, kVar, z);
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, JSONObject jSONObject, int i) {
            k5.this.g.a(str, jSONObject, i);
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            k5.this.g.a(str, i, str2, jSONObject);
        }
    }

    public k5(m0.e eVar, com.applovin.impl.sdk.k kVar) {
        super("TaskFetchMediationDebuggerInfo", kVar, true);
        this.g = eVar;
    }

    private JSONObject a(Context context) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJsonArrayIfValid(jSONObject, "installed_mediation_adapters", l3.b(((w4) this).a));
        JsonUtils.putBoolean(jSONObject, "is_tablet", AppLovinSdkUtils.isTablet(context));
        u.a aVarF = ((w4) this).a.B().f();
        JsonUtils.putStringIfValid(jSONObject, "dnt_code", aVarF.b().b());
        JsonUtils.putStringIfValid(jSONObject, "idfa", aVarF.a());
        Map mapK0 = ((w4) this).a.k0();
        if (!CollectionUtils.isEmpty(mapK0)) {
            JsonUtils.putJSONObject(jSONObject, "segments", new JSONObject(mapK0));
        }
        return jSONObject;
    }

    public Map e() {
        HashMap map = new HashMap();
        map.put("sdk_version", AppLovinSdk.VERSION);
        if (!((Boolean) ((w4) this).a.a(l4.L4)).booleanValue()) {
            map.put("sdk_key", ((w4) this).a.i0());
        }
        Map mapD = ((w4) this).a.B().D();
        map.put("package_name", String.valueOf(mapD.get("package_name")));
        map.put("app_version", String.valueOf(mapD.get("app_version")));
        Map mapL = ((w4) this).a.B().L();
        map.put("platform", String.valueOf(mapL.get("platform")));
        map.put("os", String.valueOf(mapL.get("os")));
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map mapE = e();
        JSONObject jSONObjectA = a(a());
        if (((Boolean) ((w4) this).a.a(l4.c5)).booleanValue() || ((Boolean) ((w4) this).a.a(l4.Z4)).booleanValue()) {
            JsonUtils.putAll(jSONObjectA, mapE);
            mapE = null;
        }
        a aVar = new a(com.applovin.impl.sdk.network.a.a(((w4) this).a).c("POST").b(b3.i(((w4) this).a)).a(b3.h(((w4) this).a)).b(mapE).a(jSONObjectA).a(new JSONObject()).c(((Long) ((w4) this).a.a(g3.Q6)).intValue()).a(i4.a.a(((Integer) ((w4) this).a.a(l4.S4)).intValue())).a(), ((w4) this).a, d());
        aVar.c(g3.M6);
        aVar.b(g3.N6);
        ((w4) this).a.q0().a(aVar);
    }
}
