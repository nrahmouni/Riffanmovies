package com.inmobi.media;

import java.lang.reflect.Field;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class T5 {
    /* JADX WARN: Code duplicated, block: B:62:0x0188 */
    /* JADX WARN: Code duplicated, block: B:63:0x018a */
    public static boolean a(Object obj, Object obj2) {
        if (!wh.p.b(obj.getClass(), obj2.getClass())) {
            if (wh.p.b(obj.getClass(), Integer.class) && wh.p.b(obj2.getClass(), Long.class)) {
                wh.p.e(obj, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj).intValue();
                wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                if (iIntValue == ((int) ((Long) obj2).longValue())) {
                    return true;
                }
                return false;
            }
            if (wh.p.b(obj.getClass(), Long.class) && wh.p.b(obj2.getClass(), Integer.class)) {
                wh.p.e(obj, "null cannot be cast to non-null type kotlin.Long");
                int iLongValue = (int) ((Long) obj).longValue();
                wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                if (iLongValue == ((Integer) obj2).intValue()) {
                    return true;
                }
                return false;
            }
            if (wh.p.b(obj.getClass(), Integer.class) && wh.p.b(obj2.getClass(), Byte.class)) {
                wh.p.e(obj, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue2 = ((Integer) obj).intValue();
                wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Byte");
                if (iIntValue2 == ((Byte) obj2).byteValue()) {
                    return true;
                }
                return false;
            }
            if (!wh.p.b(obj.getClass(), Byte.class) || !wh.p.b(obj2.getClass(), Integer.class)) {
                return wh.p.b(obj, obj2);
            }
            wh.p.e(obj, "null cannot be cast to non-null type kotlin.Byte");
            byte bByteValue = ((Byte) obj).byteValue();
            wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Int");
            if (bByteValue == ((Integer) obj2).intValue()) {
                return true;
            }
            return false;
        }
        Class<?> cls = obj.getClass();
        if (wh.p.b(cls, Integer.TYPE)) {
            wh.p.e(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue3 = ((Integer) obj).intValue();
            wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Int");
            if (iIntValue3 == ((Integer) obj2).intValue()) {
                return true;
            }
            return false;
        }
        if (wh.p.b(cls, Long.TYPE)) {
            wh.p.e(obj, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj).longValue();
            wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Long");
            if (jLongValue == ((Long) obj2).longValue()) {
                return true;
            }
            return false;
        }
        if (wh.p.b(cls, Boolean.TYPE)) {
            wh.p.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            if (zBooleanValue == ((Boolean) obj2).booleanValue()) {
                return true;
            }
            return false;
        }
        if (wh.p.b(cls, Double.TYPE)) {
            wh.p.e(obj, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) obj).doubleValue();
            wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Double");
            if (dDoubleValue == ((Double) obj2).doubleValue()) {
                return true;
            }
            return false;
        }
        if (wh.p.b(cls, Byte.TYPE)) {
            wh.p.e(obj, "null cannot be cast to non-null type kotlin.Byte");
            byte bByteValue2 = ((Byte) obj).byteValue();
            wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Byte");
            if (bByteValue2 == ((Byte) obj2).byteValue()) {
                return true;
            }
            return false;
        }
        if (!wh.p.b(cls, Short.TYPE)) {
            return wh.p.b(obj, obj2);
        }
        wh.p.e(obj, "null cannot be cast to non-null type kotlin.Short");
        short sShortValue = ((Short) obj).shortValue();
        wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Short");
        if (sShortValue == ((Short) obj2).shortValue()) {
            return true;
        }
        return false;
    }

    public static final boolean b(Class cls) {
        Class cls2 = Integer.TYPE;
        if (!wh.p.b(cls2, cls) && !wh.p.b(cls2, cls)) {
            Class cls3 = Boolean.TYPE;
            if (!wh.p.b(cls3, cls) && !wh.p.b(cls3, cls)) {
                Class cls4 = Double.TYPE;
                if (!wh.p.b(cls4, cls) && !wh.p.b(cls4, cls)) {
                    Class cls5 = Float.TYPE;
                    if (!wh.p.b(cls5, cls) && !wh.p.b(cls5, cls)) {
                        Class cls6 = Long.TYPE;
                        if (!wh.p.b(cls6, cls) && !wh.p.b(cls6, cls) && !wh.p.b(String.class, cls)) {
                            Class cls7 = Byte.TYPE;
                            if (!wh.p.b(cls7, cls) && !wh.p.b(cls7, cls)) {
                                Class cls8 = Short.TYPE;
                                if (!wh.p.b(cls8, cls) && !wh.p.b(cls8, cls)) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public static void b(Object obj, Object obj2) {
        wh.p.g(obj, "copyFrom");
        wh.p.g(obj2, "copyTo");
        Class<?> cls = obj.getClass();
        if (cls.isAssignableFrom(obj2.getClass())) {
            Object objCast = cls.cast(obj2);
            wh.p.f(objCast, "cast(...)");
            Field[] declaredFields = cls.getDeclaredFields();
            wh.p.f(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                try {
                    field.setAccessible(true);
                    field.set(objCast, field.get(obj));
                } catch (IllegalAccessException unused) {
                }
            }
        }
    }

    public static boolean a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray.length() != jSONArray2.length()) {
            return false;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object obj = jSONArray.get(i);
                Object obj2 = jSONArray2.get(i);
                if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
                    if (!a((JSONObject) obj, (JSONObject) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) {
                    if (!a((JSONArray) obj, (JSONArray) obj2)) {
                        return false;
                    }
                } else {
                    wh.p.d(obj);
                    wh.p.d(obj2);
                    if (!a(obj, obj2)) {
                        return false;
                    }
                }
            } catch (JSONException unused) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
        wh.p.g(jSONObject, "json1");
        wh.p.g(jSONObject2, "json2");
        if (jSONObject.length() != jSONObject2.length()) {
            return false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                Object obj2 = jSONObject2.get(next);
                if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
                    if (!a((JSONObject) obj, (JSONObject) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) {
                    if (!a((JSONArray) obj, (JSONArray) obj2)) {
                        return false;
                    }
                } else {
                    wh.p.d(obj);
                    wh.p.d(obj2);
                    if (!a(obj, obj2)) {
                        return false;
                    }
                }
            } catch (JSONException unused) {
            }
        }
        return true;
    }

    public static final boolean a(Class cls) {
        return wh.p.b(Integer.class, cls) || wh.p.b(Boolean.class, cls) || wh.p.b(Double.class, cls) || wh.p.b(Float.class, cls) || wh.p.b(Long.class, cls) || wh.p.b(String.class, cls) || wh.p.b(Byte.class, cls) || wh.p.b(Short.class, cls);
    }

    public static final Object a(JSONArray jSONArray, int i, Class cls) throws JSONException {
        Object objValueOf;
        if (wh.p.b(Integer.TYPE, cls)) {
            objValueOf = Integer.valueOf(jSONArray.getInt(i));
        } else if (wh.p.b(Double.TYPE, cls)) {
            objValueOf = Double.valueOf(jSONArray.getDouble(i));
        } else if (wh.p.b(Float.TYPE, cls)) {
            objValueOf = Float.valueOf((float) jSONArray.getDouble(i));
        } else if (wh.p.b(Long.TYPE, cls)) {
            objValueOf = Long.valueOf(jSONArray.getLong(i));
        } else if (wh.p.b(Byte.TYPE, cls)) {
            objValueOf = Byte.valueOf((byte) jSONArray.getInt(i));
        } else if (wh.p.b(Short.TYPE, cls)) {
            objValueOf = Short.valueOf((short) jSONArray.getInt(i));
        } else {
            objValueOf = jSONArray.get(i);
        }
        wh.p.d(objValueOf);
        return objValueOf;
    }

    public static final Object a(JSONObject jSONObject, String str, Class cls) throws JSONException {
        Object objValueOf;
        if (wh.p.b(Integer.TYPE, cls)) {
            objValueOf = Integer.valueOf(jSONObject.getInt(str));
        } else if (wh.p.b(Double.TYPE, cls)) {
            objValueOf = Double.valueOf(jSONObject.getDouble(str));
        } else if (wh.p.b(Float.TYPE, cls)) {
            objValueOf = Float.valueOf((float) jSONObject.getDouble(str));
        } else if (wh.p.b(Long.TYPE, cls)) {
            objValueOf = Long.valueOf(jSONObject.getLong(str));
        } else if (wh.p.b(Byte.TYPE, cls)) {
            objValueOf = Byte.valueOf((byte) jSONObject.getInt(str));
        } else if (wh.p.b(Short.TYPE, cls)) {
            objValueOf = Short.valueOf((short) jSONObject.getInt(str));
        } else {
            objValueOf = jSONObject.get(str);
        }
        wh.p.d(objValueOf);
        return objValueOf;
    }
}
