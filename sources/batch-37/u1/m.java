package u1;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import wh.p;

/* JADX INFO: compiled from: InAppPurchaseUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class m {
    public static final m a = new m();

    public static final Class<?> a(String str) {
        if (g2.a.d(m.class)) {
            return null;
        }
        try {
            p.g(str, "className");
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th2) {
            g2.a.b(th2, m.class);
            return null;
        }
    }

    public static final Class<?> b(Context context, String str) {
        if (g2.a.d(m.class)) {
            return null;
        }
        try {
            p.g(context, "context");
            p.g(str, "className");
            try {
                return context.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th2) {
            g2.a.b(th2, m.class);
            return null;
        }
    }

    public static final Method c(Class<?> cls, String str, Class<?>... clsArr) {
        if (g2.a.d(m.class)) {
            return null;
        }
        try {
            p.g(cls, "clazz");
            p.g(str, "methodName");
            p.g(clsArr, "args");
            try {
                return cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th2) {
            g2.a.b(th2, m.class);
            return null;
        }
    }

    public static final Method d(Class<?> cls, String str, Class<?>... clsArr) {
        if (g2.a.d(m.class)) {
            return null;
        }
        try {
            p.g(cls, "clazz");
            p.g(str, "methodName");
            p.g(clsArr, "args");
            try {
                return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th2) {
            g2.a.b(th2, m.class);
            return null;
        }
    }

    public static final Object e(Class<?> cls, Method method, Object obj, Object... objArr) {
        if (g2.a.d(m.class)) {
            return null;
        }
        try {
            p.g(cls, "clazz");
            p.g(method, "method");
            p.g(objArr, "args");
            if (obj != null) {
                obj = cls.cast(obj);
            }
            try {
                return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return null;
            }
        } catch (Throwable th2) {
            g2.a.b(th2, m.class);
            return null;
        }
    }
}
