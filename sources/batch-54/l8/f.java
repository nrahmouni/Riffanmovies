package l8;

import android.os.SystemClock;

/* JADX INFO: compiled from: DoubleUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f {
    public static long a;

    public static boolean a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - a < 600) {
            return true;
        }
        a = jElapsedRealtime;
        return false;
    }
}
