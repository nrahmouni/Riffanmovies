package qh;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import jh.n;
import kotlin.random.Random;
import wh.p;

/* JADX INFO: compiled from: PlatformImplementations.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a {

    /* JADX INFO: renamed from: qh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PlatformImplementations.kt */
    public static final class C0016a {
        public static final C0016a a = new C0016a();
        public static final Method b;
        public static final Method c;

        /* JADX WARN: Code duplicated, block: B:10:0x0039 */
        static {
            Method method;
            Method method2;
            boolean z;
            Method[] methods = Throwable.class.getMethods();
            p.d(methods);
            int length = methods.length;
            int i = 0;
            while (true) {
                method = null;
                if (i >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i];
                if (p.b(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    p.f(parameterTypes, "getParameterTypes(...)");
                    if (p.b(n.R(parameterTypes), Throwable.class)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    break;
                } else {
                    i++;
                }
            }
            b = method2;
            for (Method method3 : methods) {
                if (p.b(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            c = method;
        }
    }

    public void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        p.g(th, "cause");
        p.g(th2, "exception");
        Method method = C0016a.b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public Random b() {
        return new ai.b();
    }
}
