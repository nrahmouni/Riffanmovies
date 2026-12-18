package l8;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: SpUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class p {
    public static SharedPreferences a;

    public static SharedPreferences b(Context context) {
        if (a == null) {
            a = context.getSharedPreferences("PictureSpUtils", 0);
        }
        return a;
    }

    public static boolean a(Context context, String str, boolean z) {
        return b(context).getBoolean(str, z);
    }

    public static void c(Context context, String str, boolean z) {
        b(context).edit().putBoolean(str, z).apply();
    }

    public static void d(Context context, String str, String str2) {
        b(context).edit().putString(str, str2).apply();
    }
}
