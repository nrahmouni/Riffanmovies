package com.ironsource.adqualitysdk.sdk.i;

import com.google.protobuf.ByteString;
import com.hyprmx.android.sdk.placement.PlacementType;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gk extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f21 = {'j', 177, 159, 190, 198, 194, 196, 201, 201, 201, 209, 196, 198, 212, 202, 196, 201, 206, 173, 171, 208, 212, 209, 207, 210, 179, 167, 199, 201, 203, 208, 204, 198, 169, 176, 203, 199, 172, 175, 206, 198, 194, 196, 201, 201, 201, '4', 'p', 't', 'q', 'o', 'r'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f22 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f23 = 1;

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f23 + 91;
        f22 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        String strIntern = (i % 2 != 0 ? m34(false, new int[]{46, 6, 0, 0}, "\u0000\u0001\u0001\u0000\u0001\u0001") : m34(false, new int[]{46, 6, 0, 0}, "\u0000\u0001\u0001\u0000\u0001\u0001")).intern();
        int i2 = f22 + 49;
        f23 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m34(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f21, i, cArr, 0, i2);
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
        int i = f23 + 109;
        f22 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m34(false, new int[]{0, 46, 96, 15}, "\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001").intern();
        int i3 = f22 + 69;
        f23 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 == 0 ? ')' : '\n') != ')') {
            return strIntern;
        }
        int i4 = 54 / 0;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f23 + 53;
        f22 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i % 2 != 0)) {
            return PlacementType.class;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        bo boVar = new bo(mo28());
        int i = f23 + 59;
        f22 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (!(i % 2 != 0)) {
            return boVar;
        }
        throw null;
    }
}
