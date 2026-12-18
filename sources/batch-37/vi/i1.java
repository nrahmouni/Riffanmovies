package vi;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.internal.EnumSerializer;

/* JADX INFO: compiled from: Platform.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i1 {
    public static final Object a(Class<?> cls) {
        try {
            Field declaredField = cls.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <T> ri.b<T> b(di.c<T> cVar) {
        wh.p.g(cVar, "<this>");
        return c(cVar, new ri.b[0]);
    }

    public static final <T> ri.b<T> c(di.c<T> cVar, ri.b<Object>... bVarArr) {
        wh.p.g(cVar, "<this>");
        wh.p.g(bVarArr, "args");
        return d(uh.a.a(cVar), (ri.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
    }

    public static final <T> ri.b<T> d(Class<T> cls, ri.b<Object>... bVarArr) throws IllegalAccessException, InvocationTargetException {
        ri.b<T> bVar;
        Field field;
        ri.b<T> bVarG;
        wh.p.g(cls, "<this>");
        wh.p.g(bVarArr, "args");
        if (cls.isEnum() && j(cls)) {
            return e(cls);
        }
        if (cls.isInterface() && (bVarG = g(cls)) != null) {
            return bVarG;
        }
        ri.b<T> bVarH = h(cls, (ri.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
        if (bVarH != null) {
            return bVarH;
        }
        ri.b<T> bVarF = f(cls);
        if (bVarF != null) {
            return bVarF;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            wh.p.f(declaredClasses, "declaredClasses");
            int length = declaredClasses.length;
            int i = 0;
            Class<?> cls2 = null;
            boolean z = false;
            while (true) {
                if (i >= length) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                Class<?> cls3 = declaredClasses[i];
                if (wh.p.b(cls3.getSimpleName(), "$serializer")) {
                    if (!z) {
                        z = true;
                        cls2 = cls3;
                    }
                }
                i++;
                cls2 = null;
                break;
            }
            Class<?> cls4 = cls2;
            Object obj = (cls4 == null || (field = cls4.getField("INSTANCE")) == null) ? null : field.get(null);
            if (obj instanceof ri.b) {
                bVar = (ri.b) obj;
            } else {
                bVar = null;
            }
        } catch (NoSuchFieldException unused) {
        }
        if (bVar != null) {
            return bVar;
        }
        if (k(cls)) {
            return new PolymorphicSerializer(uh.a.c(cls));
        }
        return null;
    }

    public static final <T> ri.b<T> g(Class<T> cls) {
        ri.f fVar = (ri.f) cls.getAnnotation(ri.f.class);
        if (fVar == null || wh.p.b(wh.s.b(fVar.with()), wh.s.b(PolymorphicSerializer.class))) {
            return new PolymorphicSerializer(uh.a.c(cls));
        }
        return null;
    }

    public static final boolean i(Object obj, di.c<?> cVar) {
        wh.p.g(obj, "<this>");
        wh.p.g(cVar, "kclass");
        return uh.a.b(cVar).isInstance(obj);
    }

    public static final <T> boolean j(Class<T> cls) {
        return cls.getAnnotation(ri.f.class) == null && cls.getAnnotation(ri.c.class) == null;
    }

    public static final <T> boolean k(Class<T> cls) {
        if (cls.getAnnotation(ri.c.class) != null) {
            return true;
        }
        ri.f fVar = (ri.f) cls.getAnnotation(ri.f.class);
        return fVar != null && wh.p.b(wh.s.b(fVar.with()), wh.s.b(PolymorphicSerializer.class));
    }

    public static final boolean l(di.c<Object> cVar) {
        wh.p.g(cVar, "rootClass");
        return uh.a.a(cVar).isArray();
    }

    public static final Void m(di.c<?> cVar) {
        wh.p.g(cVar, "<this>");
        j1.d(cVar);
        throw new KotlinNothingValueException();
    }

    public static final <T, E extends T> E[] n(ArrayList<E> arrayList, di.c<T> cVar) {
        wh.p.g(arrayList, "<this>");
        wh.p.g(cVar, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) uh.a.a(cVar), arrayList.size());
        wh.p.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        E[] eArr = (E[]) arrayList.toArray((Object[]) objNewInstance);
        wh.p.f(eArr, "toArray(java.lang.reflec….java, size) as Array<E>)");
        return eArr;
    }

    public static final <T> ri.b<T> e(Class<T> cls) {
        T[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        wh.p.f(canonicalName, "canonicalName");
        wh.p.e(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
        return new EnumSerializer(canonicalName, (Enum[]) enumConstants);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0089 */
    public static final <T> ri.b<T> f(Class<T> cls) throws IllegalAccessException, InvocationTargetException {
        boolean z;
        boolean z3;
        boolean z4;
        Field[] declaredFields = cls.getDeclaredFields();
        wh.p.f(declaredFields, "declaredFields");
        int length = declaredFields.length;
        int i = 0;
        boolean z5 = false;
        Field field = null;
        while (true) {
            if (i < length) {
                Field field2 = declaredFields[i];
                if (wh.p.b(field2.getName(), "INSTANCE") && wh.p.b(field2.getType(), cls) && Modifier.isStatic(field2.getModifiers())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    if (!z5) {
                        z5 = true;
                        field = field2;
                    }
                }
                i++;
            } else {
                if (!z5) {
                    break;
                }
                break;
            }
            field = null;
            break;
        }
        Field field3 = field;
        if (field3 == null) {
            return null;
        }
        Object obj = field3.get(null);
        Method[] methods = cls.getMethods();
        wh.p.f(methods, "methods");
        int length2 = methods.length;
        int i2 = 0;
        boolean z7 = false;
        Method method = null;
        while (true) {
            if (i2 < length2) {
                Method method2 = methods[i2];
                if (wh.p.b(method2.getName(), "serializer")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    wh.p.f(parameterTypes, "it.parameterTypes");
                    if (parameterTypes.length == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3 && wh.p.b(method2.getReturnType(), ri.b.class)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    if (!z7) {
                        z7 = true;
                        method = method2;
                    }
                }
                i2++;
            } else {
                if (!z7) {
                    break;
                }
                break;
            }
            method = null;
            break;
        }
        Method method3 = method;
        if (method3 == null) {
            return null;
        }
        Object objInvoke = method3.invoke(obj, new Object[0]);
        if (!(objInvoke instanceof ri.b)) {
            return null;
        }
        return (ri.b) objInvoke;
    }

    public static final <T> ri.b<T> h(Class<?> cls, ri.b<Object>... bVarArr) throws IllegalAccessException, InvocationTargetException {
        boolean z;
        Class[] clsArr;
        Object objA = a(cls);
        if (objA == null) {
            return null;
        }
        try {
            if (bVarArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                clsArr = new Class[0];
            } else {
                int length = bVarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = ri.b.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = objA.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(objA, Arrays.copyOf(bVarArr, bVarArr.length));
            if (!(objInvoke instanceof ri.b)) {
                return null;
            }
            return (ri.b) objInvoke;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                String message = cause.getMessage();
                if (message == null) {
                    message = e.getMessage();
                }
                throw new InvocationTargetException(cause, message);
            }
            throw e;
        }
    }
}
