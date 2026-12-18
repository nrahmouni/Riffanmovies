package vk;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import tk.j;
import tk.k;

/* JADX INFO: compiled from: Log.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    public static String b;
    public static boolean c;
    public static c e;
    public static boolean f;
    public static final ConcurrentMap<String, c> d = new ConcurrentHashMap();
    public static Properties a = new Properties();

    /* JADX INFO: compiled from: Log.java */
    public static class a implements PrivilegedAction<Object> {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v4, types: [java.io.InputStream] */
        @Override // java.security.PrivilegedAction
        public Object run() throws Throwable {
            Throwable th2;
            IOException e;
            InputStream inputStreamOpenStream;
            ?? r2 = 1;
            URL urlB = k.b(b.class, "jetty-logging.properties", true);
            ?? r1 = 0;
            try {
                if (urlB != null) {
                    try {
                        inputStreamOpenStream = urlB.openStream();
                        try {
                            b.a.load(inputStreamOpenStream);
                            r2 = inputStreamOpenStream;
                        } catch (IOException e2) {
                            e = e2;
                            System.err.println("Unable to load " + urlB);
                            e.printStackTrace(System.err);
                            r2 = inputStreamOpenStream;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        inputStreamOpenStream = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        j.a(r1);
                        throw th2;
                    }
                    j.a(r2);
                }
                Enumeration<?> enumerationPropertyNames = System.getProperties().propertyNames();
                while (enumerationPropertyNames.hasMoreElements()) {
                    String str = (String) enumerationPropertyNames.nextElement();
                    String property = System.getProperty(str);
                    if (property != null) {
                        b.a.setProperty(str, property);
                    }
                }
                b.b = b.a.getProperty("org.eclipse.jetty.util.log.class", "org.eclipse.jetty.util.log.Slf4jLog");
                b.c = Boolean.parseBoolean(b.a.getProperty("org.eclipse.jetty.util.log.IGNORED", "false"));
                return null;
            } catch (Throwable th4) {
                th2 = th4;
                r1 = r2;
            }
        }
    }

    static {
        AccessController.doPrivileged(new a());
    }

    public static Map<String, c> c() {
        return Collections.unmodifiableMap(d);
    }

    public static ConcurrentMap<String, c> d() {
        return d;
    }

    public static void f(Throwable th2) {
        if (th2 != null && c) {
            th2.printStackTrace();
        }
        if (e == null) {
            d dVar = new d();
            e = dVar;
            dVar.i("Logging to {} via {}", new Object[]{dVar, d.class.getName()});
        }
    }

    public static boolean g() {
        boolean z = true;
        if (e != null) {
            return true;
        }
        synchronized (b.class) {
            if (f) {
                if (e == null) {
                    z = false;
                }
                return z;
            }
            f = true;
            try {
                Class clsC = k.c(b.class, b);
                c cVar = e;
                if (cVar == null || !cVar.getClass().equals(clsC)) {
                    c cVar2 = (c) clsC.newInstance();
                    e = cVar2;
                    cVar2.i("Logging to {} via {}", new Object[]{cVar2, clsC.getName()});
                }
            } catch (Throwable th2) {
                f(th2);
            }
            return e != null;
        }
    }

    public static c a(Class<?> cls) {
        return b(cls.getName());
    }

    public static c b(String str) {
        if (!g()) {
            return null;
        }
        if (str == null) {
            return e;
        }
        c cVar = d.get(str);
        if (cVar == null) {
            return e.j(str);
        }
        return cVar;
    }

    public static c e() {
        g();
        return e;
    }
}
