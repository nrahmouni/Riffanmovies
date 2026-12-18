package w0;

/* JADX INFO: compiled from: XLog.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class e {
    public static d a;
    public static a b;
    public static j1.b c;
    public static boolean d;

    public static void a() {
        if (!d) {
            throw new IllegalStateException("Do you forget to initialize XLog?");
        }
    }

    public static void g(a aVar, j1.b... bVarArr) {
        if (d) {
            h1.b.b().d("XLog is already initialized, do not initialize again");
        }
        d = true;
        if (aVar == null) {
            throw new IllegalArgumentException("Please specify a LogConfiguration");
        }
        b = aVar;
        j1.c cVar = new j1.c(bVarArr);
        c = cVar;
        a = new d(b, cVar);
    }

    public static void b(String str) {
        a();
        a.a(str);
    }

    public static void c(String str) {
        a();
        a.b(str);
    }

    public static void d(String str, Throwable th) {
        a();
        a.c(str, th);
    }

    public static void e(String str, Object... objArr) {
        a();
        a.d(str, objArr);
    }

    public static void f(String str) {
        a();
        a.f(str);
    }

    public static void h(String str) {
        a();
        a.k(str);
    }
}
