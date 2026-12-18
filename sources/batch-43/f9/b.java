package f9;

import ak.o;
import android.util.Log;

/* JADX INFO: compiled from: ELog.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b {
    public static String a = "ELog";
    public static boolean b = true;

    public static void b(String str, String str2) {
        h(str, str2, 3);
    }

    public static void d(String str, String str2) {
        h(str, str2, 2);
    }

    public static void e(String str, Throwable th) {
    }

    public static void g(String str, String str2) {
        h(str, str2, 1);
    }

    public static void a(String str) {
        b(a, str);
    }

    public static void c(String str) {
        d(a, str);
    }

    public static void f(String str) {
        g(a, str);
    }

    public static void h(String str, String str2, int i) {
        String strD = o.d(str2);
        if (b) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            Log.v(str, strD);
                            return;
                        } else {
                            Log.v(str, strD);
                            return;
                        }
                    }
                    Log.d(str, strD);
                    return;
                }
                Log.e(str, strD);
                return;
            }
            Log.i(str, strD);
        }
    }
}
