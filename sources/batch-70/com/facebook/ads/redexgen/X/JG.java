package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class JG {
    public static byte[] A00;
    public static String[] A01 = {"igoOoy3NY4UMRHdpx9h3UlwGdvMc0fc9", "i1My3cIv2txc6hnpPF2N9ufK5yKqcDwp", "ZPKM82HH2UhiHuE6c", "N8bcPF6", "fP1uMJr9juYIT", "Q74KZy4WGIwm3", "kYmec6ZLKDIoPLbK3wnMb68OSlbBsX7E", "P2I33wOyCa7MBOFZieFJQqH5gMHCVrks"};

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 63);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{-17, 17, 13, 1, 32, 21, 24, -41, -17, -19, -12, -12, -19, -14, -21, -92, -10, -23, -15, -27, -19, -14, -24, -23, -10, -92, -13, -22, -92, -15, -27, -16, -22, -13, -10, -15, -23, -24, -92, -41, -55, -51, -92, -46, -59, -48, -92, -7, -14, -19, -8, -78};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=14; index=14
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static void A04(long j, 4J r12, H1[] h1Arr) {
        int iA0I = r12.A0I();
        if ((iA0I & 64) != 0) {
            r12.A0g(1);
            int i = (iA0I & 31) * 3;
            int iA09 = r12.A09();
            for (H1 h1 : h1Arr) {
                r12.A0f(iA09);
                h1.AI7(r12, i);
                h1.AIA(j, 1, i, 0, null);
            }
        }
    }

    static {
        A02();
    }

    public static int A00(4J r6) {
        int i = 0;
        while (value != 0) {
            int iA0I = r6.A0I();
            i += iA0I;
            int b = A01[3].length();
            if (b == 4) {
                throw new RuntimeException();
            }
            A01[2] = "hfDUXVNQknc2urmlb";
            if (iA0I != 255) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d */
    public static void A03(long j, 4J r11, H1[] h1Arr) {
        while (true) {
            if (r11.A07() > 1) {
                int iA00 = A00(r11);
                int iA01 = A00(r11);
                int iA09 = r11.A09() + iA01;
                if (iA01 != -1) {
                    int payloadType = r11.A07();
                    if (iA01 > payloadType) {
                        44.A07(A01(0, 7, 109), A01(7, 45, 69));
                        iA09 = r11.A0A();
                    } else if (iA00 == 4 && iA01 >= 8) {
                        int userIdentifier = r11.A0I();
                        int providerCode = r11.A0M();
                        int countryCode = 0;
                        if (providerCode == 49) {
                            countryCode = r11.A0C();
                        }
                        int iA0I = r11.A0I();
                        if (providerCode == 47) {
                            r11.A0g(1);
                        }
                        int i = (userIdentifier == 181 && (providerCode == 49 || providerCode == 47) && iA0I == 3) ? 1 : 0;
                        if (providerCode == 49) {
                            int userDataTypeCode = countryCode != 1195456820 ? 0 : 1;
                            i &= userDataTypeCode;
                        }
                        if (i != 0) {
                            A04(j, r11, h1Arr);
                        }
                    }
                } else {
                    44.A07(A01(0, 7, 109), A01(7, 45, 69));
                    iA09 = r11.A0A();
                }
                r11.A0f(iA09);
            } else {
                return;
            }
        }
    }
}
