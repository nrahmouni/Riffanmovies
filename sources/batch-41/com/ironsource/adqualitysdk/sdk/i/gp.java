package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.protobuf.ByteString;
import com.mbridge.msdk.MBridgeSDK;
import com.mintegral.msdk.MIntegralSDK;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gp {

    public static class b extends gi {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char[] f41 = {'7', 'k', 'k', 'M', 'M', 'n', 'i', 'W', 'G', 'K', '_', 'f', 'i', 'l', 'f', 'l', 'q', '[', 'K', '=', 'L', 'g', 'k', 'p', 'M', 'M', 'f', 'i', 'l', 'f', 'l', '@', '~', '~', 132, 127, 'y', 127, '|', 'y'};

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f42 = 1;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f43;

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ｋ */
        public final Class mo29() {
            int i = f43;
            int i2 = i + 41;
            f42 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i3 = i2 % 2;
            int i4 = i + 11;
            f42 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i4 % 2 == 0 ? '5' : '#') == '#') {
                return MIntegralSDK.class;
            }
            int i5 = 39 / 0;
            return MIntegralSDK.class;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m39(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
                System.arraycopy(f41, i, cArr, 0, i2);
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
            int i = f42 + 83;
            f43 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            String strIntern = m39(true, new int[]{0, 31, 0, 7}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001").intern();
            int i3 = f43 + 71;
            f42 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i3 % 2 == 0 ? (char) 25 : '\b') != 25) {
                return strIntern;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ﻛ */
        public final String mo28() {
            int i = f42 + 11;
            f43 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            String strIntern = m39(false, new int[]{31, 9, 19, 0}, "\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001").intern();
            int i3 = f43 + 103;
            f42 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            return strIntern;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ﾇ */
        public final bg mo30() {
            bt.d dVar = new bt.d(mo28());
            int i = f42 + 81;
            f43 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            return dVar;
        }
    }

    public static class d extends gi {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static int[] f44 = {-2079118221, 1212876267, -1227102910, -1517201004, 385957965, -2057761635, -1580260878, 1356142049, 1899406728, -1203592119, -1883079362, -2003866453, 1906955476, 1336559771, 1306254280, -172234682, -1043469899, -897218289};

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f45 = 0;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f46 = 1;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m40(int[] iArr, int i) {
            String str;
            synchronized (com.ironsource.adqualitysdk.sdk.i.d.ﾇ) {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f44.clone();
                com.ironsource.adqualitysdk.sdk.i.d.ﻛ = 0;
                while (true) {
                    int i2 = com.ironsource.adqualitysdk.sdk.i.d.ﻛ;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c = (char) (i3 >> 16);
                        cArr[0] = c;
                        char c2 = (char) i3;
                        cArr[1] = c2;
                        char c3 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c3;
                        char c4 = (char) iArr[i2 + 1];
                        cArr[3] = c4;
                        com.ironsource.adqualitysdk.sdk.i.d.ﾒ = (c << 16) + c2;
                        com.ironsource.adqualitysdk.sdk.i.d.ｋ = (c3 << 16) + c4;
                        com.ironsource.adqualitysdk.sdk.i.d.ﾒ(iArr2);
                        for (int i4 = 0; i4 < 16; i4++) {
                            int i5 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ ^ iArr2[i4];
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ = i5;
                            com.ironsource.adqualitysdk.sdk.i.d.ｋ = com.ironsource.adqualitysdk.sdk.i.d.ｋ(i5) ^ com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                            int i6 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ;
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ = com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                            com.ironsource.adqualitysdk.sdk.i.d.ｋ = i6;
                        }
                        int i7 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ;
                        com.ironsource.adqualitysdk.sdk.i.d.ﾒ = com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                        com.ironsource.adqualitysdk.sdk.i.d.ｋ = i7;
                        com.ironsource.adqualitysdk.sdk.i.d.ｋ = i7 ^ iArr2[16];
                        com.ironsource.adqualitysdk.sdk.i.d.ﾒ ^= iArr2[17];
                        int i8 = com.ironsource.adqualitysdk.sdk.i.d.ﻛ;
                        int i9 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ;
                        cArr[0] = (char) (i9 >>> 16);
                        cArr[1] = (char) i9;
                        int i10 = com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                        cArr[2] = (char) (i10 >>> 16);
                        cArr[3] = (char) i10;
                        com.ironsource.adqualitysdk.sdk.i.d.ﾒ(iArr2);
                        int i11 = com.ironsource.adqualitysdk.sdk.i.d.ﻛ;
                        cArr2[i11 << 1] = cArr[0];
                        cArr2[(i11 << 1) + 1] = cArr[1];
                        cArr2[(i11 << 1) + 2] = cArr[2];
                        cArr2[(i11 << 1) + 3] = cArr[3];
                        com.ironsource.adqualitysdk.sdk.i.d.ﻛ = i11 + 2;
                    } else {
                        str = new String(cArr2, 0, i);
                    }
                }
            }
            return str;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ﻐ */
        public final String mo27() {
            int i = f45 + 61;
            f46 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            String strIntern = m40(new int[]{1867023693, 1101525955, 1175830377, 1983488376, 1504169384, 1648314324, 1455978300, 261464830, -1740147301, -685179090, -593626943, 1980029667, 1150756543, 222017236}, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 27).intern();
            int i3 = f46 + 83;
            f45 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            return strIntern;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ﻛ */
        public final String mo28() {
            int i = f46 + 95;
            f45 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            String strIntern = m40(new int[]{-1865750967, -1480672260, 2144942115, 1779962929, 329920381, -714258382}, 9 - View.resolveSize(0, 0)).intern();
            int i3 = f45 + 7;
            f46 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i3 % 2 == 0 ? 'Q' : 'b') == 'b') {
                return strIntern;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ｋ */
        public final Class mo29() {
            int i = f45 + 93;
            int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            f46 = i2;
            int i3 = i % 2;
            int i4 = i2 + 19;
            f45 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i5 = i4 % 2;
            return MBridgeSDK.class;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ﾇ */
        public final bg mo30() {
            bt.e eVar = new bt.e(mo28());
            int i = f46 + 31;
            f45 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (!(i % 2 != 0)) {
                return eVar;
            }
            throw null;
        }
    }

    public gp() {
    }

    public gp(Context context) {
        context.getApplicationContext();
    }
}
