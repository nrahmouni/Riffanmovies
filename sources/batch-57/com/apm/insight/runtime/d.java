package com.apm.insight.runtime;

import androidx.annotation.Nullable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigAid.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HashMap<String, d> f125a = new HashMap<>();
    private JSONObject b = null;
    private JSONObject c = null;
    private boolean d = false;
    private String e;

    private void a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        this.b = jSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("error_module")) == null) {
            return;
        }
        this.d = jSONObjectOptJSONObject.optInt("switcher") == 1 && jSONObjectOptJSONObject.optInt("err_sampling_rate") == 1;
    }

    @Nullable
    public static JSONObject b(String str) {
        d dVar = f125a.get(str);
        if (dVar != null) {
            return dVar.b;
        }
        return null;
    }

    public static d c(String str) {
        return f125a.get(str);
    }

    public static long d(String str) {
        d dVar = f125a.get(str);
        if (dVar == null) {
            return 3600000L;
        }
        try {
            return Long.decode(com.apm.insight.a.a(dVar.b, new String[]{"over_all", "get_settings_interval"})).longValue() * 1000;
        } catch (Throwable unused) {
            return 3600000L;
        }
    }

    public static boolean e(String str) {
        d dVar = f125a.get(str);
        if (dVar != null) {
            JSONObject jSONObject = dVar.b;
            if (jSONObject != null && 1 == com.apm.insight.a.a(jSONObject, 0, new String[]{"crash_module", "switcher"})) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(String str) {
        d dVar = f125a.get(str);
        if (dVar != null) {
            JSONObject jSONObject = dVar.b;
            if (jSONObject != null && 1 == com.apm.insight.a.a(jSONObject, 0, new String[]{"crash_module", "switcher"})) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(String str) {
        d dVar = f125a.get(str);
        if (dVar != null) {
            JSONObject jSONObject = dVar.b;
            if (jSONObject != null && 1 == com.apm.insight.a.a(jSONObject, 0, new String[]{"crash_module", "switcher"})) {
                return true;
            }
        }
        return false;
    }

    private d(JSONObject jSONObject, String str) {
        this.e = str;
        a(jSONObject);
        f125a.put(this.e, this);
        com.apm.insight.a.a("after update aid ".concat(String.valueOf(str)));
    }

    public final boolean a() {
        if (this.b == null) {
            return false;
        }
        return this.d;
    }

    public static boolean a(String str) {
        return f125a.get(str) != null;
    }

    public static void a(String str, JSONObject jSONObject) {
        d dVar = f125a.get(str);
        if (dVar != null) {
            dVar.a(jSONObject);
        } else {
            new d(jSONObject, str);
        }
    }
}
