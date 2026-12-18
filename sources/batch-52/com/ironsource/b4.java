package com.ironsource;

import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b4 {
    private final boolean a;
    private final HashSet<String> b;
    private final String c;
    private final String d;
    private final boolean e;
    private final int f;
    private final boolean g;

    public b4(JSONObject jSONObject) {
        wh.p.g(jSONObject, "applicationCrashReporterSettings");
        this.a = jSONObject.optBoolean(d4.a, false);
        List listB = pk.b(jSONObject.optJSONArray(d4.b));
        this.b = listB != null ? jh.b0.z0(listB) : null;
        String strOptString = jSONObject.optString(d4.c);
        wh.p.f(strOptString, "applicationCrashReporter…(CRASHREPORTER_URL_FIELD)");
        this.c = strOptString;
        String strOptString2 = jSONObject.optString(d4.d);
        wh.p.f(strOptString2, "applicationCrashReporter…SHREPORTER_KEYWORD_FIELD)");
        this.d = strOptString2;
        this.e = jSONObject.optBoolean(d4.e, false);
        this.f = jSONObject.optInt(d4.f, 5000);
        this.g = jSONObject.optBoolean(d4.g, false);
    }

    public final int a() {
        return this.f;
    }

    public final HashSet<String> b() {
        return this.b;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.c;
    }

    public final boolean e() {
        return this.e;
    }

    public final boolean f() {
        return this.a;
    }

    public final boolean g() {
        return this.g;
    }
}
