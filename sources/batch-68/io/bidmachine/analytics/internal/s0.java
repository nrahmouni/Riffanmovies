package io.bidmachine.analytics.internal;

import android.content.Context;
import android.os.Bundle;
import android.util.Base64;
import java.io.Closeable;
import java.io.Flushable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class s0 {
    public static final Object a(Closeable closeable) {
        try {
            Result.a aVar = Result.Companion;
            closeable.close();
            return Result.constructor-impl(ih.s.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }

    public static final String b(String str) {
        return a(d(str));
    }

    public static final String a(String str) {
        return new String(Base64.decode(str, 2), fi.c.b);
    }

    public static final byte[] b(byte[] bArr, String str) {
        return a(bArr, str.getBytes(fi.c.b));
    }

    public static final String c(String str) {
        return Base64.encodeToString(str.getBytes(fi.c.b), 2);
    }

    public static final Object a(Flushable flushable) {
        try {
            Result.a aVar = Result.Companion;
            flushable.flush();
            return Result.constructor-impl(ih.s.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }

    public static final String d(String str) {
        if (str.length() == 0) {
            return str;
        }
        int iI0 = fi.b0.i0(str, "=", 0, false, 6, null);
        if (iI0 == -1) {
            return fi.d0.i1(str).toString();
        }
        return fi.d0.i1(str.substring(0, iI0)).toString() + str.substring(iI0);
    }

    public static final boolean a(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public static final JSONArray a(List<?> list) {
        JSONArray jSONArray = new JSONArray();
        for (Object objA : list) {
            if (objA instanceof List) {
                objA = a((List<?>) objA);
            } else if (objA instanceof Map) {
                objA = a((Map<?, ?>) objA);
            }
            jSONArray.put(objA);
        }
        return jSONArray;
    }

    public static final JSONObject a(Map<?, ?> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            try {
                Result.a aVar = Result.Companion;
                String strValueOf = String.valueOf(key);
                if (strValueOf.length() != 0 && value != null) {
                    if (value instanceof List) {
                        value = a((List<?>) value);
                    } else if (value instanceof Map) {
                        value = a((Map<?, ?>) value);
                    }
                    jSONObject.put(strValueOf, value);
                }
                Result.constructor-impl(ih.s.a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                Result.constructor-impl(kotlin.c.a(th));
            }
        }
        return jSONObject;
    }

    private static final Object a(Object obj) {
        if (wh.p.b(obj, JSONObject.NULL)) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return a((JSONObject) obj);
        }
        return obj instanceof JSONArray ? a((JSONArray) obj) : obj;
    }

    public static final List<Object> a(JSONArray jSONArray) {
        ci.g gVarK = ci.i.k(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = gVarK.iterator();
        while (it.hasNext()) {
            Object objA = a(jSONArray.get(((jh.g0) it).nextInt()));
            if (objA != null) {
                arrayList.add(objA);
            }
        }
        return arrayList;
    }

    public static final Map<String, Object> a(Bundle bundle) {
        short sShortValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            Object objA = bundle.get(str);
            if (!(objA instanceof Boolean)) {
                if (objA instanceof Byte) {
                    sShortValue = ((Number) objA).byteValue();
                } else if (!(objA instanceof Character) && !(objA instanceof Double) && !(objA instanceof Float) && !(objA instanceof Integer) && !(objA instanceof Long)) {
                    if (objA instanceof Short) {
                        sShortValue = ((Number) objA).shortValue();
                    } else if (!(objA instanceof String)) {
                        objA = objA instanceof Bundle ? a((Bundle) objA) : (!(objA instanceof CharSequence) && objA == null) ? null : objA.toString();
                    }
                }
                objA = Integer.valueOf(sShortValue);
            }
            if (objA != null) {
                linkedHashMap.put(str, objA);
            }
        }
        return linkedHashMap;
    }

    public static final Map<String, Object> a(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : ei.n.e(jSONObject.keys())) {
            Object objA = a(jSONObject.get(str));
            if (objA != null) {
                linkedHashMap.put(str, objA);
            }
        }
        return linkedHashMap;
    }

    public static final String a(Throwable th) {
        String message = th.getMessage();
        if (message != null) {
            String str = th.getClass().getName() + ": " + message;
            if (str != null) {
                return str;
            }
        }
        return th.getClass().getName();
    }

    public static final byte[] a(byte[] bArr, String str) {
        return a(bArr, str.getBytes(fi.c.b));
    }

    private static final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            bArr3[i] = (byte) (bArr[i] ^ bArr2[i % bArr2.length]);
        }
        return bArr3;
    }
}
