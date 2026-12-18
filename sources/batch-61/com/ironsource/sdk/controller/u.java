package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.environment.StringUtils;
import com.ironsource.hv;
import com.ironsource.jr;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.n9;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.tn;
import com.ironsource.uk;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class u {
    private static final String d = "u";
    private static final String e = "updateToken";
    private static final String f = "getToken";
    private static final String g = "functionName";
    private static final String h = "functionParams";
    private static final String i = "success";
    private static final String j = "fail";
    private Context b;
    private tn a = new tn();
    private hv c = new hv();

    public static class b {
        public String a;
        public JSONObject b;
        public String c;
        public String d;

        private b() {
        }
    }

    public u(Context context) {
        this.b = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
        b bVar = new b();
        bVar.a = jSONObjectJsonObjectInit.optString(g);
        bVar.b = jSONObjectJsonObjectInit.optJSONObject(h);
        bVar.c = jSONObjectJsonObjectInit.optString(i);
        bVar.d = jSONObjectJsonObjectInit.optString(j);
        return bVar;
    }

    private void a(b bVar, uk ukVar) {
        try {
            JSONObject jSONObjectA = this.c.a();
            Iterator<String> itKeys = jSONObjectA.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObjectA.get(next);
                if (obj instanceof String) {
                    jSONObjectA.put(next, StringUtils.encodeURI((String) obj));
                }
            }
            ukVar.a(true, bVar.c, jSONObjectA);
        } catch (Exception e2) {
            n9.d().a(e2);
            ukVar.a(false, bVar.d, e2.getMessage());
        }
    }

    public void a(String str, uk ukVar) throws Exception {
        b bVarA = a(str);
        if (e.equals(bVarA.a)) {
            a(bVarA.b, bVarA, ukVar);
            return;
        }
        if (f.equals(bVarA.a)) {
            a(bVarA, ukVar);
            return;
        }
        Logger.i(d, "unhandled API request " + str);
    }

    public void a(JSONObject jSONObject, b bVar, uk ukVar) {
        jr jrVar = new jr();
        try {
            this.a.a(jSONObject);
            ukVar.a(true, bVar.c, jrVar);
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
            Logger.i(d, "updateToken exception " + e2.getMessage());
            ukVar.a(false, bVar.d, jrVar);
        }
    }
}
