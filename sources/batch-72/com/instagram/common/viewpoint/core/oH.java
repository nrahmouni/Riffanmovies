package com.instagram.common.viewpoint.core;

import android.os.Bundle;
import com.facebook.ads.androidx.media3.common.Format;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.2h;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.3S;
import com.facebook.ads.redexgen.X.44;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.i1;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class oH implements 1S {
    public static byte[] A05;
    public static final 1R<oH> A06;
    public static final String A07;
    public static final String A08;
    public int A00;
    public final int A01;
    public final int A02;
    public final String A03;
    public final C0016or[] A04;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A05 = new byte[]{95, 28, 16, 18, 29, 22, 17, 26, 27, 95, 22, 17, 95, 16, 17, 26, 95, 43, 13, 30, 28, 20, 56, 13, 16, 10, 15, 69, 95, 88, 100, 99, 107, 55, 49, 34, 32, 40, 99, 112, 119, 127, 35, 37, 54, 52, 60, 119, 103, 126, 119, 54, 57, 51, 119, 112, 62, 106, 71, 72, 72, 75, 92, 75, 64, 90, 14, 22, 48, 35, 33, 41, 5, 48, 45, 55, 50, 50, 63, 48, 57, 43, 63, 57, 59, 45, 40, 53, 54, 63, 122, 60, 54, 59, 61, 41, 61, 38, 44};
    }

    static {
        A05();
        A07 = 4a.A0h(0);
        A08 = 4a.A0h(1);
        A06 = new 1R() { // from class: com.facebook.ads.redexgen.X.oI
            public final 1S A6X(Bundle bundle) {
                return oH.A01(bundle);
            }
        };
    }

    public oH(String str, C0016or... c0016orArr) {
        3M.A07(c0016orArr.length > 0);
        this.A03 = str;
        this.A04 = c0016orArr;
        this.A01 = c0016orArr.length;
        int iA01 = 2h.A01(c0016orArr[0].A0W);
        this.A02 = iA01 == -1 ? 2h.A01(c0016orArr[0].A0S) : iA01;
        A04();
    }

    public oH(C0016or... c0016orArr) {
        this(A02(0, 0, 114), c0016orArr);
    }

    public static int A00(int i) {
        return i | 16384;
    }

    public static /* synthetic */ oH A01(Bundle bundle) {
        List listA01;
        List<Format> formats = bundle.getParcelableArrayList(A07);
        if (formats == null) {
            listA01 = i1.A01();
        } else {
            listA01 = 3S.A01(C0016or.A0b, formats);
        }
        String id = bundle.getString(A08, A02(0, 0, 114));
        return new oH(id, (C0016or[]) listA01.toArray(new C0016or[0]));
    }

    public static String A03(String str) {
        return (str == null || str.equals(A02(96, 3, 71))) ? A02(0, 0, 114) : str;
    }

    private void A04() {
        String strA03 = A03(this.A04[0].A0V);
        int iA00 = A00(this.A04[0].A0E);
        for (int i = 1; i < this.A04.length; i++) {
            String language = this.A04[i].A0V;
            if (!strA03.equals(A03(language))) {
                String str = this.A04[0].A0V;
                String str2 = this.A04[i].A0V;
                String language2 = A02(77, 9, 81);
                A06(language2, str, str2, i);
                return;
            }
            if (iA00 != A00(this.A04[i].A0E)) {
                String binaryString = Integer.toBinaryString(this.A04[0].A0E);
                String binaryString2 = Integer.toBinaryString(this.A04[i].A0E);
                String language3 = A02(86, 10, 85);
                A06(language3, binaryString, binaryString2, i);
                return;
            }
        }
    }

    public static void A06(String str, String str2, String str3, int i) {
        44.A08(A02(67, 10, 77), A02(0, 0, 114), new IllegalStateException(A02(57, 10, 33) + str + A02(0, 30, 112) + str2 + A02(39, 17, 88) + str3 + A02(30, 9, 76) + i + A02(56, 1, 24)));
    }

    public final int A07(C0016or c0016or) {
        for (int i = 0; i < i; i++) {
            if (c0016or == this.A04[i]) {
                return i;
            }
        }
        return -1;
    }

    public final C0016or A08(int i) {
        return this.A04[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        oH oHVar = (oH) obj;
        return this.A03.equals(oHVar.A03) && Arrays.equals(this.A04, oHVar.A04);
    }

    public final int hashCode() {
        if (this.A00 == 0) {
            int result = this.A03.hashCode();
            this.A00 = (((17 * 31) + result) * 31) + Arrays.hashCode(this.A04);
        }
        int result2 = this.A00;
        return result2;
    }
}
