package com.inmobi.media;

import android.util.Log;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class I6 {
    public static byte a;
    public static boolean b;

    public static final void a(byte b2, String str, String str2) {
        wh.p.g(str, "tag");
        if (b) {
            System.out.println((Object) str2);
        }
        if (b2 == 1) {
            byte b3 = a;
            if (2 == b3 || 1 == b3 || 3 == b3) {
                wh.p.d(str2);
                Log.e("[InMobi]", str2);
                return;
            }
            return;
        }
        if (b2 == 2) {
            byte b4 = a;
            if (2 == b4 || 3 == b4) {
                wh.p.d(str2);
                Log.d("[InMobi]", str2);
                return;
            }
            return;
        }
        if (b2 == 3) {
            wh.p.d(str2);
            if (str2.length() > 4000) {
                b(str, str2);
            } else {
                Log.d(str, str2);
            }
        }
    }

    public static void b(String str, String str2) {
        if (str2.length() > 4000) {
            String strSubstring = str2.substring(0, 4000);
            wh.p.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Log.d(str, strSubstring);
            String strSubstring2 = str2.substring(4000);
            wh.p.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
            b(str, strSubstring2);
            return;
        }
        Log.d(str, str2);
    }

    public static final void a(String str, String str2) {
        wh.p.g(str, "tag");
        a((byte) 3, str, str2);
    }

    public static final void a(String str, String str2, Throwable th) {
        a((byte) 3, str, str2, th);
    }

    public static final void a(byte b2, String str, String str2, Throwable th) {
        if (b) {
            System.out.println((Object) str2);
        }
        if (b2 == 1) {
            byte b3 = a;
            if (2 == b3 || 1 == b3 || 3 == b3) {
                Log.e("[InMobi]", str2, th);
                return;
            }
            return;
        }
        if (b2 != 2) {
            if (b2 == 3) {
                Log.d(str, str2, th);
            }
        } else {
            byte b4 = a;
            if (2 == b4 || 3 == b4) {
                Log.d("[InMobi]", str2, th);
            }
        }
    }

    public static final void a(byte b2) {
        a = b2;
    }

    @VisibleForTesting(otherwise = 5)
    public static final void a(boolean z) {
        b = z;
    }
}
