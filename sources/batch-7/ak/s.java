package ak;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: VCUtilsImp.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class s {
    public static Context a;
    public static Map<Class<?>, Object> b = new HashMap();

    public static Object a(Class<?> cls) {
        if (cls == zj.b.class) {
            return new yj.b(a);
        }
        if (cls == zj.a.class) {
            return new yj.a(a);
        }
        return null;
    }

    public static synchronized <T> T b(Class<T> cls) {
        if (b == null) {
            b = new HashMap();
        }
        if (b.containsKey(cls)) {
            return (T) b.get(cls);
        }
        T t = (T) a(cls);
        if (t == null) {
            throw new NullPointerException("Service not found");
        }
        b.put((Class<?>) cls, t);
        return t;
    }

    public static void c(Context context) {
        if (context == null) {
            throw new NullPointerException("Cannot are null of  context");
        }
        a = context.getApplicationContext();
    }
}
