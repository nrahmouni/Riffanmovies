package u5;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: compiled from: ReflectionAccessor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b {
    public static final b a;

    public abstract void b(AccessibleObject accessibleObject);

    public static b a() {
        return a;
    }

    static {
        b cVar;
        if (s5.c.c() < 9) {
            cVar = new a();
        } else {
            cVar = new c();
        }
        a = cVar;
    }
}
