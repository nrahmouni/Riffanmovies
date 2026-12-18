package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.jr;
import com.ironsource.lo;
import com.ironsource.n9;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.uk;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class o {
    private static final String c = "o";
    private static final String d = "activate";
    private static final String e = "startSession";
    private static final String f = "finishSession";
    private static final String g = "impressionOccurred";
    private static final String h = "getOmidData";
    private static final String i = "omidFunction";
    private static final String j = "omidParams";
    private static final String k = "success";
    private static final String l = "fail";
    private static final String m = "%s | unsupported OMID API";
    private final Context a;
    private final lo b = new lo();

    public static class b {
        public String a;
        public JSONObject b;
        public String c;
        public String d;

        private b() {
        }
    }

    public o(Context context) {
        this.a = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
        b bVar = new b();
        bVar.a = jSONObjectJsonObjectInit.optString(i);
        bVar.b = jSONObjectJsonObjectInit.optJSONObject(j);
        bVar.c = jSONObjectJsonObjectInit.optString(k);
        bVar.d = jSONObjectJsonObjectInit.optString(l);
        return bVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(String str, uk ukVar) throws Exception {
        b bVarA = a(str);
        jr jrVar = new jr();
        JSONObject jSONObject = bVarA.b;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(strOptString)) {
                jrVar.b("adViewId", strOptString);
            }
        }
        try {
            String str2 = bVarA.a;
            byte b2 = -1;
            switch (str2.hashCode()) {
                case -1655974669:
                    if (str2.equals(d)) {
                        b2 = 0;
                    }
                    break;
                case -984459207:
                    if (str2.equals(h)) {
                        b2 = 4;
                    }
                    break;
                case 70701699:
                    if (str2.equals(f)) {
                        b2 = 2;
                    }
                    break;
                case 1208109646:
                    if (str2.equals(g)) {
                        b2 = 3;
                    }
                    break;
                case 1850541012:
                    if (str2.equals(e)) {
                        b2 = 1;
                    }
                    break;
            }
            if (b2 != 0) {
                if (b2 == 1) {
                    this.b.d(bVarA.b);
                } else if (b2 == 2) {
                    this.b.b(bVarA.b);
                } else if (b2 == 3) {
                    this.b.c(bVarA.b);
                } else if (b2 != 4) {
                    throw new IllegalArgumentException(String.format(m, bVarA.a));
                }
                ukVar.a(true, bVarA.c, jrVar);
            }
            this.b.a(this.a);
            jrVar = this.b.a();
            ukVar.a(true, bVarA.c, jrVar);
        } catch (Exception e2) {
            n9.d().a(e2);
            jrVar.b("errMsg", e2.getMessage());
            Logger.i(c, "OMIDJSAdapter " + bVarA.a + " Exception: " + e2.getMessage());
            ukVar.a(false, bVarA.d, jrVar);
        }
    }
}
