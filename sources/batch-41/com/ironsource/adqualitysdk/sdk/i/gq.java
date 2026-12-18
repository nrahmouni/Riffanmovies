package com.ironsource.adqualitysdk.sdk.i;

import com.google.protobuf.ByteString;
import com.moloco.sdk.publisher.Moloco;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gq extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f47 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f48 = {'g', 201, 201, 205, 205, 190, 157, 176, 203, 198, 205, 206, 202, 199, 203, 210, 175, 172, 199, 203, 176, 174, 201, 201, 205, 205, 206, 173, 173, 206, 201, 's', 232, 231, 231, 227, 227};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f49;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m41(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f48, i, cArr, 0, i2);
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
        int i = f47 + 101;
        f49 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m41(true, new int[]{0, 31, 96, 0}, "\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000").intern();
        int i3 = f47 + 119;
        f49 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f47 + 87;
        f49 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m41(false, new int[]{31, 6, 122, 0}, "\u0001\u0000\u0001\u0001\u0000\u0000").intern();
        int i3 = f47 + 35;
        f49 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f47 + 115;
        f49 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 == 0) {
            return Moloco.class;
        }
        int i2 = 49 / 0;
        return Moloco.class;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        bs bsVar = new bs(mo28());
        int i = f49 + 117;
        f47 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return bsVar;
    }
}
