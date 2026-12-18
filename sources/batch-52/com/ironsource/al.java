package com.ironsource;

import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class al {
    private static final int a = 100;

    private static final boolean a(Object obj, Object obj2, int i) {
        if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
            return a((JSONObject) obj, (JSONObject) obj2, i + 1);
        }
        if ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) {
            return a((JSONArray) obj, (JSONArray) obj2, i + 1);
        }
        if ((obj instanceof Number) && (obj2 instanceof Number)) {
            return ((Number) obj).doubleValue() == ((Number) obj2).doubleValue();
        }
        return wh.p.b(obj, obj2);
    }

    public static final boolean a(JSONArray jSONArray, JSONArray jSONArray2) {
        wh.p.g(jSONArray, "lhs");
        wh.p.g(jSONArray2, "rhs");
        return a(jSONArray, jSONArray2, 0);
    }

    private static final boolean a(JSONArray jSONArray, JSONArray jSONArray2, int i) {
        if (jSONArray == jSONArray2) {
            return true;
        }
        if (jSONArray.length() != jSONArray2.length() || i > 100) {
            return false;
        }
        Iterable iterableK = ci.i.k(0, jSONArray.length());
        if ((iterableK instanceof Collection) && ((Collection) iterableK).isEmpty()) {
            return true;
        }
        Iterator it = iterableK.iterator();
        while (it.hasNext()) {
            int iNextInt = ((jh.g0) it).nextInt();
            if (!a(jSONArray.get(iNextInt), jSONArray2.get(iNextInt), i)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
        wh.p.g(jSONObject, "lhs");
        wh.p.g(jSONObject2, "rhs");
        return a(jSONObject, jSONObject2, 0);
    }

    private static final boolean a(JSONObject jSONObject, JSONObject jSONObject2, int i) {
        if (jSONObject == jSONObject2) {
            return true;
        }
        if (jSONObject.length() != jSONObject2.length() || i > 100) {
            return false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        wh.p.f(itKeys, "lhs.keys()");
        for (String str : ei.n.e(itKeys)) {
            if (!(jSONObject2.has(str) && a(jSONObject.get(str), jSONObject2.get(str), i))) {
                return false;
            }
        }
        return true;
    }
}
