package io.bidmachine.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import wh.p;

/* JADX INFO: compiled from: ReflectionUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ReflectionUtilsKt {
    public static final Object findAndInvokeMethod(Class<?> cls, String str, Class<?>[] clsArr, Object[] objArr, Object obj) {
        p.g(cls, "<this>");
        p.g(str, "methodName");
        p.g(clsArr, "parameterTypes");
        p.g(objArr, "parameterObjects");
        try {
            return invokeMethod(cls, str, clsArr, objArr, obj);
        } catch (Throwable unused) {
            Class<? super Object> superclass = cls.getSuperclass();
            if (superclass != null) {
                return findAndInvokeMethod(superclass, str, clsArr, objArr, obj);
            }
            return null;
        }
    }

    public static final boolean findAndSetValue(Class<?> cls, String str, Object obj, Object obj2) {
        p.g(cls, "<this>");
        p.g(str, "fieldName");
        Field fieldFindField = findField(cls, str);
        return fieldFindField != null && setSafely(fieldFindField, obj2, obj);
    }

    public static final Field findField(Class<?> cls, String str) {
        Field fieldPeekField;
        p.g(cls, "<this>");
        p.g(str, "fieldName");
        try {
            fieldPeekField = peekField(cls, str);
        } catch (Throwable unused) {
            fieldPeekField = null;
        }
        if (fieldPeekField != null) {
            return fieldPeekField;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            return findField((Class<?>) superclass, str);
        }
        return null;
    }

    public static final Object findValue(Class<?> cls, String str, Object obj) {
        p.g(cls, "<this>");
        p.g(str, "fieldName");
        Field fieldFindField = findField(cls, str);
        if (fieldFindField != null) {
            return getSafely(fieldFindField, obj);
        }
        return null;
    }

    public static /* synthetic */ Object findAndInvokeMethod$default(Class cls, String str, Class[] clsArr, Object[] objArr, Object obj, int i, Object obj2) {
        if ((i & 8) != 0) {
            obj = null;
        }
        return findAndInvokeMethod(cls, str, clsArr, objArr, obj);
    }

    public static final boolean findAndSetValue(Object obj, String str, Object obj2) {
        p.g(obj, "<this>");
        p.g(str, "fieldName");
        return findAndSetValue(obj.getClass(), str, obj2, obj);
    }

    public static /* synthetic */ boolean findAndSetValue$default(Class cls, String str, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 4) != 0) {
            obj2 = null;
        }
        return findAndSetValue(cls, str, obj, obj2);
    }

    public static final boolean findAndSetValueByPath(Object obj, String[] strArr, Object obj2) {
        p.g(obj, "<this>");
        p.g(strArr, "path");
        if (strArr.length == 0) {
            return false;
        }
        Field fieldFindField = null;
        for (String str : strArr) {
            fieldFindField = findField(obj, str);
            if (fieldFindField == null || (obj = getSafely(fieldFindField, obj)) == null) {
                return false;
            }
        }
        return fieldFindField != null && setSafely(fieldFindField, obj, obj2);
    }

    public static final Object findValue(Object obj, String str) {
        p.g(obj, "<this>");
        p.g(str, "fieldName");
        return findValue(obj.getClass(), str, obj);
    }

    public static /* synthetic */ Object findValue$default(Class cls, String str, Object obj, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        return findValue(cls, str, obj);
    }

    public static final Object findValueByPath(Object obj, String[] strArr) {
        p.g(obj, "<this>");
        p.g(strArr, "path");
        if (strArr.length == 0) {
            return null;
        }
        for (String str : strArr) {
            obj = findValue(obj, str);
            if (obj == null) {
                return null;
            }
        }
        return obj;
    }

    public static final Object getSafely(Field field, Object obj) {
        p.g(field, "<this>");
        try {
            return field.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final Object getValue(Class<?> cls, String str, Object obj) throws NoSuchFieldException, SecurityException {
        p.g(cls, "<this>");
        p.g(str, "fieldName");
        return getSafely(peekField(cls, str), obj);
    }

    public static /* synthetic */ Object getValue$default(Class cls, String str, Object obj, int i, Object obj2) throws NoSuchFieldException, SecurityException {
        if ((i & 2) != 0) {
            obj = null;
        }
        return getValue(cls, str, obj);
    }

    public static final Object invokeMethod(Class<?> cls, String str, Class<?>[] clsArr, Object[] objArr, Object obj) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        p.g(cls, "<this>");
        p.g(str, "methodName");
        p.g(clsArr, "parameterTypes");
        p.g(objArr, "parameterObjects");
        Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }

    public static /* synthetic */ Object invokeMethod$default(Class cls, String str, Class[] clsArr, Object[] objArr, Object obj, int i, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if ((i & 8) != 0) {
            obj = null;
        }
        return invokeMethod(cls, str, clsArr, objArr, obj);
    }

    public static final Field peekField(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        p.g(cls, "<this>");
        p.g(str, "fieldName");
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        p.f(declaredField, "getDeclaredField(fieldNa…isAccessible = true\n    }");
        return declaredField;
    }

    public static final boolean setSafely(Field field, Object obj, Object obj2) {
        Boolean bool;
        p.g(field, "<this>");
        try {
            field.set(obj, obj2);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return p.b(bool, Boolean.TRUE);
    }

    public static final boolean setValue(Class<?> cls, String str, Object obj, Object obj2) throws NoSuchFieldException, SecurityException {
        p.g(cls, "<this>");
        p.g(str, "fieldName");
        return setSafely(peekField(cls, str), obj2, obj);
    }

    public static /* synthetic */ boolean setValue$default(Class cls, String str, Object obj, Object obj2, int i, Object obj3) throws NoSuchFieldException, SecurityException {
        if ((i & 4) != 0) {
            obj2 = null;
        }
        return setValue(cls, str, obj, obj2);
    }

    public static final Object findAndInvokeMethod(Object obj, String str, Class<?>[] clsArr, Object[] objArr) {
        p.g(obj, "<this>");
        p.g(str, "methodName");
        p.g(clsArr, "parameterTypes");
        p.g(objArr, "parameterObjects");
        return findAndInvokeMethod(obj.getClass(), str, clsArr, objArr, obj);
    }

    public static final Field findField(Object obj, String str) {
        p.g(obj, "<this>");
        p.g(str, "fieldName");
        return findField(obj.getClass(), str);
    }
}
