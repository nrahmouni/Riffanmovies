package e5;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: Log.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class k {
    public static int a = 0;
    public static boolean b = true;

    public static void b(String str, String str2) {
        if (a == 0) {
            Log.d(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (a <= 3) {
            Log.e(str, str2);
        }
    }

    @Nullable
    public static String e(@Nullable Throwable th) {
        if (th == null) {
            return null;
        }
        if (g(th)) {
            return "UnknownHostException (no network)";
        }
        return !b ? th.getMessage() : Log.getStackTraceString(th).trim().replace("\t", "    ");
    }

    public static void f(String str, String str2) {
        if (a <= 1) {
            Log.i(str, str2);
        }
    }

    public static boolean g(@Nullable Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static void h(String str, String str2) {
        if (a <= 2) {
            Log.w(str, str2);
        }
    }

    public static String a(String str, @Nullable Throwable th) {
        String strE = e(th);
        if (!TextUtils.isEmpty(strE)) {
            return str + "\n  " + strE.replace("\n", "\n  ") + '\n';
        }
        return str;
    }

    public static void d(String str, String str2, @Nullable Throwable th) {
        c(str, a(str2, th));
    }

    public static void i(String str, String str2, @Nullable Throwable th) {
        h(str, a(str2, th));
    }
}
