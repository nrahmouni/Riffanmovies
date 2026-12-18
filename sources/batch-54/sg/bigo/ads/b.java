package sg.bigo.ads;

import android.text.TextUtils;
import sg.bigo.ads.common.utils.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b {
    private static String a;

    public static String a() {
        t.a();
        return "api.inmense.site";
    }

    public static String a(String str, String str2) {
        t.a();
        return "https://" + str + str2;
    }

    public static String b() {
        t.a();
        return "api.kickoffo.site";
    }

    public static String c() {
        t.a();
        return "api.dollphoin.site";
    }

    public static String d() {
        t.a();
        try {
            if (TextUtils.isEmpty(a)) {
                String[] strArrSplit = "[97, 112, 105, 46, 110, 101, 119, 102, 117, 114, 116, 117, 114, 101, 46, 114, 117]".replaceAll("[\\[\\]]", "").split(",\\s*");
                byte[] bArr = new byte[strArrSplit.length];
                for (int i = 0; i < strArrSplit.length; i++) {
                    bArr[i] = (byte) Integer.parseInt(strArrSplit[i]);
                }
                a = new String(bArr, "utf-8");
            }
        } catch (Throwable unused) {
        }
        return a;
    }
}
