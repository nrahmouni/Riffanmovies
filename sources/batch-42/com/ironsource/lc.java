package com.ironsource;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class lc implements qo {
    private boolean a = true;
    private String b = mc.j;

    public static final class a implements bf {
        public void a(boolean z) {
            if (z) {
                return;
            }
            IronLog.API.error("failed to send impression data");
        }
    }

    private final JSONObject b() throws JSONException {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        jSONObjectJsonObjectInit.put(og.C, je.H);
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        if (applicationContext != null) {
            jSONObjectJsonObjectInit.put("deviceType", IronSourceUtils.getDeviceType(applicationContext));
            ak ironSourceAdvId = IronSourceUtils.getIronSourceAdvId(applicationContext);
            if (ironSourceAdvId != null) {
                jSONObjectJsonObjectInit.put("advId", ironSourceAdvId.c());
                jSONObjectJsonObjectInit.put("advIdType", ironSourceAdvId.d());
            }
        }
        String strK = com.ironsource.mediationsdk.p.j().k();
        if (strK != null) {
            jSONObjectJsonObjectInit.put("applicationKey", strK);
        }
        return jSONObjectJsonObjectInit;
    }

    @Override // com.ironsource.qo
    public void a() {
    }

    public final void a(String str, JSONObject jSONObject) {
        wh.p.g(str, "dataSource");
        wh.p.g(jSONObject, "impressionData");
        if (!this.a) {
            IronLog.INTERNAL.verbose("disabled from server");
            return;
        }
        try {
            JSONObject jSONObjectB = b();
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
            jSONObjectJsonObjectInit.putOpt("externalMediationSource", str);
            jSONObjectJsonObjectInit.putOpt("externalMediationData", jSONObject);
            jSONObjectJsonObjectInit.putOpt("clientParams", jSONObjectB);
            IronLog.API.info("impressionData: " + jSONObjectJsonObjectInit);
            HttpFunctions.sendPostRequest(this.b, jSONObjectJsonObjectInit.toString(), new a());
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.API.error("exception " + e.getMessage() + " sending impression data");
        }
    }

    @Override // com.ironsource.qo
    public void a(List<IronSource.AD_UNIT> list, boolean z, r8 r8Var) {
        if (r8Var != null) {
            y3 y3VarB = r8Var.b();
            i4 i4VarE = y3VarB != null ? y3VarB.e() : null;
            wh.p.d(i4VarE);
            this.a = i4VarE.l();
            this.b = r8Var.b().e().d();
        }
    }

    @Override // com.ironsource.qo
    public void d(String str) {
    }
}
