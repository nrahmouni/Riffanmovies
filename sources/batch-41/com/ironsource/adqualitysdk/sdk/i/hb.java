package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.view.ViewConfiguration;
import com.google.protobuf.ByteString;
import com.unity3d.services.UnityServices;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hb extends gi {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f89 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f90 = 63193;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f91 = 42727;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f92 = 7753;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f93 = 9000;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f94;

    public static class b extends gi {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f95 = 0;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static char[] f96 = {'p', 222, 214, 215, 215, 214, 211, 186, 194, 214, 211, 201, 196, 186, 159, 185, 214, 211, 217, 212, 202, 175, 184, 211, 202, 175, 184, 212, 204, 206, 215, 220, 211, 212, 184, 177, 179, 190, 222, 214, 211, 217, 185, 181, 214, 209, 132, 266, 257, 246, 255, 264, 261, 255};

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f97 = 1;

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ﻛ */
        public final String mo28() {
            int i = f97 + 23;
            f95 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            String strIntern = m54(false, new int[]{46, 8, 148, 5}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001").intern();
            int i3 = f97 + 59;
            f95 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            return strIntern;
        }

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static boolean m53() {
            boolean z = bc.ﾇ(new hb());
            int i = f97 + 113;
            f95 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i % 2 == 0) {
                return z;
            }
            int i2 = 71 / 0;
            return z;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m54(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
                System.arraycopy(f96, i, cArr, 0, i2);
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

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0023, code lost:
        
            if (m53() != false) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
        
            r0 = com.ironsource.adqualitysdk.sdk.i.hb.b.f95 + 65;
            com.ironsource.adqualitysdk.sdk.i.hb.b.f97 = r0 % com.google.protobuf.ByteString.CONCATENATE_BY_COPY_SIZE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
        
            if ((r0 % 2) != 0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
        
            r0 = '9';
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
        
            r0 = 'Z';
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
        
            if (r0 == 'Z') goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
        
            r0 = 8 / 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0051, code lost:
        
            return m54(true, new int[]{0, 46, 104, 0}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000").intern();
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
        
            if (m53() != false) goto L15;
         */
        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ﻐ */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String mo27() {
            /*
                r4 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.hb.b.f97
                int r0 = r0 + 125
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.hb.b.f95 = r1
                int r0 = r0 % 2
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L10
                r0 = r1
                goto L11
            L10:
                r0 = r2
            L11:
                if (r0 == 0) goto L1f
                boolean r0 = m53()
                r3 = 57
                int r3 = r3 / r2
                if (r0 == 0) goto L41
                goto L25
            L1d:
                r0 = move-exception
                throw r0
            L1f:
                boolean r0 = m53()
                if (r0 == 0) goto L41
            L25:
                int r0 = com.ironsource.adqualitysdk.sdk.i.hb.b.f95
                int r0 = r0 + 65
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.hb.b.f97 = r1
                int r0 = r0 % 2
                r1 = 90
                if (r0 != 0) goto L36
                r0 = 57
                goto L37
            L36:
                r0 = r1
            L37:
                r3 = 0
                if (r0 == r1) goto L40
                r0 = 8
                int r0 = r0 / r2
                return r3
            L3e:
                r0 = move-exception
                throw r0
            L40:
                return r3
            L41:
                r0 = 4
                int[] r0 = new int[r0]
                r0 = {x0052: FILL_ARRAY_DATA , data: [0, 46, 104, 0} // fill-array
                java.lang.String r2 = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000"
                java.lang.String r0 = m54(r1, r0, r2)
                java.lang.String r0 = r0.intern()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hb.b.mo27():java.lang.String");
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ｋ */
        public final Class mo29() {
            int i = f97 + 85;
            f95 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            if ((m53() ? '%' : 'W') == 'W') {
                return AdUnitActivity.class;
            }
            int i3 = f97 + 95;
            f95 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i3 % 2 != 0 ? '\\' : 'O') != '\\') {
                return null;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gi
        /* JADX INFO: renamed from: ﾇ */
        public final bg mo30() {
            cc.e eVar = new cc.e(mo28());
            int i = f95 + 123;
            f97 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            return eVar;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f94 + 35;
        f89 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        return m52("絩ႾↁᏥȗ\ud87e\uf2a6\uf23c", !(i % 2 != 0) ? 107 % (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) : 9 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m52(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.ﾒ) {
            char[] cArr2 = new char[cArr.length];
            m.ﾇ = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i2 = m.ﾇ;
                if (i2 < cArr.length) {
                    cArr3[0] = cArr[i2];
                    cArr3[1] = cArr[i2 + 1];
                    int i3 = 58224;
                    for (int i4 = 0; i4 < 16; i4++) {
                        char c = cArr3[1];
                        char c2 = cArr3[0];
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f90)) ^ ((c2 >>> 5) + f91)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f93) ^ ((c3 + i3) ^ ((c3 << 4) + f92))));
                        i3 -= 40503;
                    }
                    int i5 = m.ﾇ;
                    cArr2[i5] = cArr3[0];
                    cArr2[i5 + 1] = cArr3[1];
                    m.ﾇ = i5 + 2;
                } else {
                    str2 = new String(cArr2, 0, i);
                }
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        int i = f89 + 5;
        f94 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        String strIntern = m52("팇Ƿꋸ\ue9d2絩ႾↁᏥ決\uf680䲇ﮡ\udc89䤋髥ḻ濆㻅鬊뼸빓颴맔\uf5e6孬\udc2b\ue562浸髥ḻ濆㻅鬊뼸", Color.blue(0) + 34).intern();
        int i3 = f94 + 39;
        f89 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i3 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f89 + 121;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f94 = i2;
        int i3 = i % 2;
        int i4 = i2 + 77;
        f89 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i4 % 2 != 0) {
            return UnityServices.class;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        cc ccVar = new cc(mo28());
        int i = f89 + 47;
        f94 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return ccVar;
    }
}
