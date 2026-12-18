package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import com.unity3d.mediation.LevelPlay;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dq {
    private final Map<LevelPlay.AdFormat, a> a;

    public static final class a {
        private final Map<String, b> a;

        public a(JSONObject jSONObject) {
            wh.p.g(jSONObject, "adFormatProviderOrder");
            List listB = pk.b(jSONObject.names());
            listB = listB == null ? jh.s.h() : listB;
            LinkedHashMap linkedHashMap = new LinkedHashMap(ci.i.b(jh.k0.e(jh.t.r(listB, 10)), 16));
            for (Object obj : listB) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray((String) obj);
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                } else {
                    wh.p.f(jSONArrayOptJSONArray, "adFormatProviderOrder.op…(adUnitId) ?: JSONArray()");
                }
                linkedHashMap.put(obj, new b(jSONArrayOptJSONArray));
            }
            this.a = linkedHashMap;
        }

        public final Map<String, b> a() {
            return this.a;
        }
    }

    public static final class b {
        private final List<String> a;

        public b(JSONArray jSONArray) {
            wh.p.g(jSONArray, qs.X);
            List<String> listB = pk.b(jSONArray);
            wh.p.f(listB, "jsonArrayToStringList(providerOrder)");
            this.a = listB;
        }

        public final List<String> a() {
            return this.a;
        }
    }

    public dq(JSONObject jSONObject) {
        wh.p.g(jSONObject, qs.X);
        LevelPlay.AdFormat[] adFormatArrValues = LevelPlay.AdFormat.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(ci.i.b(jh.k0.e(adFormatArrValues.length), 16));
        for (LevelPlay.AdFormat adFormat : adFormatArrValues) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(au.a(adFormat));
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = IronSourceVideoBridge.jsonObjectInit();
            } else {
                wh.p.f(jSONObjectOptJSONObject, "providerOrder.optJSONObj…dFormat)) ?: JSONObject()");
            }
            linkedHashMap.put(adFormat, new a(jSONObjectOptJSONObject));
        }
        this.a = linkedHashMap;
    }

    public final Map<LevelPlay.AdFormat, a> a() {
        return this.a;
    }
}
