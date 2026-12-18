package com.inmobi.media;

import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class U5 {
    public static boolean b;
    public final HashMap a = new HashMap();

    public static final boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
        return T5.a(jSONObject, jSONObject2);
    }

    public static final /* synthetic */ String b() {
        return "U5";
    }

    public static final void a(Object obj, Object obj2) {
        T5.b(obj, obj2);
    }

    public static final void b(boolean z) {
        b = z;
    }

    public final U5 a(ub ubVar, tb tbVar) {
        wh.p.g(ubVar, com.ironsource.a9.h.W);
        wh.p.g(tbVar, "types");
        this.a.put(ubVar, tbVar);
        return this;
    }

    public final JSONObject a(Object obj, Class cls) {
        JSONObject jSONObject;
        try {
            Class superclass = cls.getSuperclass();
            if (superclass == null || wh.p.b(Object.class, superclass)) {
                jSONObject = null;
            } else {
                Class superclass2 = cls.getSuperclass();
                superclass2.getClass();
                wh.p.d(superclass2);
                jSONObject = a(obj, superclass2);
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            Field[] declaredFields = cls.getDeclaredFields();
            wh.p.f(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                field.setAccessible(true);
                if (field.get(obj) == null) {
                    field.getName();
                } else {
                    Class<?> type = field.getType();
                    if (!Modifier.isStatic(field.getModifiers()) && !field.isAnnotationPresent(H4.class)) {
                        wh.p.d(type);
                        if (Modifier.isStatic(cls.getModifiers()) || !wh.p.b(cls.getEnclosingClass(), type)) {
                            String name = field.getName();
                            Class cls2 = Integer.TYPE;
                            if (!wh.p.b(cls2, type) && !wh.p.b(cls2, type) && !wh.p.b(Integer.class, type)) {
                                Class cls3 = Boolean.TYPE;
                                if (!wh.p.b(cls3, type) && !wh.p.b(cls3, type) && !wh.p.b(Boolean.class, type)) {
                                    Class cls4 = Double.TYPE;
                                    if (!wh.p.b(cls4, type) && !wh.p.b(cls4, type) && !wh.p.b(Double.class, type)) {
                                        Class cls5 = Float.TYPE;
                                        if (!wh.p.b(cls5, type) && !wh.p.b(cls5, type) && !wh.p.b(Float.class, type)) {
                                            Class cls6 = Long.TYPE;
                                            if (!wh.p.b(cls6, type) && !wh.p.b(cls6, type) && !wh.p.b(Long.class, type)) {
                                                Class cls7 = Byte.TYPE;
                                                if (!wh.p.b(cls7, type) && !wh.p.b(cls7, type) && !wh.p.b(Byte.class, type)) {
                                                    if (!wh.p.b(String.class, type) && !wh.p.b(JSONObject.class, type) && !wh.p.b(JSONArray.class, type)) {
                                                        Class cls8 = Short.TYPE;
                                                        if (!wh.p.b(cls8, type) && !wh.p.b(cls8, type) && !wh.p.b(Short.class, type)) {
                                                            if (Map.class.isAssignableFrom(type)) {
                                                                HashMap map = this.a;
                                                                wh.p.d(name);
                                                                tb tbVar = (tb) map.get(new ub(name, cls));
                                                                if (tbVar instanceof Q6) {
                                                                    JSONObject jSONObject2 = new JSONObject();
                                                                    Object obj2 = field.get(obj);
                                                                    if (obj2 != null) {
                                                                        Map map2 = (Map) obj2;
                                                                        Q6 q6 = (Q6) tbVar;
                                                                        for (Object obj3 : map2.keySet()) {
                                                                            q6.getClass();
                                                                            wh.p.g(map2, "map");
                                                                            Object objA = map2.get(obj3);
                                                                            if (objA != null) {
                                                                                if (!T5.b(objA.getClass()) && !T5.a(objA.getClass())) {
                                                                                    objA = a(objA, (Class) objA.getClass());
                                                                                }
                                                                                jSONObject2.put(obj3.toString(), objA);
                                                                            }
                                                                        }
                                                                    }
                                                                    jSONObject.put(name, jSONObject2);
                                                                } else {
                                                                    type.getClass();
                                                                }
                                                            } else if (List.class.isAssignableFrom(type)) {
                                                                HashMap map3 = this.a;
                                                                wh.p.d(name);
                                                                Object obj4 = map3.get(new ub(name, cls));
                                                                wh.p.d(obj4);
                                                                if (((tb) obj4) instanceof v6) {
                                                                    JSONArray jSONArray = new JSONArray();
                                                                    Object obj5 = field.get(obj);
                                                                    if (obj5 != null) {
                                                                        for (Object obj6 : (List) obj5) {
                                                                            if (obj6 != null) {
                                                                                Object objA2 = (T5.b(obj6.getClass()) || T5.a(obj6.getClass())) ? obj6 : a(obj6, (Class) obj6.getClass());
                                                                                if (objA2 == null) {
                                                                                    obj6.getClass().toString();
                                                                                } else {
                                                                                    jSONArray.put(objA2);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    jSONObject.put(name, jSONArray);
                                                                } else {
                                                                    type.getClass();
                                                                }
                                                            } else {
                                                                Object obj7 = field.get(obj);
                                                                if (obj7 != null) {
                                                                    jSONObject.put(name, a(obj7, (Class) obj7.getClass()));
                                                                } else {
                                                                    type.getClass();
                                                                }
                                                            }
                                                        } else {
                                                            Object obj8 = field.get(obj);
                                                            wh.p.e(obj8, "null cannot be cast to non-null type kotlin.Short");
                                                            jSONObject.put(name, (Short) obj8);
                                                        }
                                                    } else {
                                                        jSONObject.put(name, field.get(obj));
                                                    }
                                                } else {
                                                    Object obj9 = field.get(obj);
                                                    wh.p.e(obj9, "null cannot be cast to non-null type kotlin.Byte");
                                                    jSONObject.put(name, (Byte) obj9);
                                                }
                                            } else {
                                                Object obj10 = field.get(obj);
                                                wh.p.e(obj10, "null cannot be cast to non-null type kotlin.Long");
                                                jSONObject.put(name, ((Long) obj10).longValue());
                                            }
                                        } else {
                                            Object obj11 = field.get(obj);
                                            wh.p.e(obj11, "null cannot be cast to non-null type kotlin.Float");
                                            jSONObject.put(name, (Float) obj11);
                                        }
                                    } else {
                                        Object obj12 = field.get(obj);
                                        wh.p.e(obj12, "null cannot be cast to non-null type kotlin.Double");
                                        jSONObject.put(name, ((Double) obj12).doubleValue());
                                    }
                                } else {
                                    Object obj13 = field.get(obj);
                                    wh.p.e(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                                    jSONObject.put(name, ((Boolean) obj13).booleanValue());
                                }
                            } else {
                                Object obj14 = field.get(obj);
                                wh.p.e(obj14, "null cannot be cast to non-null type kotlin.Int");
                                jSONObject.put(name, ((Integer) obj14).intValue());
                            }
                        }
                    }
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public final JSONObject a(Object obj) {
        wh.p.g(obj, "obj");
        return a(obj, (Class) obj.getClass());
    }

    public final Object a(JSONObject jSONObject, Class<Object> cls) {
        wh.p.g(jSONObject, "jsonObject");
        wh.p.g(cls, "type");
        return cls.cast(a(jSONObject, cls, null, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.reflect.AccessibleObject, java.lang.reflect.Field] */
    /* JADX WARN: Type inference failed for: r12v17, types: [com.inmobi.media.v6] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v17 */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r21v19 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v20 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final Object a(JSONObject jSONObject, Class cls, Object obj, Object obj2) {
        Exception e;
        ?? r4;
        Object objNewInstance;
        Object objValueOf;
        ?? r21;
        int i;
        boolean z;
        ?? r3 = 0;
        try {
            cls.getClass();
            cls.toString();
            Objects.toString(obj);
            r4 = 1;
            if (obj2 == null) {
                try {
                    Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
                    wh.p.d(declaredConstructors);
                    if (declaredConstructors.length == 0) {
                        objNewInstance = cls.newInstance();
                    } else {
                        Constructor<?> constructor = declaredConstructors[0];
                        constructor.setAccessible(true);
                        int length = constructor.getParameterTypes().length;
                        if (length == 0) {
                            objNewInstance = constructor.newInstance(null);
                        } else {
                            Object[] objArr = new Object[length];
                            Class<?>[] parameterTypes = constructor.getParameterTypes();
                            wh.p.f(parameterTypes, "getParameterTypes(...)");
                            int length2 = parameterTypes.length;
                            int i2 = 0;
                            int i3 = 0;
                            while (i2 < length2) {
                                Class<?> cls2 = parameterTypes[i2];
                                int i4 = i3 + 1;
                                wh.p.d(cls2);
                                if (!wh.p.b(Integer.TYPE, cls2) && !wh.p.b(Long.TYPE, cls2)) {
                                    if (wh.p.b(Boolean.TYPE, cls2)) {
                                        objValueOf = Boolean.FALSE;
                                    } else {
                                        objValueOf = (wh.p.b(Double.TYPE, cls2) || wh.p.b(Float.TYPE, cls2)) ? Double.valueOf(0.0d) : null;
                                    }
                                } else {
                                    objValueOf = 0;
                                }
                                objArr[i3] = objValueOf;
                                i2++;
                                i3 = i4;
                            }
                            objNewInstance = constructor.newInstance(Arrays.copyOf(objArr, length));
                        }
                    }
                } catch (Exception unused) {
                    cls.toString();
                    return null;
                }
            } else {
                objNewInstance = obj2;
            }
            if (cls.getSuperclass() != null) {
                Class superclass = cls.getSuperclass();
                superclass.getClass();
                wh.p.d(superclass);
                objNewInstance = a(jSONObject, superclass, obj, objNewInstance);
            }
            Field[] declaredFields = cls.getDeclaredFields();
            wh.p.f(declaredFields, "getDeclaredFields(...)");
            int length3 = declaredFields.length;
            int i5 = 0;
            ?? r7 = declaredFields;
            while (i5 < length3) {
                ?? r10 = r7[i5];
                r10.setAccessible(r4);
                String name = r10.getName();
                try {
                    if (wh.p.b(name, "shadow$_klass_") || Modifier.isStatic(r10.getModifiers()) || r10.isAnnotationPresent(H4.class)) {
                        r4 = r3;
                        r21 = r7;
                        i = length3;
                    } else if (jSONObject.has(name) && !jSONObject.isNull(name)) {
                        Class<?> type = r10.getType();
                        Class<?> cls3 = Integer.TYPE;
                        if (!wh.p.b(cls3, type) && !wh.p.b(cls3, type) && !wh.p.b(Integer.class, type)) {
                            Class cls4 = Boolean.TYPE;
                            if (!wh.p.b(cls4, type) && !wh.p.b(cls4, type) && !wh.p.b(Boolean.class, type)) {
                                Class<?> cls5 = Double.TYPE;
                                if (!wh.p.b(cls5, type) && !wh.p.b(cls5, type) && !wh.p.b(Double.class, type)) {
                                    Class<?> cls6 = Float.TYPE;
                                    if (!wh.p.b(cls6, type) && !wh.p.b(cls6, type) && !wh.p.b(Float.class, type)) {
                                        Class<?> cls7 = Long.TYPE;
                                        if (!wh.p.b(cls7, type) && !wh.p.b(cls7, type) && !wh.p.b(Long.class, type)) {
                                            Class<?> cls8 = Byte.TYPE;
                                            if (!wh.p.b(cls8, type) && !wh.p.b(cls8, type) && !wh.p.b(Byte.class, type)) {
                                                if (wh.p.b(String.class, type)) {
                                                    r10.set(objNewInstance, jSONObject.getString(name));
                                                } else {
                                                    Class<?> cls9 = Short.TYPE;
                                                    if (!wh.p.b(cls9, type) && !wh.p.b(cls9, type) && !wh.p.b(Short.class, type)) {
                                                        if (wh.p.b(JSONObject.class, type)) {
                                                            wh.p.d(r10);
                                                            JSONObject jSONObject2 = jSONObject.getJSONObject(r10.getName());
                                                            JSONObject jSONObject3 = new JSONObject();
                                                            wh.p.g(r10, "<this>");
                                                            if (jSONObject2 == null) {
                                                                jSONObject2 = jSONObject3;
                                                            }
                                                            r10.set(objNewInstance, jSONObject2);
                                                        } else if (wh.p.b(JSONArray.class, type)) {
                                                            r10.set(objNewInstance, jSONObject.getJSONArray(name));
                                                        } else {
                                                            try {
                                                                if (Map.class.isAssignableFrom(type)) {
                                                                    HashMap map = this.a;
                                                                    wh.p.d(name);
                                                                    tb tbVar = (tb) map.get(new ub(name, cls));
                                                                    if (tbVar instanceof Q6) {
                                                                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(name);
                                                                        Q6 q6 = (Q6) tbVar;
                                                                        if (jSONObjectOptJSONObject != null) {
                                                                            jSONObjectOptJSONObject.toString();
                                                                            Map map2 = (Map) ((Q6) tbVar).a().construct();
                                                                            wh.p.e(map2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Any, kotlin.Any?>");
                                                                            Map mapC = wh.w.c(map2);
                                                                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                                                            ?? r8 = r7;
                                                                            while (itKeys.hasNext()) {
                                                                                String next = itKeys.next();
                                                                                wh.p.d(next);
                                                                                ?? r22 = r8;
                                                                                Object objA = T5.a(jSONObjectOptJSONObject, next, ((Q6) tbVar).b);
                                                                                int i6 = length3;
                                                                                if (T5.b(((Q6) tbVar).b)) {
                                                                                    objA = ((Q6) tbVar).b.cast(objA);
                                                                                } else if (!T5.a(((Q6) tbVar).b)) {
                                                                                    JSONObject jSONObject4 = jSONObjectOptJSONObject.getJSONObject(next);
                                                                                    wh.p.f(jSONObject4, "getJSONObject(...)");
                                                                                    Class<Object> cls10 = q6.b;
                                                                                    wh.p.e(cls10, "null cannot be cast to non-null type java.lang.Class<T of com.inmobi.commons.utils.json.JSONConverter>");
                                                                                    objA = a(jSONObject4, cls10);
                                                                                }
                                                                                q6.getClass();
                                                                                wh.p.g(mapC, "map");
                                                                                mapC.put(next, objA);
                                                                                r8 = r22;
                                                                                length3 = i6;
                                                                            }
                                                                            r21 = r8;
                                                                            i = length3;
                                                                            r10.set(objNewInstance, mapC);
                                                                        } else {
                                                                            r21 = r7;
                                                                            i = length3;
                                                                            r4 = r3;
                                                                        }
                                                                    } else {
                                                                        r21 = r7;
                                                                        i = length3;
                                                                        type.getClass();
                                                                    }
                                                                    r4 = 0;
                                                                } else {
                                                                    r21 = r7;
                                                                    i = length3;
                                                                    if (List.class.isAssignableFrom(type)) {
                                                                        HashMap map3 = this.a;
                                                                        wh.p.d(name);
                                                                        tb tbVar2 = (tb) map3.get(new ub(name, cls));
                                                                        r21 = r21;
                                                                        if (tbVar2 instanceof v6) {
                                                                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(name);
                                                                            r21 = r21;
                                                                            if (jSONArrayOptJSONArray != null) {
                                                                                List listB = ((v6) tbVar2).b();
                                                                                wh.p.e(listB, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
                                                                                List listB2 = wh.w.b(listB);
                                                                                int length4 = jSONArrayOptJSONArray.length();
                                                                                for (int i7 = 0; i7 < length4; i7++) {
                                                                                    Object objA2 = T5.a(jSONArrayOptJSONArray, i7, ((v6) tbVar2).c());
                                                                                    if (T5.b(objA2.getClass())) {
                                                                                        objA2 = ((v6) tbVar2).c().cast(objA2);
                                                                                    } else if (!T5.a(objA2.getClass())) {
                                                                                        JSONObject jSONObject5 = jSONArrayOptJSONArray.getJSONObject(i7);
                                                                                        wh.p.f(jSONObject5, "getJSONObject(...)");
                                                                                        Class<Object> clsC = ((v6) tbVar2).c();
                                                                                        wh.p.e(clsC, "null cannot be cast to non-null type java.lang.Class<T of com.inmobi.commons.utils.json.JSONConverter>");
                                                                                        objA2 = a(jSONObject5, clsC);
                                                                                    }
                                                                                    if (objA2 != null) {
                                                                                        listB2.add(objA2);
                                                                                    }
                                                                                }
                                                                                r10.set(objNewInstance, listB2);
                                                                                r21 = r21;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(name);
                                                                        r21 = r21;
                                                                        if (jSONObjectOptJSONObject2 != null) {
                                                                            Objects.toString(objNewInstance);
                                                                            wh.p.d(type);
                                                                            r4 = 0;
                                                                            r10.set(objNewInstance, a(jSONObjectOptJSONObject2, type, objNewInstance, null));
                                                                        }
                                                                    }
                                                                    r4 = 0;
                                                                }
                                                            } catch (Exception e2) {
                                                                e = e2;
                                                                r4 = 0;
                                                                Log.getStackTraceString(e);
                                                                return r4;
                                                            }
                                                        }
                                                    } else {
                                                        r4 = r3;
                                                        r21 = r7;
                                                        i = length3;
                                                        wh.p.d(r10);
                                                        short s = (short) jSONObject.getInt(r10.getName());
                                                        try {
                                                            if (r10.getType() == cls9) {
                                                                r10.getName();
                                                                r10.setShort(objNewInstance, s);
                                                            } else {
                                                                r10.getName();
                                                                r10.set(objNewInstance, Short.valueOf(s));
                                                            }
                                                        } catch (Exception unused2) {
                                                            r10.getName();
                                                        }
                                                    }
                                                }
                                                r4 = r3;
                                                r21 = r7;
                                                i = length3;
                                            } else {
                                                r4 = r3;
                                                r21 = r7;
                                                i = length3;
                                                wh.p.d(r10);
                                                byte b2 = (byte) jSONObject.getInt(r10.getName());
                                                try {
                                                    if (r10.getType() == cls8) {
                                                        r10.getName();
                                                        r10.setByte(objNewInstance, b2);
                                                    } else {
                                                        r10.getName();
                                                        r10.set(objNewInstance, Byte.valueOf(b2));
                                                    }
                                                } catch (Exception unused3) {
                                                    r10.getName();
                                                }
                                            }
                                        } else {
                                            r4 = r3;
                                            r21 = r7;
                                            i = length3;
                                            wh.p.d(r10);
                                            long j = jSONObject.getLong(r10.getName());
                                            try {
                                                if (r10.getType() == cls7) {
                                                    r10.getName();
                                                    r10.setLong(objNewInstance, j);
                                                } else {
                                                    r10.getName();
                                                    r10.set(objNewInstance, Long.valueOf(j));
                                                }
                                            } catch (Exception unused4) {
                                                r10.getName();
                                            }
                                        }
                                    } else {
                                        r4 = r3;
                                        r21 = r7;
                                        i = length3;
                                        wh.p.d(r10);
                                        float f = (float) jSONObject.getDouble(r10.getName());
                                        try {
                                            if (r10.getType() == cls6) {
                                                r10.getName();
                                                r10.setFloat(objNewInstance, f);
                                            } else {
                                                r10.getName();
                                                r10.set(objNewInstance, Float.valueOf(f));
                                            }
                                        } catch (Exception unused5) {
                                            r10.getName();
                                        }
                                    }
                                } else {
                                    r4 = r3;
                                    r21 = r7;
                                    i = length3;
                                    wh.p.d(r10);
                                    double d = jSONObject.getDouble(r10.getName());
                                    try {
                                        if (r10.getType() == cls5) {
                                            r10.getName();
                                            r10.setDouble(objNewInstance, d);
                                        } else {
                                            r10.getName();
                                            r10.set(objNewInstance, Double.valueOf(d));
                                        }
                                    } catch (Exception unused6) {
                                        r10.getName();
                                    }
                                }
                            } else {
                                r4 = r3;
                                r21 = r7;
                                i = length3;
                                wh.p.d(r10);
                                String name2 = r10.getName();
                                try {
                                    z = jSONObject.getBoolean(name2);
                                } catch (JSONException unused7) {
                                    z = jSONObject.getInt(name2) != 0;
                                }
                                Boolean boolValueOf = Boolean.valueOf(z);
                                try {
                                    if (r10.getType() == Boolean.TYPE) {
                                        r10.setBoolean(objNewInstance, z);
                                    } else {
                                        r10.set(objNewInstance, boolValueOf);
                                    }
                                } catch (Exception unused8) {
                                    r10.getName();
                                }
                            }
                        } else {
                            r4 = r3;
                            r21 = r7;
                            i = length3;
                            wh.p.d(r10);
                            int i9 = jSONObject.getInt(r10.getName());
                            try {
                                if (r10.getType() == cls3) {
                                    r10.getName();
                                    r10.setInt(objNewInstance, i9);
                                } else {
                                    r10.getName();
                                    r10.set(objNewInstance, Integer.valueOf(i9));
                                }
                            } catch (Exception unused9) {
                                r10.getName();
                            }
                        }
                    } else {
                        r4 = r3;
                        r21 = r7;
                        i = length3;
                        if (r10.isAnnotationPresent(q9.class)) {
                            throw new JSONException("NonNullable field " + name + " is not present or null in the JSONObject");
                        }
                    }
                    i5++;
                    r7 = r21;
                    r3 = r4;
                    length3 = i;
                    r4 = 1;
                } catch (Exception e3) {
                    e = e3;
                    Log.getStackTraceString(e);
                    return r4;
                }
            }
            return objNewInstance;
        } catch (Exception e4) {
            e = e4;
            r4 = 0;
        }
    }
}
