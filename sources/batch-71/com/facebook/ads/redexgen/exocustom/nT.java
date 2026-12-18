package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.0k;
import com.facebook.ads.redexgen.X.0l;
import com.facebook.ads.redexgen.X.0m;
import com.facebook.ads.redexgen.X.0n;
import com.facebook.ads.redexgen.X.0o;
import com.facebook.ads.redexgen.X.0p;
import com.facebook.ads.redexgen.X.0q;
import com.facebook.ads.redexgen.X.0r;
import com.facebook.ads.redexgen.X.0u;
import com.facebook.ads.redexgen.X.0v;
import com.facebook.ads.redexgen.X.Dn;
import com.facebook.ads.redexgen.X.or;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class nT implements Dn {
    public static byte[] A01;
    public final /* synthetic */ nS A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 18);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{118, 67, 67, 82, 90, 71, 67, 82, 83, 23, 67, 88, 23, 84, 69, 82, 86, 67, 82, 23, 83, 82, 84, 88, 83, 82, 69, 23, 81, 88, 69, 23, 66, 89, 68, 66, 71, 71, 88, 69, 67, 82, 83, 23, 81, 88, 69, 90, 86, 67, 28, 13, 13, 17, 20, 30, 28, 9, 20, 18, 19, 82, 30, 24, 28, 80, 75, 77, 69, 121, 104, 104, 116, 113, 123, 121, 108, 113, 119, 118, 55, 123, 125, 121, 53, 47, 40, 32, 107, 122, 122, 102, 99, 105, 107, 126, 99, 101, 100, 37, 110, 124, 104, 121, 127, 104, 121, 69, 84, 84, 72, 77, 71, 69, 80, 77, 75, 74, 11, 84, 67, 87, 5, 20, 20, 8, 13, 7, 5, 16, 13, 11, 10, 75, 16, 16, 9, 8, 79, 28, 9, 8, 0, 17, 17, 13, 8, 2, 0, 21, 8, 14, 15, 78, 25, 76, 12, 17, 85, 76, 2, 4, 0, 76, 87, 81, 89, 53, 36, 36, 56, 61, 55, 53, 32, 61, 59, 58, 123, 44, 121, 57, 36, 96, 121, 34, 32, 32, 50, 35, 35, 63, 58, 48, 50, 39, 58, 60, 61, 124, 43, 126, 34, 38, 58, 48, 56, 39, 58, 62, 54, 126, 39, 43, 96, 52, 12, 29, 29, 1, 4, 14, 12, 25, 4, 2, 3, 66, 21, 64, 30, 24, 15, 31, 4, 29, 68, 85, 72, 68, 31, 70, 68, 68, 83, 66, 95, 83, 8, 95, 10, 84, 84, 70};
    }

    public nT(nS nSVar) {
        this.A00 = nSVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0009 */
    public final kN A5C(or orVar) {
        byte b;
        String str = orVar.A0W;
        switch (str.hashCode()) {
            case -1351681404:
                if (!str.equals(A00(88, 19, 24))) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case -1248334819:
                if (!str.equals(A00(107, 15, 54))) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -1026075066:
                if (!str.equals(A00(167, 21, 70))) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -1004728940:
                if (!str.equals(A00(236, 8, 34))) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case 691401887:
                if (!str.equals(A00(188, 28, 65))) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 822864842:
                if (!str.equals(A00(244, 10, 53))) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 930165504:
                if (!str.equals(A00(142, 25, 115))) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case 1566015601:
                if (!str.equals(A00(50, 19, 111))) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 1566016562:
                if (!str.equals(A00(69, 19, 10))) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case 1668750253:
                if (!str.equals(A00(216, 20, 127))) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 1693976202:
                if (!str.equals(A00(122, 20, 118))) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return new 0k();
            case 1:
                return new 0p(orVar.A0X);
            case 2:
                return new 0l();
            case 3:
                return new 0n();
            case 4:
                return new 0o();
            case 5:
                return new 0m(orVar.A0X);
            case 6:
            case 7:
                return new 0v(orVar.A0W, orVar.A03, -9223372036854775807L);
            case 8:
                return new 0u(orVar.A03, null);
            case 9:
                return new 0r(orVar.A0X);
            case 10:
                return new 0q();
            default:
                throw new IllegalArgumentException(A00(0, 50, 37));
        }
    }

    public final boolean AJc(or orVar) {
        String str = orVar.A0W;
        String mimeType = A00(236, 8, 34);
        if (!mimeType.equals(str)) {
            String mimeType2 = A00(244, 10, 53);
            if (!mimeType2.equals(str)) {
                String mimeType3 = A00(122, 20, 118);
                if (!mimeType3.equals(str)) {
                    String mimeType4 = A00(167, 21, 70);
                    if (!mimeType4.equals(str)) {
                        String mimeType5 = A00(216, 20, 127);
                        if (!mimeType5.equals(str)) {
                            String mimeType6 = A00(188, 28, 65);
                            if (!mimeType6.equals(str)) {
                                String mimeType7 = A00(50, 19, 111);
                                if (!mimeType7.equals(str)) {
                                    String mimeType8 = A00(142, 25, 115);
                                    if (!mimeType8.equals(str)) {
                                        String mimeType9 = A00(69, 19, 10);
                                        if (!mimeType9.equals(str)) {
                                            String mimeType10 = A00(88, 19, 24);
                                            if (!mimeType10.equals(str)) {
                                                String mimeType11 = A00(107, 15, 54);
                                                if (!mimeType11.equals(str)) {
                                                    return false;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
