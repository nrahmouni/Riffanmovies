package com.ironsource.adqualitysdk.sdk.i;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class be extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f171 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f172 = {'z', 244, 248, 247, 241, 247, 249};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f173;

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾒ */
    public final String mo104() {
        int i = f173 + 93;
        f171 = i % 128;
        int i2 = i % 2;
        String strIntern = m157(true, new int[]{0, 7, 176, 0}, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001").intern();
        int i3 = f173 + 55;
        f171 = i3 % 128;
        if ((i3 % 2 == 0 ? '=' : (char) 30) == 30) {
            return strIntern;
        }
        int i4 = 61 / 0;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m157(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (h.ﾒ) {
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int i4 = iArr[3];
            char[] cArr = new char[i2];
            System.arraycopy(f172, i, cArr, 0, i2);
            if (bArr != null) {
                char[] cArr2 = new char[i2];
                h.ﾇ = 0;
                char c = 0;
                while (true) {
                    int i5 = h.ﾇ;
                    if (i5 >= i2) {
                        break;
                    }
                    if (bArr[i5] == 1) {
                        cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                    } else {
                        cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                    }
                    c = cArr2[i5];
                    h.ﾇ = i5 + 1;
                }
                cArr = cArr2;
            }
            if (i4 > 0) {
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr, 0, cArr3, 0, i2);
                int i6 = i2 - i4;
                System.arraycopy(cArr3, 0, cArr, i6, i4);
                System.arraycopy(cArr3, i4, cArr, 0, i6);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                h.ﾇ = 0;
                while (true) {
                    int i7 = h.ﾇ;
                    if (i7 >= i2) {
                        break;
                    }
                    cArr4[i7] = cArr[(i2 - i7) - 1];
                    h.ﾇ = i7 + 1;
                }
                cArr = cArr4;
            }
            if (i3 > 0) {
                h.ﾇ = 0;
                while (true) {
                    int i8 = h.ﾇ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr[i8] = (char) (cArr[i8] - iArr[2]);
                    h.ﾇ = i8 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﱟ */
    public final boolean mo155() {
        int i = f171;
        int i2 = i + 107;
        f173 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = i + 111;
        f173 = i4 % 128;
        if (i4 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻏ */
    public final boolean mo156() {
        int i = f173 + 89;
        int i2 = i % 128;
        f171 = i2;
        int i3 = i % 2;
        int i4 = i2 + 21;
        f173 = i4 % 128;
        if ((i4 % 2 != 0 ? ':' : '>') != ':') {
            return true;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻛ */
    public final Map<String, bg.b> mo102() {
        HashMap map = new HashMap();
        int i = f173 + 119;
        f171 = i % 128;
        int i2 = i % 2;
        return map;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final Class mo103(String str) {
        int i = f173 + 117;
        f171 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        return null;
    }

    public be(String str) {
        super(str);
    }
}
