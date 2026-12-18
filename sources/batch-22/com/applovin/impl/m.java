package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class m implements Comparable {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f79b;
    private final MaxAdFormat c;
    private final n d;
    private final List e;

    public MaxAdFormat a() {
        return this.c;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public int compareTo(m mVar) {
        return this.f79b.compareToIgnoreCase(mVar.f79b);
    }

    public String b() {
        MaxAdFormat maxAdFormat = this.c;
        return maxAdFormat != null ? maxAdFormat.getLabel() : "Unknown";
    }

    public String c() {
        return this.a;
    }

    public String d() {
        return this.f79b;
    }

    public String e() {
        return "\n---------- " + this.f79b + " ----------\nIdentifier - " + this.a + "\nFormat     - " + b();
    }

    public n f() {
        return this.d;
    }

    public List g() {
        return this.e;
    }

    public m(JSONObject jSONObject, Map map, com.applovin.impl.sdk.k kVar) {
        this.a = JsonUtils.getString(jSONObject, "name", "");
        this.f79b = JsonUtils.getString(jSONObject, "display_name", "");
        this.c = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, "format", null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "waterfalls", new JSONArray());
        this.e = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null);
            if (jSONObject2 != null) {
                this.e.add(new n(jSONObject2, map, this.c, kVar));
            }
        }
        this.d = this.e.isEmpty() ? null : (n) this.e.get(0);
    }
}
