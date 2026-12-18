package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.util.Log;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class n {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f62 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f63 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f64 = 254;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f65 = {264, 327, 368, 365, 364, 337, 371, 353, 355, 286, 319, 354, 335, 351, 362, 359, 370, 375, 312};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean f66 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f67;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m27(String str, String str2) {
        int i = f62 + 21;
        f67 = i % 128;
        int i2 = i % 2;
        m46(str, str2, (Throwable) null);
        int i3 = f62 + 71;
        f67 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean m33() {
        int i = f62 + 43;
        f67 = i % 128;
        int i2 = i % 2;
        boolean z = r.ﻛ().ﾒ();
        int i3 = f67 + 63;
        f62 = i3 % 128;
        int i4 = i3 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m34(String str, String str2) {
        int i = f62 + 15;
        f67 = i % 128;
        int i2 = i % 2;
        m31(str, str2, null);
        int i3 = f67 + 109;
        f62 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static ISAdQualityLogLevel m38() {
        int i = f67 + 59;
        f62 = i % 128;
        if ((i % 2 == 0 ? 'Q' : (char) 21) != 21) {
            r.ﻛ().ﾇ();
            throw null;
        }
        ISAdQualityLogLevel iSAdQualityLogLevel = r.ﻛ().ﾇ();
        int i2 = f62 + 23;
        f67 = i2 % 128;
        int i3 = i2 % 2;
        return iSAdQualityLogLevel;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m46(String str, String str2, Throwable th) {
        int i = f67 + 1;
        f62 = i % 128;
        if (i % 2 == 0) {
            m41(str, str, str2, th, false);
        } else {
            m41(str, str, str2, th, true);
        }
        int i2 = f62 + 21;
        f67 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static void m24(String str, String str2) {
        int i = f62 + 37;
        f67 = i % 128;
        int i2 = i % 2;
        m35(str, str, str2);
        int i3 = f62 + 77;
        f67 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return;
        }
        int i4 = 67 / 0;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static void m25(String str, String str2) {
        int i = f67 + 51;
        f62 = i % 128;
        boolean z = i % 2 == 0;
        m40(str, str2, null);
        if (z) {
            throw null;
        }
        int i2 = f67 + 119;
        f62 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m28(String str, String str2, boolean z) {
        int i = f62 + 25;
        f67 = i % 128;
        int i2 = i % 2;
        m37(str, str, str2, z);
        int i3 = f67 + 117;
        f62 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m31(String str, String str2, Throwable th) {
        int i = f62 + 1;
        f67 = i % 128;
        int i2 = i % 2;
        m41(str, str, str2, th, false);
        int i3 = f67 + 3;
        f62 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m37(String str, String str2, String str3, boolean z) {
        int i = f67 + 125;
        f62 = i % 128;
        int i2 = i % 2;
        m41(str, str2, str3, null, z);
        int i3 = f67 + 87;
        f62 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m41(String str, String str2, String str3, Throwable th, boolean z) {
        if (m33()) {
            int i = f62 + 113;
            f67 = i % 128;
            if (i % 2 == 0) {
                Log.e(m26(str), str3, th);
                return;
            } else {
                Log.e(m26(str), str3, th);
                int i2 = 56 / 0;
                return;
            }
        }
        if (z) {
            int i3 = f62 + 117;
            f67 = i3 % 128;
            int i4 = i3 % 2;
            if (m38().shouldPrintLog(ISAdQualityLogLevel.ERROR) ? false : true) {
                return;
            }
            int i5 = f67 + 51;
            f62 = i5 % 128;
            int i6 = i5 % 2;
            Log.e(m26(str2), str3, th);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m45(String str, String str2, String str3, boolean z) {
        int i = f62 + 13;
        f67 = i % 128;
        if (!(i % 2 == 0)) {
            m33();
            throw null;
        }
        if (m33()) {
            Log.i(m26(str), str3);
            return;
        }
        if (!(!z)) {
            int i2 = f62 + 101;
            f67 = i2 % 128;
            int i3 = i2 % 2;
            if (!(!m38().shouldPrintLog(ISAdQualityLogLevel.INFO))) {
                Log.i(m26(str2), str3);
                int i4 = f62 + 77;
                f67 = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        int i6 = f67 + 75;
        f62 = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 62 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m26(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(m42(128 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (String) null, (int[]) null, "\u008a\u0093\u0092\u0091\u0090\u008f\u008e\u0087\u008d\u008c\u008b\u008a\u0089\u0088\u0083\u0087\u0084\u0086\u0085\u0084\u0083\u0082").intern());
        sb.append(str);
        String string = sb.toString();
        int i = f62 + 73;
        f67 = i % 128;
        int i2 = i % 2;
        return string;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m32(String str, String str2, Throwable th, boolean z) {
        int i = f67 + 73;
        f62 = i % 128;
        boolean z2 = i % 2 != 0;
        m41(str, str, str2, th, z);
        if (!z2) {
            throw null;
        }
        int i2 = f67 + 99;
        f62 = i2 % 128;
        if ((i2 % 2 == 0 ? (char) 19 : '2') == '2') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m36(String str, String str2, String str3, Object obj) {
        int i = f67 + 3;
        f62 = i % 128;
        if (i % 2 == 0) {
        }
        m30(str, str2, str3, obj, true);
        int i2 = f62 + 99;
        f67 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m29(String str, String str2) {
        int i = f62 + 107;
        f67 = i % 128;
        if ((i % 2 != 0 ? '\b' : '?') != '\b') {
            m45(str, str, str2, true);
        } else {
            m45(str, str, str2, false);
        }
        int i2 = f62 + 95;
        f67 = i2 % 128;
        if (!(i2 % 2 != 0)) {
            return;
        }
        int i3 = 34 / 0;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m35(String str, String str2, String str3) {
        int i = f62 + 87;
        f67 = i % 128;
        if (i % 2 == 0) {
            if (m33()) {
                Log.v(m26(str), str3);
                return;
            }
            if ((m38().shouldPrintLog(ISAdQualityLogLevel.VERBOSE) ? (char) 3 : 'N') != 3) {
                return;
            }
            Log.v(m26(str2), str3);
            int i2 = f62 + 105;
            f67 = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        m33();
        try {
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m30(String str, String str2, String str3, Object obj, boolean z) {
        int i = f67 + 7;
        f62 = i % 128;
        int i2 = i % 2;
        if (obj != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append(m42(175 - AndroidCharacter.getMirror('0'), (String) null, (int[]) null, "\u0081").intern());
            sb.append(obj.toString());
            str3 = sb.toString();
        }
        if (m33()) {
            int i3 = f62 + 93;
            f67 = i3 % 128;
            int i4 = i3 % 2;
            Log.d(m26(str), str3);
            return;
        }
        if (z ? false : true) {
            return;
        }
        int i5 = f67 + 77;
        f62 = i5 % 128;
        int i6 = i5 % 2;
        if ((m38().shouldPrintLog(ISAdQualityLogLevel.DEBUG) ? (char) 4 : '^') != 4) {
            return;
        }
        Log.d(m26(str2), str3);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m39(String str, String str2) {
        int i = f67 + 77;
        f62 = i % 128;
        int i2 = i % 2;
        m45(str, str, str2, false);
        int i3 = f62 + 45;
        f67 = i3 % 128;
        if (!(i3 % 2 != 0)) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m43(String str, String str2) {
        int i = f62 + 13;
        f67 = i % 128;
        char c = i % 2 != 0 ? (char) 0 : (char) 20;
        m36(str, str, str2, (Object) null);
        if (c != 0) {
            return;
        }
        int i2 = 61 / 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m40(String str, String str2, Object obj) {
        int i = f62 + 59;
        f67 = i % 128;
        if (i % 2 != 0) {
        }
        m30(str, str, str2, obj, false);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m44(String str, String str2, Object obj) {
        int i = f67 + 13;
        f62 = i % 128;
        int i2 = i % 2;
        m36(str, str, str2, obj);
        int i3 = f67 + 9;
        f62 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m42(int i, String str, int[] iArr, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (o.f68) {
            char[] cArr2 = f65;
            int i2 = f64;
            if (f63) {
                int length = bArr.length;
                o.f69 = length;
                char[] cArr3 = new char[length];
                o.f70 = 0;
                while (o.f70 < o.f69) {
                    int i3 = o.f70;
                    int i4 = o.f69 - 1;
                    int i5 = o.f70;
                    cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                    o.f70 = i5 + 1;
                }
                return new String(cArr3);
            }
            if (f66) {
                int length2 = cArr.length;
                o.f69 = length2;
                char[] cArr4 = new char[length2];
                o.f70 = 0;
                while (o.f70 < o.f69) {
                    int i6 = o.f70;
                    int i7 = o.f69 - 1;
                    int i8 = o.f70;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                    o.f70 = i8 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.f69 = length3;
            char[] cArr5 = new char[length3];
            o.f70 = 0;
            while (o.f70 < o.f69) {
                int i9 = o.f70;
                int i10 = o.f69 - 1;
                int i11 = o.f70;
                cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                o.f70 = i11 + 1;
            }
            return new String(cArr5);
        }
    }
}
