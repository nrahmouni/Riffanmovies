package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.8I;
import com.facebook.ads.redexgen.X.8i;
import com.facebook.ads.redexgen.X.8x;
import com.facebook.ads.redexgen.X.8y;
import com.facebook.ads.redexgen.X.B1;
import com.facebook.ads.redexgen.X.HK;
import com.facebook.ads.redexgen.X.or;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.me, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0359me implements B1 {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 45);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{40, 29, 29, 12, 4, 25, 29, 12, 13, 73, 29, 6, 73, 10, 27, 12, 8, 29, 12, 73, 13, 12, 10, 6, 13, 12, 27, 73, 15, 6, 27, 73, 28, 7, 26, 28, 25, 25, 6, 27, 29, 12, 13, 73, 36, 32, 36, 44, 73, 29, 16, 25, 12, 83, 73, 25, 8, 8, 20, 17, 27, 25, 12, 17, 23, 22, 87, 17, 28, 75, 19, 2, 2, 30, 27, 17, 19, 6, 27, 29, 28, 93, 10, 95, 23, 31, 1, 21, 5, 20, 20, 8, 13, 7, 5, 16, 13, 11, 10, 75, 28, 73, 13, 7, 29, 58, 43, 43, 55, 50, 56, 58, 47, 50, 52, 53, 116, 35, 118, 40, 56, 47, 62, 104, 110};
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x000b */
    public final HK A5B(or orVar) {
        byte b;
        String str = orVar.A0W;
        if (str != null) {
            switch (str.hashCode()) {
                case -1348231605:
                    String mimeType = A00(88, 17, 73);
                    if (!str.equals(mimeType)) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case -1248341703:
                    String mimeType2 = A00(55, 15, 85);
                    if (!str.equals(mimeType2)) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case 1154383568:
                    String mimeType3 = A00(70, 18, 95);
                    if (!str.equals(mimeType3)) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 1652648887:
                    String mimeType4 = A00(105, 20, 118);
                    if (!str.equals(mimeType4)) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    return new 8i();
                case 1:
                    return new 8y();
                case 2:
                    return new 8I();
                case 3:
                    return new 8x();
            }
        }
        StringBuilder sb = new StringBuilder();
        String mimeType5 = A00(0, 55, 68);
        throw new IllegalArgumentException(sb.append(mimeType5).append(str).toString());
    }

    public final boolean AJc(or orVar) {
        String str = orVar.A0W;
        String mimeType = A00(55, 15, 85);
        if (!mimeType.equals(str)) {
            String mimeType2 = A00(70, 18, 95);
            if (!mimeType2.equals(str)) {
                String mimeType3 = A00(105, 20, 118);
                if (!mimeType3.equals(str)) {
                    String mimeType4 = A00(88, 17, 73);
                    if (!mimeType4.equals(str)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
