package com.facebook.ads.androidx.media3.common;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.X.1Q;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.1h;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.3R;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.9m;
import com.facebook.ads.redexgen.X.9n;
import com.facebook.ads.redexgen.X.Am;
import com.instagram.common.viewpoint.core.oL;
import com.instagram.common.viewpoint.core.oN;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class Timeline implements 1S {
    public static String[] A00 = {"u1TV1j0aFj13GJQ9ixTagHG8KyMgbnog", "4GMeFBxldVuonExwkIPaDDi9I59L728Z", "hqD1wOYcZTmehOTQOtlNc0UQ2KV4ETaI", "yejsGunEYiKaKfUzobCfCtheJf3zEEcL", "wYd9LRHFlTpJXE3VqmNr3ySXFdmyeGzN", "VCegaKN739XbWKUaP5Uwy30Zmvr6QTeK", "Cr3igiuAIuu", "x89DN52UD2fFRZn9rQXfWzGYhaiJYHE1"};
    public static final Timeline A02 = new 9n();
    public static final String A05 = 4a.A0h(0);
    public static final String A03 = 4a.A0h(1);
    public static final String A04 = 4a.A0h(2);
    public static final 1R<Timeline> A01 = new 1R() { // from class: com.facebook.ads.redexgen.X.oP
        public final 1S A6X(Bundle bundle) {
            return Timeline.A02(bundle);
        }
    };

    public abstract int A06();

    public abstract int A07();

    public abstract int A0A(Object obj);

    public abstract oN A0I(int i, oN oNVar, boolean z);

    public abstract oL A0L(int i, oL oLVar, long j);

    public abstract Object A0M(int i);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.Timeline$Period> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.Timeline$Window> */
    public static 9m A02(Bundle bundle) {
        Am amA04 = A04(oL.A0J, 3R.A00(bundle, A05));
        Am amA05 = A04(oN.A08, 3R.A00(bundle, A03));
        int[] intArray = bundle.getIntArray(A04);
        if (intArray == null) {
            intArray = A05(amA04.size());
        }
        return new 9m(amA04, amA05, intArray);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1R != com.facebook.ads.androidx.media3.common.Bundleable$Creator<T extends com.facebook.ads.redexgen.X.1S> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1h != com.google.common.collect.ImmutableList$Builder<T extends com.facebook.ads.redexgen.X.1S> */
    public static <T extends 1S> Am<T> A04(1R<T> r4, IBinder iBinder) {
        if (iBinder == null) {
            return Am.A03();
        }
        1h r3 = new 1h();
        Am amA00 = 1Q.A00(iBinder);
        for (int i = 0; i < amA00.size(); i++) {
            r3.A04(r4.A6X((Bundle) amA00.get(i)));
        }
        return r3.A05();
    }

    public static int[] A05(int i) {
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = i2;
            int i3 = A00[1].charAt(20);
            if (i3 == 50) {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[2] = "bm1hpxiL8T70YPoy7qoC4X3DFFhRRvrI";
            strArr[4] = "ZU2doOYnXTdq2XyitRV5O0BVNSu1NLTL";
        }
        return iArr;
    }

    public int A08(int i, int i2, boolean z) {
        switch (i2) {
            case 0:
                if (i == A0C(z)) {
                    return -1;
                }
                return i + 1;
            case 1:
                return i;
            case 2:
                int iA0C = A0C(z);
                String[] strArr = A00;
                if (strArr[3].charAt(14) != strArr[5].charAt(14)) {
                    throw new RuntimeException();
                }
                A00[1] = "R0HEAX03GiDQUcMP0CiDD2yYG3qNGv8H";
                if (i == iA0C) {
                    return A0B(z);
                }
                return i + 1;
            default:
                throw new IllegalStateException();
        }
    }

    public final int A09(int i, oN oNVar, oL oLVar, int i2, boolean z) {
        int i3 = A0H(i, oNVar).A00;
        int windowIndex = A0K(i3, oLVar).A01;
        if (windowIndex == i) {
            int nextWindowIndex = A08(i3, i2, z);
            if (nextWindowIndex == -1) {
                return -1;
            }
            int windowIndex2 = A0K(nextWindowIndex, oLVar).A00;
            return windowIndex2;
        }
        int windowIndex3 = i + 1;
        return windowIndex3;
    }

    public int A0B(boolean z) {
        return A0N() ? -1 : 0;
    }

    public int A0C(boolean z) {
        if (A0N()) {
            return -1;
        }
        return A07() - 1;
    }

    @Deprecated
    public final Pair<Object, Long> A0D(oL oLVar, oN oNVar, int i, long j) {
        return A0E(oLVar, oNVar, i, j);
    }

    public final Pair<Object, Long> A0E(oL oLVar, oN oNVar, int i, long j) {
        return (Pair) 3M.A01(A0G(oLVar, oNVar, i, j, 0L));
    }

    @Deprecated
    public final Pair<Object, Long> A0F(oL oLVar, oN oNVar, int i, long j, long j2) {
        return A0G(oLVar, oNVar, i, j, j2);
    }

    public final Pair<Object, Long> A0G(oL oLVar, oN oNVar, int i, long j, long j2) {
        3M.A00(i, 0, A07());
        A0L(i, oLVar, j2);
        if (j == -9223372036854775807L) {
            j = oLVar.A05();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = oLVar.A00;
        A0H(i2, oNVar);
        while (i2 < oLVar.A01 && oNVar.A02 != j && A0H(i2 + 1, oNVar).A02 <= j) {
            i2++;
        }
        A0I(i2, oNVar, true);
        long jMin = j - oNVar.A02;
        if (oNVar.A01 != -9223372036854775807L) {
            long j3 = oNVar.A01;
            if (A00[1].charAt(20) == '2') {
                throw new RuntimeException();
            }
            A00[1] = "slEcDLMOMSnRw8lzrIQwxe9jf9tcgTic";
            jMin = Math.min(jMin, j3 - 1);
        }
        return Pair.create(3M.A01(oNVar.A04), Long.valueOf(Math.max(0L, jMin)));
    }

    public final oN A0H(int i, oN oNVar) {
        return A0I(i, oNVar, false);
    }

    public oN A0J(Object obj, oN oNVar) {
        return A0I(A0A(obj), oNVar, true);
    }

    public final oL A0K(int i, oL oLVar) {
        return A0L(i, oLVar, 0L);
    }

    public final boolean A0N() {
        return A07() == 0;
    }

    public final boolean A0O(int i, oN oNVar, oL oLVar, int i2, boolean z) {
        return A09(i, oNVar, oLVar, i2, z) == -1;
    }

    public final boolean equals(Object obj) {
        int iA0C;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeline)) {
            return false;
        }
        Timeline timeline = (Timeline) obj;
        if (timeline.A07() != A07() || timeline.A06() != A06()) {
            return false;
        }
        oL oLVar = new oL();
        oN oNVar = new oN();
        oL window = new oL();
        oN otherPeriod = new oN();
        for (int i = 0; i < A07(); i++) {
            if (!A0K(i, oLVar).equals(timeline.A0K(i, window))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < A06(); i2++) {
            boolean zEquals = A0I(i2, oNVar, true).equals(timeline.A0I(i2, otherPeriod, true));
            if (A00[6].length() != 11) {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[7] = "LCXdoHEXleHtD1UyLVprjOGqC7qnADXU";
            strArr[0] = "np8LEsRhRemsbbWWIjAQc1GjKbBRdfRS";
            if (!zEquals) {
                return false;
            }
        }
        int iA0B = A0B(true);
        if (iA0B != timeline.A0B(true) || (iA0C = A0C(true)) != timeline.A0C(true)) {
            return false;
        }
        while (iA0B != iA0C) {
            int iA08 = A08(iA0B, 0, true);
            if (iA08 != timeline.A08(iA0B, 0, true)) {
                return false;
            }
            iA0B = iA08;
        }
        return true;
    }

    public final int hashCode() {
        oL oLVar = new oL();
        oN oNVar = new oN();
        int result = 7 * 31;
        int i = result + A07();
        for (int i2 = 0; i2 < A07(); i2++) {
            oL window = A0K(i2, oLVar);
            i = (i * 31) + window.hashCode();
        }
        int result2 = i * 31;
        int i3 = result2 + A06();
        for (int i4 = 0; i4 < A06(); i4++) {
            i3 = (i3 * 31) + A0I(i4, oNVar, true).hashCode();
        }
        int iA0B = A0B(true);
        while (iA0B != -1) {
            int windowIndex = i3 * 31;
            i3 = windowIndex + iA0B;
            iA0B = A08(iA0B, 0, true);
        }
        return i3;
    }
}
