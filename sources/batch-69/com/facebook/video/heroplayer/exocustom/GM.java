package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Vt;
import com.facebook.ads.redexgen.X.eU;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class GM extends Vt {
    public static byte[] A02;
    public static String[] A03 = {"MrnT4Eks85vPuqQr37JMtu4NfaYgfi6f", "zfkVjNlCcNBydFIcz2mD", "Bee43nRREoDmuohWbk", "LYOPzNoZy5N5VpEZxT", "78Vp0AX9Eb5UezJBTqKvLg5S66jER", "qnB2IM", "Ag3pKfa1yi0C6RoVnqVP", "pygY9b2"};
    public final /* synthetic */ C4K A00;
    public final /* synthetic */ C3Q A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = bArrCopyOfRange[i4];
            if (A03[4].length() != 29) {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[2] = "zTo8qTO106BkbxhANT";
            strArr[3] = "z1bPe1QyN1GViRGZCE";
            bArrCopyOfRange[i4] = (byte) ((b - i3) - 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{125, -80, -95, -95, -96, -83, -92, -87, -94, 91, -92, -87, -97, -96, -95, -92, -87, -92, -81, -96, -89, -76};
    }

    static {
        A01();
    }

    public GM(C4K c4k, C3Q c3q) {
        this.A00 = c4k;
        this.A01 = c3q;
    }

    public final void A07() {
        if (this.A00.A0X.getState() == eU.A02) {
            E1 e1 = this.A00.A0X;
            String[] strArr = A03;
            if (strArr[7].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            A03[1] = "EIUkH3ntVfUyNEjhHXbRpTHh";
            if (e1.getCurrentPositionInMillis() == A00()) {
                this.A00.A0V.AFg(A00(0, 22, 44));
            }
        }
    }
}
