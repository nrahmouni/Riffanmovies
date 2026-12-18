package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c7 implements d4 {
    private final String a;
    private final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f102d;

    public static c7 a(c8 c8Var, f7 f7Var, com.applovin.impl.sdk.k kVar) {
        try {
            String str = (String) c8Var.a().get("vendor");
            c8 c8VarB = c8Var.b("VerificationParameters");
            String strD = c8VarB != null ? c8VarB.d() : null;
            List listA = c8Var.a("JavaScriptResource");
            ArrayList arrayList = new ArrayList(listA.size());
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                i7 i7VarA = i7.a((c8) it.next(), kVar);
                if (i7VarA != null) {
                    arrayList.add(i7VarA);
                }
            }
            HashMap map = new HashMap();
            n7.a(c8Var, map, f7Var, kVar);
            return new c7(str, arrayList, strD, (Set) map.get("verificationNotExecuted"));
        } catch (Throwable th) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("VastAdVerification", "Error occurred while initializing", th);
            }
            kVar.E().a("VastAdVerification", th);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c7 c7Var = (c7) obj;
        String str = this.a;
        if (str == null ? c7Var.a != null : !str.equals(c7Var.a)) {
            return false;
        }
        List list = this.b;
        if (list == null ? c7Var.b != null : !list.equals(c7Var.b)) {
            return false;
        }
        String str2 = this.f101c;
        if (str2 == null ? c7Var.f101c != null : !str2.equals(c7Var.f101c)) {
            return false;
        }
        Set set = this.f102d;
        Set set2 = c7Var.f102d;
        if (set != null) {
            return set.equals(set2);
        }
        return set2 == null;
    }

    public Set b() {
        return this.f102d;
    }

    public List c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.f101c;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.f101c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Set set = this.f102d;
        return iHashCode3 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "VastAdVerification{vendorId='" + this.a + "'javascriptResources='" + this.b + "'verificationParameters='" + this.f101c + "'errorEventTrackers='" + this.f102d + "'}";
    }

    private c7(String str, List list, String str2, Set set) {
        this.a = str;
        this.b = list;
        this.f101c = str2;
        this.f102d = set;
    }

    public static c7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "vendor_id", null);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "javascript_resources", new JSONArray());
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            i7 i7VarA = i7.a(JsonUtils.getJSONObject(jSONArray, i, null), kVar);
            if (i7VarA != null) {
                arrayList.add(i7VarA);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "verification_parameters", null);
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "error_event_trackers", new JSONArray());
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            l7 l7VarA = l7.a(JsonUtils.getJSONObject(jSONArray2, i2, null), kVar);
            if (l7VarA != null) {
                hashSet.add(l7VarA);
            }
        }
        return new c7(string, arrayList, string2, hashSet);
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "vendor_id", this.a);
        if (this.b != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                jSONArray.put(((i7) it.next()).a());
            }
            JsonUtils.putJsonArray(jSONObject, "javascript_resources", jSONArray);
        }
        JsonUtils.putString(jSONObject, "verification_parameters", this.f101c);
        if (this.f102d != null) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = this.f102d.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(((l7) it2.next()).a());
            }
            JsonUtils.putJsonArray(jSONObject, "error_event_trackers", jSONArray2);
        }
        return jSONObject;
    }
}
