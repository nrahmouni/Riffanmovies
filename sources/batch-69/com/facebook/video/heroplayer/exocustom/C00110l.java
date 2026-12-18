package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.J7;
import com.facebook.ads.redexgen.X.K2;
import com.facebook.ads.redexgen.X.KB;
import com.facebook.ads.redexgen.X.k4;
import com.facebook.ads.redexgen.X.kM;
import com.facebook.ads.redexgen.X.o2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00110l extends AbstractC01897k {
    public static byte[] A02;
    public final C4J A00;
    public final K2 A01;

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 125);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{22, 59, 48, 60, 58, 61, 57, 50, 65, 50, -19, 26, 61, 1, 36, 50, 47, 67, 65, 65, -19, 33, 60, 61, -19, 25, 50, 67, 50, 57, -19, 47, 60, 69, -19, 53, 50, 46, 49, 50, 63, -19, 51, 60, 66, 59, 49, -5, 47, 84, 73, 85, 83, 86, 82, 75, 90, 75, 6, 92, 90, 90, 6, 73, 91, 75, 6, 72, 85, 94, 6, 78, 75, 71, 74, 75, 88, 6, 76, 85, 91, 84, 74, 20, 62, 97, 37, 72, 86, 83, 103, 101, 101, 53, 86, 84, 96, 85, 86, 99};
    }

    public C00110l() {
        super(A01(84, 16, 116));
        this.A00 = new C4J();
        this.A01 = new K2();
    }

    public static o2 A00(C4J c4j, int i) throws kM {
        C3C c3cA08 = null;
        CharSequence charSequenceA01 = null;
        while (i > 0) {
            if (i >= 8) {
                int iA0C = c4j.A0C();
                int boxType = c4j.A0C();
                int boxSize = iA0C - 8;
                String strA0r = AbstractC01014a.A0r(c4j.A0l(), c4j.A09(), boxSize);
                c4j.A0g(boxSize);
                i = (i - 8) - boxSize;
                if (boxType == 1937011815) {
                    c3cA08 = KB.A08(strA0r);
                } else if (boxType == 1885436268) {
                    charSequenceA01 = KB.A07(null, strA0r.trim(), Collections.emptyList());
                }
            } else {
                throw new kM(A01(48, 36, 105));
            }
        }
        if (charSequenceA01 == null) {
            charSequenceA01 = A01(0, 0, 70);
        }
        if (c3cA08 != null) {
            C3C cueBuilder = c3cA08.A0G(charSequenceA01);
            return cueBuilder.A0H();
        }
        return KB.A09(charSequenceA01);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01897k
    public final J7 A0g(byte[] bArr, int i, boolean z) throws kM {
        this.A00.A0j(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.A00.A07() > 0) {
            if (this.A00.A07() >= 8) {
                int boxType = this.A00.A0C();
                int boxSize = this.A00.A0C();
                if (boxSize == 1987343459) {
                    arrayList.add(A00(this.A00, boxType - 8));
                } else {
                    this.A00.A0g(boxType - 8);
                }
            } else {
                throw new kM(A01(0, 48, 80));
            }
        }
        return new k4(arrayList);
    }
}
