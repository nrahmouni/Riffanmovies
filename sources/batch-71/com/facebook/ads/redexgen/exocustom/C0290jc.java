package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.4R;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.GN;
import com.facebook.ads.redexgen.X.GP;
import com.facebook.ads.redexgen.X.Kg;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0290jc implements GP {
    public static String[] A04 = {"sdKdmhexVnrlWGhX9TH5KtuHBxlX2", "B98Zkm438dg3YkwTFsWcwjYsIqopE2cW", "q7DFl2FydsE0DWNk8QJk98tFdBPGU17r", "uw89PlDwsU5CTp5ALy1o", "HmpI", "x0Unc4LQNUVImDERNKiE", "Klo4tVDdc3zNBBgsT3eAMryjwXw3w", "mmy2vPNb8zCZX"};
    public final int A00;
    public final int A01;
    public final 4J A02 = new 4J();
    public final 4R A03;

    public C0290jc(int i, 4R r3, int i2) {
        this.A00 = i;
        this.A03 = r3;
        this.A01 = i2;
    }

    private GN A00(4J r17, long j, long j2) {
        int iA00;
        int iA01;
        int iA0A = r17.A0A();
        long j3 = -1;
        long j4 = -1;
        long lastPcrTimeUsInRange = -9223372036854775807L;
        while (r17.A07() >= 188 && (iA01 = (iA00 = Kg.A00(r17.A0l(), r17.A09(), iA0A)) + 188) <= iA0A) {
            long jA01 = Kg.A01(r17, iA00, this.A00);
            if (jA01 != -9223372036854775807L) {
                long jA06 = this.A03.A06(jA01);
                if (jA06 > j) {
                    String[] strArr = A04;
                    if (strArr[1].charAt(12) == strArr[2].charAt(12)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A04;
                    strArr2[3] = "aExFpEIrb6zE8t35yvld";
                    strArr2[5] = "jMLoot3yN0lnttWSwPI3";
                    if (lastPcrTimeUsInRange == -9223372036854775807L) {
                        return GN.A04(jA06, j2);
                    }
                    return GN.A03(j2 + j3);
                }
                long j5 = jA06 + 100000;
                String[] strArr3 = A04;
                if (strArr3[1].charAt(12) != strArr3[2].charAt(12)) {
                    String[] strArr4 = A04;
                    strArr4[3] = "ZHgwZuqrkfLn2FTfbKUV";
                    strArr4[5] = "99YI6qOyfmrUQVvNk1ZB";
                    if (j5 > j) {
                        return GN.A03(((long) iA00) + j2);
                    }
                    j3 = iA00;
                    lastPcrTimeUsInRange = jA06;
                } else {
                    A04[4] = "5ynNf";
                    if (j5 > j) {
                        return GN.A03(((long) iA00) + j2);
                    }
                    j3 = iA00;
                    lastPcrTimeUsInRange = jA06;
                }
            }
            r17.A0f(iA01);
            j4 = iA01;
        }
        if (lastPcrTimeUsInRange != -9223372036854775807L) {
            return GN.A05(lastPcrTimeUsInRange, j2 + j4);
        }
        return GN.A03;
    }

    public final void AFA() {
        this.A02.A0i(4a.A07);
    }

    public final GN AIC(lN lNVar, long j) throws IOException {
        long jA8f = lNVar.A8f();
        int iMin = (int) Math.min(this.A01, lNVar.A8G() - jA8f);
        this.A02.A0d(iMin);
        lNVar.AG9(this.A02.A0l(), 0, iMin);
        return A00(this.A02, j, jA8f);
    }
}
