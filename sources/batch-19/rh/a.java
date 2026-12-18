package rh;

import java.lang.reflect.InvocationTargetException;
import wh.p;

/* JADX INFO: compiled from: JDK7PlatformImplementations.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends qh.a {

    /* JADX INFO: renamed from: rh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JDK7PlatformImplementations.kt */
    public static final class C0017a {
        public static final C0017a a = new C0017a();
        public static final Integer b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
            } catch (Throwable unused) {
            }
            if (num != null) {
                if (num.intValue() > 0) {
                    num2 = num;
                }
            }
            b = num2;
        }
    }

    @Override // qh.a
    public void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        p.g(th, "cause");
        p.g(th2, "exception");
        if (c(19)) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }

    public final boolean c(int i) {
        Integer num = C0017a.b;
        return num == null || num.intValue() >= i;
    }
}
