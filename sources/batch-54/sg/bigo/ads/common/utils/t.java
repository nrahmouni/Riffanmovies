package sg.bigo.ads.common.utils;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t {
    private static boolean a;

    public static void a(Context context, String str) {
        try {
            if (a) {
                Toast.makeText(context, str, 1).show();
                sg.bigo.ads.common.t.a.a(0, 3, "toastDebug", str);
            }
        } catch (Exception unused) {
        }
    }

    public static void a(String str) {
        if (a) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void a(boolean z) {
        a = z;
    }

    public static boolean a() {
        return false;
    }

    public static boolean b() {
        return a;
    }
}
