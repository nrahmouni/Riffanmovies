package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.H1;
import com.facebook.ads.redexgen.X.KJ;
import com.facebook.ads.redexgen.X.Ka;
import com.facebook.ads.redexgen.X.Ke;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0304jr implements KJ {
    public static byte[] A06;
    public int A00;
    public int A01;
    public long A02 = -9223372036854775807L;
    public boolean A03;
    public final List<Ka> A04;
    public final H1[] A05;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{1, 16, 16, 12, 9, 3, 1, 20, 9, 15, 14, -49, 4, 22, 2, 19, 21, 2, 19};
    }

    public C0304jr(List<Ka> list) {
        this.A04 = list;
        this.A05 = new H1[list.size()];
    }

    private boolean A02(4J r3, int i) {
        if (r3.A07() == 0) {
            return false;
        }
        if (r3.A0I() != i) {
            this.A03 = false;
        }
        this.A00--;
        return this.A03;
    }

    public final void A52(4J r7) {
        if (this.A03) {
            if (this.A00 == 2 && !A02(r7, 32)) {
                return;
            }
            if (this.A00 == 1 && !A02(r7, 0)) {
                return;
            }
            int iA09 = r7.A09();
            int iA07 = r7.A07();
            for (H1 h1 : this.A05) {
                r7.A0f(iA09);
                h1.AI7(r7, iA07);
            }
            int dataPosition = this.A01;
            this.A01 = dataPosition + iA07;
        }
    }

    public final void A5U(GY gy, Ke ke) {
        for (int i = 0; i < i; i++) {
            Ka ka = this.A04.get(i);
            ke.A05();
            H1 h1AJh = gy.AJh(ke.A03(), 3);
            h1AJh.A6W(new 2D().A0y(ke.A04()).A11(A00(0, 19, 111)).A12(Collections.singletonList(ka.A02)).A10(ka.A01).A14());
            this.A05[i] = h1AJh;
        }
    }

    public final void AG5() {
        if (this.A03) {
            if (this.A02 != -9223372036854775807L) {
                for (H1 h1 : this.A05) {
                    h1.AIA(this.A02, 1, this.A01, 0, null);
                }
            }
            this.A03 = false;
        }
    }

    public final void AG6(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.A03 = true;
        if (j != -9223372036854775807L) {
            this.A02 = j;
        }
        this.A01 = 0;
        this.A00 = 2;
    }

    public final void AIL() {
        this.A03 = false;
        this.A02 = -9223372036854775807L;
    }
}
