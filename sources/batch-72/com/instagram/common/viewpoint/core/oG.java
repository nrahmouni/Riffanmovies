package com.instagram.common.viewpoint.core;

import com.facebook.ads.redexgen.X.AZ;
import com.facebook.ads.redexgen.X.Ab;
import com.facebook.ads.redexgen.X.jA;
import com.facebook.ads.redexgen.X.ll;
import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@ElementTypesAreNonnullByDefault
public abstract class oG<K0, V0> {
    public static byte[] A00;

    static {
        A04();
    }

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 127);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{97, 116, 108, 97, 95, 112, 97, 96, 71, 97, 117, 111};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.oG != com.google.common.collect.MultimapBuilder<K0, V0> */
    public oG() {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.oG != com.google.common.collect.MultimapBuilder<K0, V0> */
    public /* synthetic */ oG(Ab ab) {
        this();
    }

    public static oF<Object> A00(int expectedKeys) {
        ll.A00(expectedKeys, A03(0, 12, 125));
        return new Ab(expectedKeys);
    }

    public static <K0> oF<K0> A01(Comparator<K0> comparator) {
        jA.A04(comparator);
        return new AZ(comparator);
    }

    public static oF<Comparable> A02() {
        return A01(oV.A03());
    }
}
