package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import com.google.protobuf.ByteString;
import com.ogury.ad.OguryReward;
import io.presage.Presage;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gw extends gi {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f75 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f76;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f77 = {'v', 237, 235, 241, 243, 242, 232, 198, 208, 237, 235, 241, 243, 242, 248, 214, 213, 243, '3', 'k', 't', 'u', 's'};

    public static class c extends gi {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f78 = 0;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f79 = 1;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static char f80 = 4;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static char[] f81 = {'c', 'o', 'm', '.', 'g', 'u', 'r', 'y', 'a', 'd', 'O', 'R', 'e', 'w', 'f', 'h'};

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ﻛ */
        public final String mo28() {
            int i = f79 + 57;
            f78 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            String strIntern = m48((byte) (81 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u0000\u0005\u0006\u0007Ê", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 6).intern();
            int i3 = f79 + 105;
            f78 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            return strIntern;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m48(byte b, String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (i.ﻏ) {
                char[] cArr2 = f81;
                char c = f80;
                char[] cArr3 = new char[i];
                if (i % 2 != 0) {
                    i--;
                    cArr3[i] = (char) (cArr[i] - b);
                }
                if (i > 1) {
                    i.ﾒ = 0;
                    while (true) {
                        int i2 = i.ﾒ;
                        if (i2 >= i) {
                            break;
                        }
                        i.ﾇ = cArr[i2];
                        i.ﻛ = cArr[i.ﾒ + 1];
                        if (i.ﾇ == i.ﻛ) {
                            cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                            cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                        } else {
                            i.ｋ = i.ﾇ / c;
                            i.ﱟ = i.ﾇ % c;
                            i.ﻐ = i.ﻛ / c;
                            i.ﮐ = i.ﻛ % c;
                            if (i.ﱟ == i.ﮐ) {
                                i.ｋ = ((i.ｋ + c) - 1) % c;
                                i.ﻐ = ((i.ﻐ + c) - 1) % c;
                                int i3 = (i.ｋ * c) + i.ﱟ;
                                int i4 = (i.ﻐ * c) + i.ﮐ;
                                int i5 = i.ﾒ;
                                cArr3[i5] = cArr2[i3];
                                cArr3[i5 + 1] = cArr2[i4];
                            } else if (i.ｋ == i.ﻐ) {
                                i.ﱟ = ((i.ﱟ + c) - 1) % c;
                                i.ﮐ = ((i.ﮐ + c) - 1) % c;
                                int i6 = (i.ｋ * c) + i.ﱟ;
                                int i7 = (i.ﻐ * c) + i.ﮐ;
                                int i8 = i.ﾒ;
                                cArr3[i8] = cArr2[i6];
                                cArr3[i8 + 1] = cArr2[i7];
                            } else {
                                int i9 = (i.ｋ * c) + i.ﮐ;
                                int i10 = (i.ﻐ * c) + i.ﱟ;
                                int i11 = i.ﾒ;
                                cArr3[i11] = cArr2[i9];
                                cArr3[i11 + 1] = cArr2[i10];
                            }
                        }
                        i.ﾒ += 2;
                    }
                }
                str2 = new String(cArr3);
            }
            return str2;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ﻐ */
        public final String mo27() {
            byte mirror;
            int iIndexOf;
            int i = f79 + 125;
            f78 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i % 2 != 0 ? (char) 3 : (char) 21) != 3) {
                mirror = (byte) ('=' - AndroidCharacter.getMirror('0'));
                iIndexOf = TextUtils.indexOf("", "", 0) + 24;
            } else {
                mirror = (byte) ('_' << AndroidCharacter.getMirror('~'));
                iIndexOf = 50 - TextUtils.indexOf("", "", 0);
            }
            String strIntern = m48(mirror, "\u0001\u0002\u0003\u0000\u0000\u0005\u0006\u0007\u000b\u0007\t\n\u0002\u000b\u0005\u0006\u0007\u0004\b\u000f\f\t\u0005\n", iIndexOf).intern();
            int i2 = f78 + 31;
            f79 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i3 = i2 % 2;
            return strIntern;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ｋ */
        public final Class mo29() {
            int i = f78 + 91;
            f79 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i % 2 == 0 ? ']' : (char) 21) == 21) {
                return OguryReward.class;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ﾇ */
        public final bg mo30() {
            by byVar = new by(mo28());
            int i = f78 + 9;
            f79 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            return byVar;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        cb cbVar = new cb(mo28());
        int i = f76 + 19;
        f75 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return cbVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m47(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f77, i, cArr, 0, i2);
            if (bArr != null) {
                char[] cArr2 = new char[i2];
                h.ﾇ = 0;
                char c2 = 0;
                while (true) {
                    int i5 = h.ﾇ;
                    if (i5 >= i2) {
                        break;
                    }
                    if (bArr[i5] == 1) {
                        cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c2);
                    } else {
                        cArr2[i5] = (char) ((cArr[i5] << 1) - c2);
                    }
                    c2 = cArr2[i5];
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
        int i = f75 + 123;
        f76 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        String strIntern = (!(i % 2 != 0) ? m47(true, new int[]{0, 18, 135, 0}, "\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000") : m47(true, new int[]{0, 18, 135, 0}, "\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000")).intern();
        int i2 = f76 + 3;
        f75 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f76 + 117;
        f75 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        return (i % 2 == 0 ? m47(true, new int[]{18, 5, 0, 2}, "\u0001\u0000\u0000\u0001\u0001") : m47(true, new int[]{18, 5, 0, 2}, "\u0001\u0000\u0000\u0001\u0001")).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f75 + 15;
        f76 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 == 0) {
            return Presage.class;
        }
        throw null;
    }
}
