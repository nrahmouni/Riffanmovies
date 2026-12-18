package com.ironsource.adqualitysdk.sdk.i;

import com.google.protobuf.ByteString;
import com.ironsource.mediationsdk.IronSource;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gn extends gi {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f35 = {132, 265, 246, 212, 229, 256, 260, 265, 263, 261, 263, 259, 254, 255, 253, 258, 230, 226, 253, 259, 268, 267, 266, 265, 263, 265, 262, 228, 230, 263, 258, 253, 253, 259, 268, 267, 250, 249, 145, 290, 296, 305, 304, 303, 302, 300, 302, 299};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f36 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f37;

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f36 + 23;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f37 = i2;
        if ((i % 2 != 0 ? 'H' : '1') == 'H') {
            int i3 = 65 / 0;
        }
        int i4 = i2 + 105;
        f36 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i5 = i4 % 2;
        return IronSource.class;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m37(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f35, i, cArr, 0, i2);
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

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        int i = f36 + 55;
        f37 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        String strIntern = (!(i % 2 == 0) ? m37(false, new int[]{0, 38, 153, 31}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001") : m37(true, new int[]{0, 38, 153, 31}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001")).intern();
        int i2 = f37 + 21;
        f36 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f36 + 19;
        f37 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m37(true, new int[]{38, 10, 190, 0}, "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001").intern();
        int i3 = f36 + 43;
        f37 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i3 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        bv bvVar = new bv(mo28());
        int i = f37 + 15;
        f36 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 == 0 ? '>' : '<') != '>') {
            return bvVar;
        }
        throw null;
    }
}
