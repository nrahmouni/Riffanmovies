package sg.bigo.ads.ad.b;

import androidx.annotation.NonNull;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class f {
    public static int a(@NonNull String str, int i) {
        if (i <= 0) {
            return 0;
        }
        return Math.abs((str + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis() / 86400000))).hashCode()) % i;
    }

    public static String a(@NonNull String str) {
        return (a(str, 100) + 1) + "M+";
    }

    public static String b(@NonNull String str) {
        return (a(str, 901) + 100) + "K";
    }

    public static String c(@NonNull String str) {
        return "4." + (a(str, 7) + 3);
    }
}
