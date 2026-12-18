package com.applovin.impl;

import android.os.Bundle;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a3 {
    public final com.applovin.impl.sdk.k a;
    private final JSONObject b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f75d;
    private final Map f;
    private final v4 g;
    public final v4 h;
    private String i;
    private String j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f74c = new Object();
    public final Object e = new Object();

    public JSONObject a() {
        JSONObject jSONObject;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a();
        }
        synchronized (this.e) {
            jSONObject = this.f75d;
        }
        return jSONObject;
    }

    public Boolean b(String str, Boolean bool) {
        Boolean bool2;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str, bool);
        }
        synchronized (this.f74c) {
            bool2 = JsonUtils.getBoolean(this.b, str, bool);
        }
        return bool2;
    }

    public boolean c(String str) {
        boolean zHas;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str);
        }
        synchronized (this.e) {
            zHas = this.f75d.has(str);
        }
        return zHas;
    }

    public boolean d(String str) {
        boolean zHas;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str);
        }
        synchronized (this.f74c) {
            zHas = this.b.has(str);
        }
        return zHas;
    }

    public Object e(String str) {
        Object objOpt;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.b(str);
        }
        synchronized (this.e) {
            objOpt = this.f75d.opt(str);
        }
        return objOpt;
    }

    public Bundle f() {
        return BundleUtils.getBundle("custom_parameters", new Bundle(), l());
    }

    public JSONObject g() {
        JSONObject jSONObject;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a();
        }
        synchronized (this.f74c) {
            jSONObject = this.b;
        }
        return jSONObject;
    }

    public long h() {
        return a("init_completion_delay_ms", -1L);
    }

    private int j() {
        return a("mute_state", b("mute_state", ((Integer) this.a.a(g3.z7)).intValue()));
    }

    public void f(String str) {
        this.j = str;
    }

    public String getAdUnitId() {
        return b("ad_unit_id", "");
    }

    public String getPlacement() {
        return this.i;
    }

    public Map i() {
        return this.f;
    }

    public Bundle l() {
        Bundle bundle;
        if (e("server_parameters") instanceof JSONObject) {
            v4 v4Var = this.h;
            bundle = v4Var != null ? (Bundle) v4Var.a(new h8()) : JsonUtils.toBundle(a("server_parameters", (JSONObject) null));
        } else {
            bundle = new Bundle();
        }
        int iJ = j();
        if (iJ != -1) {
            if (iJ == 2) {
                bundle.putBoolean("is_muted", this.a.n0().isMuted());
            } else {
                bundle.putBoolean("is_muted", iJ == 0);
            }
        }
        if (!bundle.containsKey("amount")) {
            bundle.putLong("amount", b("amount", 0L));
        }
        if (!bundle.containsKey("currency")) {
            bundle.putString("currency", b("currency", ""));
        }
        return bundle;
    }

    public long m() {
        return a("adapter_timeout_ms", ((Long) this.a.a(g3.U6)).longValue());
    }

    public Boolean n() {
        String str = (String) this.a.n0().getExtraParameters().get("huc");
        if (StringUtils.isValidString(str)) {
            return Boolean.valueOf(str);
        }
        return c("huc") ? a("huc", Boolean.FALSE) : b("huc", (Boolean) null);
    }

    public Boolean o() {
        String str = (String) this.a.n0().getExtraParameters().get("dns");
        if (StringUtils.isValidString(str)) {
            return Boolean.valueOf(str);
        }
        return c("dns") ? a("dns", Boolean.FALSE) : b("dns", (Boolean) null);
    }

    public boolean p() {
        return a("is_testing", Boolean.FALSE).booleanValue();
    }

    public boolean q() {
        return a("reinitialize_if_init_fails", Boolean.FALSE).booleanValue();
    }

    public boolean r() {
        return a("run_on_ui_thread", Boolean.TRUE).booleanValue();
    }

    public boolean s() {
        return a("eagerly_initialize", Boolean.TRUE).booleanValue();
    }

    public String toString() {
        return "MediationAdapterSpec{adapterClass='" + b() + "', adapterName='" + c() + "', isTesting=" + p() + '}';
    }

    public a3(Map map, JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        if (kVar != null) {
            if (jSONObject2 != null) {
                if (jSONObject != null) {
                    this.a = kVar;
                    if (((Boolean) kVar.a(l4.Y5)).booleanValue()) {
                        this.g = new v4(jSONObject2);
                        this.h = new v4(jSONObject);
                        this.b = null;
                        this.f75d = null;
                    } else {
                        this.b = jSONObject2;
                        this.f75d = jSONObject;
                        this.g = null;
                        this.h = null;
                    }
                    this.f = map;
                    return;
                }
                throw new IllegalArgumentException("No ad object specified");
            }
            throw new IllegalArgumentException("No full response specified");
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    public String k() {
        return c().split("_")[0];
    }

    public Boolean a(String str, Boolean bool) {
        Boolean bool2;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, bool);
        }
        synchronized (this.e) {
            bool2 = JsonUtils.getBoolean(this.f75d, str, bool);
        }
        return bool2;
    }

    public int b(String str, int i) {
        int i2;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str, i);
        }
        synchronized (this.f74c) {
            i2 = JsonUtils.getInt(this.b, str, i);
        }
        return i2;
    }

    public void c(String str, int i) {
        v4 v4Var = this.h;
        if (v4Var != null) {
            v4Var.b(str, i);
            return;
        }
        synchronized (this.e) {
            JsonUtils.putInt(this.f75d, str, i);
        }
    }

    public String d() {
        if (c("consent_string")) {
            return a("consent_string", (String) null);
        }
        if (d("consent_string")) {
            return b("consent_string", (String) null);
        }
        return this.a.r0().j();
    }

    public String e() {
        return this.j;
    }

    public void g(String str) {
        this.i = str;
    }

    public float a(String str, float f) {
        float f2;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, f);
        }
        synchronized (this.e) {
            f2 = JsonUtils.getFloat(this.f75d, str, f);
        }
        return f2;
    }

    public JSONArray b(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str, jSONArray);
        }
        synchronized (this.f74c) {
            jSONArray2 = JsonUtils.getJSONArray(this.b, str, jSONArray);
        }
        return jSONArray2;
    }

    public void c(String str, long j) {
        v4 v4Var = this.h;
        if (v4Var != null) {
            v4Var.b(str, j);
            return;
        }
        synchronized (this.e) {
            JsonUtils.putLong(this.f75d, str, j);
        }
    }

    public int a(String str, int i) {
        int i2;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, i);
        }
        synchronized (this.e) {
            i2 = JsonUtils.getInt(this.f75d, str, i);
        }
        return i2;
    }

    public long b(String str, long j) {
        long j2;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str, j);
        }
        synchronized (this.f74c) {
            j2 = JsonUtils.getLong(this.b, str, j);
        }
        return j2;
    }

    public void c(String str, String str2) {
        v4 v4Var = this.h;
        if (v4Var != null) {
            v4Var.b(str, str2);
            return;
        }
        synchronized (this.e) {
            JsonUtils.putString(this.f75d, str, str2);
        }
    }

    public JSONArray a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, jSONArray);
        }
        synchronized (this.e) {
            jSONArray2 = JsonUtils.getJSONArray(this.f75d, str, jSONArray);
        }
        return jSONArray2;
    }

    public String b(String str, String str2) {
        String string;
        v4 v4Var = this.g;
        if (v4Var != null) {
            return v4Var.a(str, str2);
        }
        synchronized (this.f74c) {
            string = JsonUtils.getString(this.b, str, str2);
        }
        return string;
    }

    public String c() {
        return a("name", (String) null);
    }

    public JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, jSONObject);
        }
        synchronized (this.e) {
            jSONObject2 = JsonUtils.getJSONObject(this.f75d, str, jSONObject);
        }
        return jSONObject2;
    }

    public String b() {
        return a("class", (String) null);
    }

    public List b(String str) {
        List listOptList;
        List listOptList2;
        if (str != null) {
            v4 v4Var = this.g;
            if (v4Var != null) {
                listOptList = v4Var.b(str, Collections.emptyList());
            } else {
                listOptList = JsonUtils.optList(b(str, new JSONArray()), Collections.emptyList());
            }
            v4 v4Var2 = this.h;
            if (v4Var2 != null) {
                listOptList2 = v4Var2.b(str, Collections.emptyList());
            } else {
                listOptList2 = JsonUtils.optList(a(str, new JSONArray()), Collections.emptyList());
            }
            ArrayList arrayList = new ArrayList(listOptList.size() + listOptList2.size());
            arrayList.addAll(listOptList);
            arrayList.addAll(listOptList2);
            return arrayList;
        }
        throw new IllegalArgumentException("No key specified");
    }

    public long a(String str, long j) {
        long j2;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, j);
        }
        synchronized (this.e) {
            j2 = JsonUtils.getLong(this.f75d, str, j);
        }
        return j2;
    }

    public String a(String str, String str2) {
        String string;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return v4Var.a(str, str2);
        }
        synchronized (this.e) {
            string = JsonUtils.getString(this.f75d, str, str2);
        }
        return string;
    }

    public void a(String str, Object obj) {
        v4 v4Var = this.h;
        if (v4Var != null) {
            v4Var.a(str, obj);
            return;
        }
        synchronized (this.e) {
            JsonUtils.putObject(this.f75d, str, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle a(v4 v4Var) {
        return JsonUtils.toBundle(v4Var.a("server_parameters", null));
    }

    public String a(String str) {
        String strA = a(str, "");
        return StringUtils.isValidString(strA) ? strA : b(str, "");
    }
}
