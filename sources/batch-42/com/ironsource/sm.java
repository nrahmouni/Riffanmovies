package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class sm {
    public static final a d = new a(null);
    private final String a;
    private final String b;
    private final JSONObject c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final sm a(String str) throws JSONException {
            wh.p.g(str, "jsonStr");
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
            String string = jSONObjectJsonObjectInit.getString(com.ironsource.sdk.controller.f.b.c);
            String string2 = jSONObjectJsonObjectInit.getString(com.ironsource.sdk.controller.f.b.g);
            JSONObject jSONObjectOptJSONObject = jSONObjectJsonObjectInit.optJSONObject(com.ironsource.sdk.controller.f.b.d);
            wh.p.f(string, com.ironsource.sdk.controller.f.b.c);
            wh.p.f(string2, com.ironsource.sdk.controller.f.b.g);
            return new sm(string, string2, jSONObjectOptJSONObject);
        }
    }

    public sm(String str, String str2, JSONObject jSONObject) {
        wh.p.g(str, com.ironsource.sdk.controller.f.b.c);
        wh.p.g(str2, com.ironsource.sdk.controller.f.b.g);
        this.a = str;
        this.b = str2;
        this.c = jSONObject;
    }

    public static /* synthetic */ sm a(sm smVar, String str, String str2, JSONObject jSONObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = smVar.a;
        }
        if ((i & 2) != 0) {
            str2 = smVar.b;
        }
        if ((i & 4) != 0) {
            jSONObject = smVar.c;
        }
        return smVar.a(str, str2, jSONObject);
    }

    public static final sm a(String str) throws JSONException {
        return d.a(str);
    }

    public final sm a(String str, String str2, JSONObject jSONObject) {
        wh.p.g(str, com.ironsource.sdk.controller.f.b.c);
        wh.p.g(str2, com.ironsource.sdk.controller.f.b.g);
        return new sm(str, str2, jSONObject);
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final JSONObject c() {
        return this.c;
    }

    public final String d() {
        return this.a;
    }

    public final String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sm)) {
            return false;
        }
        sm smVar = (sm) obj;
        return wh.p.b(this.a, smVar.a) && wh.p.b(this.b, smVar.b) && wh.p.b(this.c, smVar.c);
    }

    public final JSONObject f() {
        return this.c;
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        JSONObject jSONObject = this.c;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public String toString() {
        return "MessageToNative(adId=" + this.a + ", command=" + this.b + ", params=" + this.c + ')';
    }
}
