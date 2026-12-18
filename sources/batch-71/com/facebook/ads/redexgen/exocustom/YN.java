package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Rr;
import com.facebook.ads.redexgen.X.T6;
import com.facebook.ads.redexgen.X.TY;
import com.facebook.ads.redexgen.X.Tb;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class YN implements InterfaceC0170eb {
    public static byte[] A01;
    public final C0139cu A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{82, 39, 76, 72, 39, 90, 101, 101, 102, 39, 88, 101, 127, 126, 99, 100, 109, 39, 94, 101, 97, 111, 100, 12, 10, 28, 11, 84, 24, 30, 28, 23, 13};
    }

    public YN(C0139cu c0139cu) {
        this.A00 = c0139cu;
    }

    @Override // com.facebook.ads.redexgen.exocustom.InterfaceC0170eb
    public final Map<String, String> A6Y(boolean z) {
        HashMap map = new HashMap();
        if (!Rr.A00().A04()) {
            map.put(A00(0, 23, 64), TY.A00().A01(this.A00, true).A04());
        }
        map.put(A00(23, 10, 51), Tb.A06(new T6(this.A00), this.A00, z));
        return map;
    }
}
