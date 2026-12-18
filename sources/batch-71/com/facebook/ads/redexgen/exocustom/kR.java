package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.2i;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.GX;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.Ga;
import com.facebook.ads.redexgen.X.Gb;
import com.facebook.ads.redexgen.X.Gt;
import com.facebook.ads.redexgen.X.H1;
import com.facebook.ads.redexgen.X.Iv;
import com.facebook.ads.redexgen.X.Iz;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class kR implements GX {
    public static byte[] A03;
    public static String[] A04 = {"IFBRawCVF0AWJOiiVagp2bzm1iWWQKSj", "auHMqC8YUXWsvqiTg7", "x05hwyQceYKgfv4KdHsaZDzMFYGIFABO", "EiWauAjA92n8uYBsDF1eTop4V9uY", "nHLlm8XHOjaWHtwU5p4BIc0GM3UweWlu", "dBwF9hq9j3gGLabp", "n4a5QuSOEmxq5i2DA2", "Zy0ftHIbrTR5qGqkd"};
    public static final Gb A05;
    public GY A00;
    public Iz A01;
    public boolean A02;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A04[3].length() == 20) {
                throw new RuntimeException();
            }
            A04[3] = "IEdap1c7a0gADNuxefg";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 36);
            i4++;
        }
    }

    public static void A02() {
        A03 = new byte[]{96, 71, 79, 74, 67, 66, 6, 82, 73, 6, 66, 67, 82, 67, 84, 75, 79, 72, 67, 6, 68, 79, 82, 85, 82, 84, 67, 71, 75, 6, 82, 95, 86, 67};
    }

    static {
        A02();
        A05 = new Gb() { // from class: com.facebook.ads.redexgen.X.kS
            public final GX[] A5F() {
                return kR.A04();
            }

            public final /* synthetic */ GX[] A5G(Uri uri, Map map) {
                return Ga.A01(this, uri, map);
            }
        };
    }

    public static 4J A00(4J r1) {
        r1.A0f(0);
        return r1;
    }

    @EnsuresNonNullIf(expression = {"streamReader"}, result = true)
    private boolean A03(lN lNVar) throws IOException {
        Iv iv = new Iv();
        if (!iv.A05(lNVar, true) || (iv.A04 & 2) != 2) {
            return false;
        }
        int length = Math.min(iv.A00, 8);
        4J r1 = new 4J(length);
        lNVar.AG9(r1.A0l(), 0, length);
        if (kT.A01(A00(r1))) {
            this.A01 = new kT();
        } else if (kO.A06(A00(r1))) {
            this.A01 = new kO();
        } else {
            if (!kQ.A02(A00(r1))) {
                return false;
            }
            this.A01 = new kQ();
        }
        return true;
    }

    public static /* synthetic */ GX[] A04() {
        return new GX[]{new kR()};
    }

    public final void AA4(GY gy) {
        this.A00 = gy;
    }

    public final int AGb(lN lNVar, Gt gt) throws IOException {
        3M.A02(this.A00);
        if (this.A01 == null) {
            if (A03(lNVar)) {
                lNVar.AI1();
            } else {
                throw 2i.A01(A01(0, 34, 2), null);
            }
        }
        boolean z = this.A02;
        if (A04[0].charAt(6) == 'U') {
            throw new RuntimeException();
        }
        A04[5] = "ISTJLhLpuA8o4P7J";
        if (!z) {
            H1 h1AJh = this.A00.AJh(0, 1);
            this.A00.A6G();
            this.A01.A08(this.A00, h1AJh);
            this.A02 = true;
        }
        return this.A01.A04(lNVar, gt);
    }

    public final void AGr() {
    }

    public final void AIM(long j, long j2) {
        if (this.A01 != null) {
            this.A01.A07(j, j2);
        }
    }

    public final boolean AJL(lN lNVar) throws IOException {
        try {
            return A03(lNVar);
        } catch (2i unused) {
            return false;
        }
    }
}
