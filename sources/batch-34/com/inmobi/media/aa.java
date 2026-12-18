package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class aa {
    public static U9 c;
    public static final /* synthetic */ di.k[] b = {wh.s.h(new PropertyReference1Impl(aa.class, "cachedJson", "getCachedJson()Lorg/json/JSONObject;", 0))};
    public static final aa a = new aa();
    public static final v1 d = new v1(new JSONObject(), Z9.a, true, true);

    public static void b() {
        Context contextD = Kb.d();
        if (contextD != null) {
            Kb.a(new z6.k4(contextD));
        }
    }

    public final LinkedHashMap a() {
        String str;
        JSONObject jSONObject;
        JSONObject jSONObject2 = (JSONObject) d.getValue(this, b[0]);
        LinkedHashMap linkedHashMap = K2.a;
        SignalsConfig.PublisherConfig publisherConfig = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getPublisherConfig();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : publisherConfig.getGeneralKeys().entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (jSONObject2.has(str2)) {
                int iHashCode = str3.hashCode();
                if (iHashCode != -1325958191) {
                    if (iHashCode != -891985903) {
                        if (iHashCode != 104431) {
                            if (iHashCode == 3029738 && str3.equals("bool")) {
                                linkedHashMap2.put(str2, Boolean.valueOf(jSONObject2.optBoolean(str2)));
                            }
                        } else if (str3.equals("int")) {
                            linkedHashMap2.put(str2, Integer.valueOf(jSONObject2.optInt(str2)));
                        }
                    } else if (str3.equals("string")) {
                        String strOptString = jSONObject2.optString(str2);
                        wh.p.f(strOptString, "optString(...)");
                        linkedHashMap2.put(str2, strOptString);
                    }
                } else if (str3.equals("double")) {
                    linkedHashMap2.put(str2, Double.valueOf(jSONObject2.optDouble(str2)));
                }
            }
        }
        for (Map.Entry entry2 : publisherConfig.getAdSpecificKeys().entrySet()) {
            String str4 = (String) entry2.getKey();
            String str5 = (String) entry2.getValue();
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(str4);
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                int i = 0;
                while (i < length) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str4);
                    sb.append('_');
                    if (i == 0) {
                        str = "ban";
                    } else if (i == 1) {
                        str = "int";
                    } else if (i != 2) {
                        if (i != 3) {
                            jSONObject = jSONObject2;
                        } else {
                            str = "nat";
                        }
                        i++;
                        jSONObject2 = jSONObject;
                    } else {
                        str = "rew";
                    }
                    sb.append(str);
                    String string = sb.toString();
                    int iHashCode2 = str5.hashCode();
                    jSONObject = jSONObject2;
                    if (iHashCode2 != -1325958191) {
                        if (iHashCode2 != -891985903) {
                            if (iHashCode2 != 104431) {
                                if (iHashCode2 == 3029738 && str5.equals("bool")) {
                                    linkedHashMap2.put(string, Boolean.valueOf(jSONArrayOptJSONArray.optBoolean(i)));
                                }
                            } else if (str5.equals("int")) {
                                linkedHashMap2.put(string, Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                            }
                        } else if (str5.equals("string")) {
                            String strOptString2 = jSONArrayOptJSONArray.optString(i);
                            wh.p.f(strOptString2, "optString(...)");
                            linkedHashMap2.put(string, strOptString2);
                        }
                    } else if (str5.equals("double")) {
                        linkedHashMap2.put(string, Double.valueOf(jSONArrayOptJSONArray.optDouble(i)));
                    }
                    i++;
                    jSONObject2 = jSONObject;
                }
            }
        }
        return linkedHashMap2;
    }

    public static final void b(JSONObject jSONObject) {
        wh.p.g(jSONObject, "$this_saveSignalsToPersistentCache");
        Context contextD = Kb.d();
        if (contextD != null) {
            a.getClass();
            if (c == null) {
                c = new U9(contextD, "pub_signals_store");
            }
            U9 u9 = c;
            if (u9 == null) {
                wh.p.y("prefDao");
                u9 = null;
            }
            String string = jSONObject.toString();
            wh.p.f(string, "toString(...)");
            u9.a("saved_signals", string);
            d.a();
            I6.a((byte) 2, "PubSignalsStore", "Publisher Signals saved successfully.");
        }
    }

    public static final void a(Context context) {
        wh.p.g(context, "$context");
        try {
            a.getClass();
            if (c == null) {
                c = new U9(context, "pub_signals_store");
            }
            U9 u9 = c;
            if (u9 == null) {
                wh.p.y("prefDao");
                u9 = null;
            }
            u9.c("saved_signals");
            d.a();
        } catch (Exception e) {
            I6.a((byte) 1, "PubSignalsStore", "Publisher signals could not be reset.");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public static LinkedHashMap a(LinkedHashMap linkedHashMap, SignalsConfig.PublisherConfig publisherConfig) {
        Object objA;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.putAll(linkedHashMap);
        for (Map.Entry entry : publisherConfig.getGeneralKeys().entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Object obj = linkedHashMap.get(str);
            if (obj != null && (objA = a(obj, str2)) != null) {
                linkedHashMap3.remove(str);
                linkedHashMap2.put(str, objA);
            }
        }
        for (Map.Entry entry2 : publisherConfig.getAdSpecificKeys().entrySet()) {
            String str3 = (String) entry2.getKey();
            String str4 = (String) entry2.getValue();
            String str5 = str3 + "_ban";
            String str6 = str3 + "_int";
            String str7 = str3 + "_rew";
            String str8 = str3 + "_nat";
            Object obj2 = linkedHashMap.get(str5);
            Object objA2 = obj2 != null ? a(obj2, str4) : null;
            Object obj3 = linkedHashMap.get(str6);
            Object objA3 = obj3 != null ? a(obj3, str4) : null;
            Object obj4 = linkedHashMap.get(str7);
            Object objA4 = obj4 != null ? a(obj4, str4) : null;
            Object obj5 = linkedHashMap.get(str8);
            Object objA5 = obj5 != null ? a(obj5, str4) : null;
            if (objA2 != null || objA3 != null || objA4 != null || objA5 != null) {
                if (objA2 != null) {
                    linkedHashMap3.remove(str5);
                }
                if (objA3 != null) {
                    linkedHashMap3.remove(str6);
                }
                if (objA4 != null) {
                    linkedHashMap3.remove(str7);
                }
                if (objA5 != null) {
                    linkedHashMap3.remove(str8);
                }
                JSONArray jSONArray = new JSONArray();
                if (objA2 == null) {
                    objA2 = a(str4);
                }
                JSONArray jSONArrayPut = jSONArray.put(objA2);
                if (objA3 == null) {
                    objA3 = a(str4);
                }
                JSONArray jSONArrayPut2 = jSONArrayPut.put(objA3);
                if (objA4 == null) {
                    objA4 = a(str4);
                }
                JSONArray jSONArrayPut3 = jSONArrayPut2.put(objA4);
                if (objA5 == null) {
                    objA5 = a(str4);
                }
                JSONArray jSONArrayPut4 = jSONArrayPut3.put(objA5);
                wh.p.f(jSONArrayPut4, "put(...)");
                linkedHashMap2.put(str3, jSONArrayPut4);
            }
        }
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            I6.a((byte) 1, "PubSignalsStore", "Publisher Signal, " + ((String) entry3.getKey()) + com.ironsource.zb.T + entry3.getValue() + " Not supported");
        }
        return linkedHashMap2;
    }

    public static Object a(Object obj, String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1325958191) {
            if (iHashCode != -891985903) {
                if (iHashCode != 104431) {
                    if (iHashCode == 3029738 && str.equals("bool") && (obj instanceof Boolean)) {
                        return (Boolean) obj;
                    }
                } else if (str.equals("int") && (obj instanceof Integer)) {
                    return (Integer) obj;
                }
            } else if (str.equals("string") && (obj instanceof String)) {
                return (String) obj;
            }
        } else if (str.equals("double")) {
            if (obj instanceof Double) {
                return (Double) obj;
            }
            if (obj instanceof Integer) {
                return Double.valueOf(((Number) obj).intValue());
            }
            if (obj instanceof Float) {
                return Double.valueOf(((Number) obj).floatValue());
            }
        }
        return null;
    }

    public static Object a(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1325958191) {
            return !str.equals("double") ? "-1" : Double.valueOf(Double.parseDouble("-1"));
        }
        if (iHashCode == -891985903) {
            str.equals("string");
            return "-1";
        }
        if (iHashCode == 104431) {
            return !str.equals("int") ? "-1" : Integer.valueOf(Integer.parseInt("-1"));
        }
        if (iHashCode != 3029738) {
            return "-1";
        }
        str.equals("bool");
        return "-1";
    }

    public static JSONObject a(LinkedHashMap linkedHashMap) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                jSONObject.put(str, value);
            } else if (value instanceof Integer) {
                jSONObject.put(str, ((Number) value).intValue());
            } else if (value instanceof Boolean) {
                jSONObject.put(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Double) {
                jSONObject.put(str, ((Number) value).doubleValue());
            } else if (value instanceof JSONArray) {
                jSONObject.put(str, value);
            }
        }
        return jSONObject;
    }

    public static void a(JSONObject jSONObject) {
        Kb.a(new z6.j4(jSONObject));
    }

    public static JSONObject a(JSONObject jSONObject, SignalsConfig.PublisherConfig publisherConfig) {
        if (jSONObject.toString().length() <= publisherConfig.getPayloadSize()) {
            return jSONObject;
        }
        I6.a((byte) 1, "PubSignalsStore", "Publisher Signal payload size exceeded.");
        w5 w5Var = w5.a;
        d2 d2Var = new d2(new IllegalStateException("Publisher signals size exceeds the limit"));
        wh.p.g(d2Var, "event");
        w5.d.a(d2Var);
        return null;
    }
}
