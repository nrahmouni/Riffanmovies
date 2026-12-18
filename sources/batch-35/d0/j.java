package d0;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j {
    public static boolean a;

    public static void a(String str) {
        if (a) {
            Log.d("VideoCache", str);
        }
    }

    public static void b(String str) {
        if (a) {
            Log.e("VideoCache", str);
        }
    }

    public static void c(String str) {
        if (a) {
            Log.i("VideoCache", str);
        }
    }

    public static void d(String str) {
        if (a) {
            Log.w("VideoCache", str);
        }
    }
}
