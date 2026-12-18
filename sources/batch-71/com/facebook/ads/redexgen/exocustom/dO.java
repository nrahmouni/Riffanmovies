package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3n;
import com.facebook.ads.redexgen.X.3o;
import com.facebook.ads.redexgen.X.DU;
import com.facebook.ads.redexgen.X.DX;
import com.facebook.ads.redexgen.X.E1;
import com.facebook.ads.redexgen.X.Tf;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class dO {
    public static byte[] A09;
    public final E1 A02;
    public final h8 A05;
    public final String A06;
    public final Map<String, String> A07;
    public final boolean A08;
    public final DU A04 = new 3o(this);
    public final DX A03 = new 3n(this);
    public int A01 = 0;
    public int A00 = 0;

    static {
        A04();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 31);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A09 = new byte[]{-116, -99, -116, -107, -101, -122, -112, -107, -117, -116, -97, 3, 15, -2, 10, 2, -4, 0, 12, 18, 11, 17, -90, -78, -95, -83, -91, -77};
    }

    public dO(E1 e1, String str, boolean z, Map<String, String> map) {
        this.A06 = str;
        this.A02 = e1;
        this.A07 = map;
        this.A08 = z;
        this.A05 = new h8(this.A06);
        this.A02.getEventBus().A03(new Tf[]{this.A04, this.A03});
    }

    public static /* synthetic */ int A00(dO dOVar) {
        int i = dOVar.A01;
        dOVar.A01 = i + 1;
        return i;
    }

    public final Map<String, String> A06() {
        String strA01 = h8.A01(this.A05.A03());
        HashMap map = new HashMap();
        if (this.A07 != null) {
            map.putAll(this.A07);
        }
        if (strA01 == null) {
            strA01 = A02(0, 0, 25);
        }
        map.put(A02(22, 6, 33), strA01);
        map.put(A02(11, 11, 126), String.valueOf(this.A01));
        int i = this.A00 + 1;
        this.A00 = i;
        map.put(A02(0, 11, 8), String.valueOf(i));
        return map;
    }

    public final void A07() {
        this.A02.getEventBus().A04(new Tf[]{this.A04, this.A03});
    }
}
