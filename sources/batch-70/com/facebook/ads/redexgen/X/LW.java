package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class LW implements Yf {
    public static byte[] A01;
    public static String[] A02 = {"8F1ylXiPLmOJlxHuSB0OfTD8ERnub0Jc", "S6BOYeNFrgFu99vNdASrFyo", "dJPilyeR7SZ6Rr21hdX", "myhsKKLHgmC4nogMMn1nxIO", "jSXY2xjzyKT8sDO", "m4o2VQ2UIP9pfbMg6FrqdCCZlyPN5tpn", "ArrKoNW9WxnAbKv8I1vfh8MoVmXkp7wv", "MU6Xe0UyfSgNRnTq3TqZG"};
    public final /* synthetic */ Yd A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{1, 13, 15, 76, 4, 3, 1, 7, 0, 13, 13, 9, 76, 3, 6, 17, 76, 3, 6, 16, 7, 18, 13, 16, 22, 11, 12, 5, 76, 36, 43, 44, 43, 49, 42, 61, 35, 38, 61, 48, 39, 50, 45, 48, 54, 43, 44, 37, 61, 36, 46, 45, 53};
    }

    static {
        A01();
    }

    public LW(Yd yd) {
        this.A00 = yd;
    }

    public final void A4v() {
        if (Yd.A0A(this.A00) != null) {
            Yd.A0A(this.A00).A4b(A00(0, 53, 115));
        }
    }

    public final void A4w() {
        this.A00.A0O();
        if (Yd.A0B(this.A00) != null) {
            Yd.A0B(this.A00).AF0(true);
        }
        Yd.A0H(this.A00);
    }

    public final void A9U() {
        if (Yd.A08(this.A00) == null) {
            A4w();
            if (A02[0].charAt(15) == 'S') {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[1] = "E4Sw3glaT0j7tztglKcmJ4X";
            strArr[3] = "i6sG1P4DTWmVPFfNkRQLKmp";
            return;
        }
        Yd.A03(this.A00);
        if (Yd.A08(this.A00).A02() == null) {
            Yd.A0I(this.A00);
        } else {
            Yd.A0J(this.A00, Yd.A08(this.A00).A02());
        }
        if (U7.A2S(Yd.A09(this.A00))) {
            this.A00.performAccessibilityAction(128, null);
        }
    }

    public final void AAg() {
        if (!TextUtils.isEmpty(Yd.A04(this.A00).A0I())) {
            WN.A0O(new WN(), Yd.A09(this.A00), WQ.A00(Yd.A04(this.A00).A0I()), Yd.A0C(this.A00));
        }
        Yd.A07(this.A00).A04();
    }

    public final void AAh() {
        this.A00.A0O();
        if (Yd.A0B(this.A00) != null) {
            Yd.A0B(this.A00).AF0(true);
        }
        if (!TextUtils.isEmpty(Yd.A04(this.A00).A0C())) {
            WN.A0O(new WN(), Yd.A09(this.A00), WQ.A00(Yd.A04(this.A00).A0C()), Yd.A0C(this.A00));
        }
        Yd.A07(this.A00).A06();
        Yd.A0H(this.A00);
    }

    public final void AEC(O4 o4) {
        O6 o6A0B;
        Yd.A02(this.A00);
        Yd.A06(this.A00, o4);
        if (Yd.A05(this.A00) == O4.A04) {
            o6A0B = Yd.A04(this.A00).A0A();
        } else {
            Yd yd = this.A00;
            if (A02[0].charAt(15) != 'S') {
                String[] strArr = A02;
                strArr[6] = "aVWWA7RlXQ4WxwD1lKH3adLgfY6YTeho";
                strArr[5] = "uW2I9G42iXHj1OU85KkNtz4HKFKkrOfh";
                o6A0B = Yd.A04(yd).A0B();
            } else {
                o6A0B = Yd.A04(yd).A0B();
            }
        }
        Yd yd2 = this.A00;
        String[] strArr2 = A02;
        if (strArr2[6].charAt(11) == strArr2[5].charAt(11)) {
            throw new RuntimeException();
        }
        String[] strArr3 = A02;
        strArr3[1] = "uGU0gkKbqe2rkd9hIKZj6BU";
        strArr3[3] = "Cw3GzUJKwEhWx9AKZcDfceI";
        Yd.A0J(yd2, o6A0B);
    }

    public final void AEP(O6 o6) {
        Yd.A02(this.A00);
        Yd.A07(this.A00).A07(o6.A01());
        if (o6.A05().isEmpty()) {
            Yd.A0K(this.A00, o6);
            return;
        }
        Yd yd = this.A00;
        String[] strArr = A02;
        if (strArr[2].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[6] = "wullz3k0Ma2cYDBinBI95xBWIfHYuzlI";
        strArr2[5] = "wkJ6jlNGXVBBqnzofRVuEUhlZdNAnE5y";
        Yd.A0J(yd, o6);
    }
}
