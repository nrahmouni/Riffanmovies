package com.ironsource.adqualitysdk.sdk.i;

import android.view.Gravity;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class bf extends bg {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f174 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f175 = {358, 367, 354, 355, 365, 357};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f176 = 289;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f177 = true;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean f178 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f179;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m158(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
        synchronized (o.ｋ) {
            char[] cArr2 = f175;
            int i2 = f176;
            if (f177) {
                int length = bArr.length;
                o.ﾇ = length;
                char[] cArr3 = new char[length];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i3 = o.ﾒ;
                    int i4 = o.ﾇ - 1;
                    int i5 = o.ﾒ;
                    cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                    o.ﾒ = i5 + 1;
                }
                return new String(cArr3);
            }
            if (f178) {
                int length2 = cArr.length;
                o.ﾇ = length2;
                char[] cArr4 = new char[length2];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i6 = o.ﾒ;
                    int i7 = o.ﾇ - 1;
                    int i8 = o.ﾒ;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                    o.ﾒ = i8 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.ﾇ = length3;
            char[] cArr5 = new char[length3];
            o.ﾒ = 0;
            while (o.ﾒ < o.ﾇ) {
                int i9 = o.ﾒ;
                int i10 = o.ﾇ - 1;
                int i11 = o.ﾒ;
                cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                o.ﾒ = i11 + 1;
            }
            return new String(cArr5);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﱟ */
    public final boolean mo155() {
        int i = f179 + 33;
        int i2 = i % 128;
        f174 = i2;
        int i3 = i % 2;
        int i4 = i2 + 35;
        f179 = i4 % 128;
        if (!(i4 % 2 != 0)) {
            return true;
        }
        int i5 = 21 / 0;
        return true;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻛ */
    public final Map<String, bg.b> mo102() {
        HashMap map = new HashMap();
        int i = f179 + 59;
        f174 = i % 128;
        if (!(i % 2 == 0)) {
            return map;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final Class mo103(String str) {
        int i = f179 + 85;
        f174 = i % 128;
        if ((i % 2 == 0 ? ':' : '9') != ':') {
            return null;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾒ */
    public final String mo104() {
        int i = f174 + 57;
        f179 = i % 128;
        return m158(null, null, (i % 2 != 0 ? '^' : '[') != '^' ? Gravity.getAbsoluteGravity(0, 0) + 127 : 116 << Gravity.getAbsoluteGravity(1, 1), "\u0086\u0081\u0085\u0084\u0083\u0082\u0081").intern();
    }

    public bf(String str) {
        super(str);
    }
}
