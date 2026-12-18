package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface u0 {

    public static final class a implements u0 {
        private final JSONObject a;

        public a(JSONObject jSONObject) {
            wh.p.g(jSONObject, "applicationConfig");
            this.a = jSONObject;
        }

        @Override // com.ironsource.u0
        public JSONObject a() {
            JSONObject jSONObjectOptJSONObject = this.a.optJSONObject(b.c);
            return jSONObjectOptJSONObject == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObjectOptJSONObject;
        }

        @Override // com.ironsource.u0
        public int b() {
            int iOptInt = this.a.optInt(b.d, 0);
            if (this.a.optBoolean(b.e, false)) {
                return 3;
            }
            return iOptInt;
        }

        @Override // com.ironsource.u0
        public String c() {
            String strOptString = this.a.optString("controllerUrl");
            return strOptString == null ? "" : strOptString;
        }
    }

    public static final class b {
        public static final b a = new b();
        public static final String b = "controllerUrl";
        public static final String c = "controllerConfig";
        public static final String d = "debugMode";
        public static final String e = "adptDebugMode";

        private b() {
        }
    }

    JSONObject a();

    int b();

    String c();
}
