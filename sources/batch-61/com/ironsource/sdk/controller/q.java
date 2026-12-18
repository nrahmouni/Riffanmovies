package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.a4;
import com.ironsource.jr;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.n9;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.uk;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class q {
    private static final String b = "q";
    private static final String c = "getPermissions";
    private static final String d = "isPermissionGranted";
    private static final String e = "permissions";
    private static final String f = "permission";
    private static final String g = "status";
    private static final String h = "functionName";
    private static final String i = "functionParams";
    private static final String j = "success";
    private static final String k = "fail";
    private static final String l = "unhandledPermission";
    private Context a;

    public static class b {
        public String a;
        public JSONObject b;
        public String c;
        public String d;

        private b() {
        }
    }

    public q(Context context) {
        this.a = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
        b bVar = new b();
        bVar.a = jSONObjectJsonObjectInit.optString(h);
        bVar.b = jSONObjectJsonObjectInit.optJSONObject(i);
        bVar.c = jSONObjectJsonObjectInit.optString(j);
        bVar.d = jSONObjectJsonObjectInit.optString(k);
        return bVar;
    }

    public void a(String str, uk ukVar) throws Exception {
        b bVarA = a(str);
        if (c.equals(bVarA.a)) {
            a(bVarA.b, bVarA, ukVar);
            return;
        }
        if (d.equals(bVarA.a)) {
            b(bVarA.b, bVarA, ukVar);
            return;
        }
        Logger.i(b, "PermissionsJSAdapter unhandled API request " + str);
    }

    public void a(JSONObject jSONObject, b bVar, uk ukVar) {
        jr jrVar = new jr();
        try {
            jrVar.a(e, a4.a(this.a, jSONObject.getJSONArray(e)));
            ukVar.a(true, bVar.c, jrVar);
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
            Logger.i(b, "PermissionsJSAdapter getPermissions JSON Exception when getting permissions parameter " + e2.getMessage());
            jrVar.b("errMsg", e2.getMessage());
            ukVar.a(false, bVar.d, jrVar);
        }
    }

    public void b(JSONObject jSONObject, b bVar, uk ukVar) {
        String str;
        boolean z;
        jr jrVar = new jr();
        try {
            String string = jSONObject.getString(f);
            jrVar.b(f, string);
            if (a4.d(this.a, string)) {
                jrVar.b(g, String.valueOf(a4.c(this.a, string)));
                z = true;
                str = bVar.c;
            } else {
                jrVar.b(g, l);
                str = bVar.d;
                z = false;
            }
            ukVar.a(z, str, jrVar);
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
            jrVar.b("errMsg", e2.getMessage());
            ukVar.a(false, bVar.d, jrVar);
        }
    }
}
