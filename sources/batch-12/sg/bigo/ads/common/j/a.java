package sg.bigo.ads.common.j;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.common.utils.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    private static final String a = "a";

    public static long a(String str, long j2) {
        if (TextUtils.isEmpty(str) || j2 == 0) {
            return 0L;
        }
        try {
            long jLongValue = Long.valueOf(str).longValue();
            int iHashCode = String.valueOf(j2).hashCode();
            return ((j2 ^ jLongValue) ^ ((long) Math.abs(iHashCode))) >> 20;
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Nullable
    public static String a(@Nullable String str, @NonNull String str2) {
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            str3 = a;
            str4 = "data error with empty.";
        } else {
            if (!TextUtils.isEmpty(str2)) {
                String strA = o.a(str, str2);
                sg.bigo.ads.common.t.a.a(0, 3, a, "data=" + str + ", hexStringSecKey=" + str2 + ", cryptStr=" + strA);
                return strA;
            }
            str3 = a;
            str4 = "cip error with empty.";
        }
        sg.bigo.ads.common.t.a.a(0, str3, str4);
        return null;
    }

    @Nullable
    public static String a(@NonNull String str, @NonNull String str2, ValueCallback<Exception> valueCallback) {
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            str3 = a;
            str4 = "cip error with empty.";
        } else if (TextUtils.isEmpty(str2)) {
            str3 = a;
            str4 = "string error with empty.";
        } else {
            String strA = o.a(str, str2, valueCallback);
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
            str3 = a;
            str4 = "cip error with empty content.";
        }
        sg.bigo.ads.common.t.a.a(0, str3, str4);
        return null;
    }

    @Nullable
    public static byte[] b(@NonNull String str, @NonNull String str2) {
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            str3 = a;
            str4 = "cip error with empty.";
        } else if (TextUtils.isEmpty(str2)) {
            str3 = a;
            str4 = "string error with empty.";
        } else {
            byte[] bArrB = o.b(str, str2, null);
            if (bArrB != null) {
                return bArrB;
            }
            str3 = a;
            str4 = "cip error with empty content.";
        }
        sg.bigo.ads.common.t.a.a(0, str3, str4);
        return null;
    }
}
