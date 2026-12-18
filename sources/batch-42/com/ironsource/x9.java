package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class x9 {
    private static final String c = "x9";
    private static final String d = "setSharedSignal";
    private static final String e = "getSharedSignal";
    private static final String f = "functionName";
    private static final String g = "functionParams";
    private static final String h = "success";
    private static final String i = "fail";
    private final Context a;
    public w9 b;

    public static class a {
        public String a;
        public JSONObject b;
        public String c;
        public String d;

        private a() {
        }

        public static a a(JSONObject jSONObject) {
            a aVar = new a();
            aVar.a = jSONObject.optString(x9.f);
            aVar.b = jSONObject.optJSONObject(x9.g);
            aVar.c = jSONObject.optString("success");
            aVar.d = jSONObject.optString(x9.i);
            return aVar;
        }
    }

    public x9(Context context, w9 w9Var) {
        this.a = context;
        this.b = w9Var;
    }

    private a a(String str) throws JSONException {
        return a.a(IronSourceVideoBridge.jsonObjectInit(str));
    }

    private void a(Context context, a aVar, uk ukVar) {
        jr jrVar = new jr();
        JSONObject jSONObject = aVar.b;
        jrVar.b(vi.a, this.b.a(context, v9.a(jSONObject.optString("source")), jSONObject.optString("key")));
        ukVar.a(true, aVar.c, jrVar);
    }

    private void a(a aVar, uk ukVar, Exception exc) {
        n9.d().a(exc);
        String message = exc.getMessage();
        Logger.i(c, aVar.a + " exception " + message);
        jr jrVar = new jr();
        if (TextUtils.isEmpty(message)) {
            message = "Unknown error";
        }
        jrVar.b("error", message);
        ukVar.a(false, aVar.d, jrVar);
    }

    private void b(Context context, a aVar, uk ukVar) {
        jr jrVar = new jr();
        JSONObject jSONObject = aVar.b;
        this.b.a(context, v9.a(jSONObject.optString("source")), jSONObject.optString("key"), jSONObject.optString(vi.a));
        ukVar.a(true, aVar.c, jrVar);
    }

    public void a(String str, uk ukVar) throws Exception {
        a aVarA = a(str);
        try {
            String str2 = aVarA.a;
            byte b = -1;
            int iHashCode = str2.hashCode();
            if (iHashCode != 576059875) {
                if (iHashCode == 1486812399 && str2.equals(d)) {
                    b = 0;
                }
            } else if (str2.equals(e)) {
                b = 1;
            }
            if (b == 0) {
                b(this.a, aVarA, ukVar);
            } else {
                if (b == 1) {
                    a(this.a, aVarA, ukVar);
                    return;
                }
                throw new UnsupportedOperationException("unsupported API: " + str);
            }
        } catch (Exception e2) {
            a(aVarA, ukVar, e2);
        }
    }
}
