package com.ironsource.adqualitysdk.sdk.i;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ew extends eo {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f775 = {30, '<'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f776 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f777 = 1;

    @Override // com.ironsource.adqualitysdk.sdk.i.ek
    /* JADX INFO: renamed from: ﻛ */
    public final boolean mo886(int i) {
        if (i <= 0) {
            int i2 = f776 + 99;
            f777 = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        int i4 = f777 + 33;
        f776 = i4 % 128;
        if (!(i4 % 2 != 0)) {
            return false;
        }
        int i5 = 80 / 0;
        return false;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m900(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f775, i, cArr, 0, i2);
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

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo876() {
        int i = f776 + 39;
        f777 = i % 128;
        int i2 = i % 2;
        String strIntern = m900(true, new int[]{0, 2, 0, 0}, "\u0001\u0001").intern();
        int i3 = f776 + 13;
        f777 = i3 % 128;
        if ((i3 % 2 == 0 ? ')' : '+') != ')') {
            return strIntern;
        }
        int i4 = 66 / 0;
        return strIntern;
    }

    public ew(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }
}
