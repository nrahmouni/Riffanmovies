package com.inmobi.media;

import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class Pc {
    public static Qc a() {
        LinkedHashMap linkedHashMap = K2.a;
        boolean zIsEnabled = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getUnifiedIdServiceConfig().isEnabled();
        if (!zIsEnabled) {
            InMobiUnifiedIdService.reset();
        }
        if (!zIsEnabled) {
            return new Qc();
        }
        Boolean boolC = Jc.a.c();
        boolean zBooleanValue = boolC != null ? boolC.booleanValue() : true;
        if (zBooleanValue) {
            InMobiUnifiedIdService.reset();
        }
        if (zBooleanValue) {
            return new Qc();
        }
        HashMap map = new HashMap();
        JSONObject jSONObjectA = u5.a();
        Iterator<String> itKeys = jSONObjectA != null ? jSONObjectA.keys() : null;
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("src", next);
                    jSONObject.put("envelope", jSONObjectA.get(next));
                    wh.p.d(next);
                    map.put(next, jSONObject);
                } catch (JSONException e) {
                    fi.r.l(" Error in looping through publisher provided unif id " + e.getMessage() + "  \n                                        " + jSONObjectA.get(next), null, 1, null);
                }
            }
        }
        JSONObject jSONObjectB = u5.b();
        boolean z = false;
        z = false;
        z = false;
        if (jSONObjectB != null) {
            try {
                if (jSONObjectB.has("ufids")) {
                    JSONArray jSONArray = jSONObjectB.getJSONArray("ufids");
                    int length = jSONArray.length();
                    boolean z2 = false;
                    boolean z3 = false;
                    for (int i = 0; i < length; i++) {
                        try {
                            String string = jSONArray.getJSONObject(i).has("src") ? jSONArray.getJSONObject(i).getString("src") : null;
                            String string2 = jSONArray.getJSONObject(i).has("envelope") ? jSONArray.getJSONObject(i).getString("envelope") : null;
                            if (System.currentTimeMillis() > jSONArray.getJSONObject(i).getLong("expiry")) {
                                z2 = true;
                            } else if (string != null && string2 != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("src", string);
                                jSONObject2.put("envelope", string2);
                                map.put(string, jSONObject2);
                                z3 = true;
                            }
                        } catch (JSONException unused) {
                            z = z3;
                            jSONObjectB.toString();
                        }
                    }
                    if (z2) {
                        InMobiUnifiedIdService.fetchUnifiedIdsInternal$media_release(null);
                    }
                    z = z3;
                }
            } catch (JSONException unused2) {
            }
        }
        if (map.isEmpty()) {
            return new Qc();
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            jSONArray2.put((JSONObject) it.next());
        }
        return new Qc(jSONArray2.toString(), z);
    }

    public static final void b(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, JSONObject jSONObject, Error error) {
        if (inMobiUnifiedIdInterface != null) {
            inMobiUnifiedIdInterface.onFetchCompleted(jSONObject, error);
        }
    }

    public static void a(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, JSONObject jSONObject, Error error) {
        short s;
        String message = error != null ? error.getMessage() : null;
        if (wh.p.b(message, "Fetching the unifiedIds from ID Service has failed and there are no unified ids present in cache")) {
            s = 93;
        } else {
            s = wh.p.b(message, "No local data present") ? (short) 94 : (short) -1;
        }
        if (s >= 0) {
            Map mapM = kotlin.collections.a.m(new Pair[]{ih.i.a(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(s))});
            ic icVar = ic.a;
            ic.b("FetchCallbackFailure", mapM, mc.a);
        }
        fc.a(new z6.w1(inMobiUnifiedIdInterface, jSONObject, error));
    }

    public static JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            if (jSONObject != null && jSONObject.has("ufids")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("ufids");
                int length = jSONArray2.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
                    if (System.currentTimeMillis() < jSONObject3.getLong("expiry")) {
                        jSONArray.put(jSONObject3);
                    }
                }
            }
            if (jSONArray.length() <= 0) {
                return null;
            }
            jSONObject2.put("ufids", jSONArray);
            return jSONObject2;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        HashMap map = new HashMap();
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            if (jSONObject2 != null && jSONObject2.has("ufids")) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("ufids");
                int length = jSONArray2.length();
                for (int i = 0; i < length; i++) {
                    String string = jSONArray2.getJSONObject(i).getString("src");
                    wh.p.d(string);
                    JSONObject jSONObject4 = jSONArray2.getJSONObject(i);
                    wh.p.f(jSONObject4, "getJSONObject(...)");
                    map.put(string, jSONObject4);
                }
            }
            if (jSONObject != null && jSONObject.has("ufids")) {
                JSONArray jSONArray3 = jSONObject.getJSONArray("ufids");
                int length2 = jSONArray3.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    String string2 = jSONArray3.getJSONObject(i2).getString("src");
                    wh.p.d(string2);
                    JSONObject jSONObject5 = jSONArray3.getJSONObject(i2);
                    wh.p.f(jSONObject5, "getJSONObject(...)");
                    map.put(string2, jSONObject5);
                }
            }
            Collection collectionValues = map.values();
            wh.p.f(collectionValues, "<get-values>(...)");
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                jSONArray.put((JSONObject) it.next());
            }
            jSONObject3.put("ufids", jSONArray);
        } catch (JSONException unused) {
            Objects.toString(jSONObject2);
            Objects.toString(jSONObject);
        }
        return jSONObject3;
    }
}
