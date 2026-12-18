package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.lN;
import com.facebook.ads.redexgen.X.lV;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class GQ {
    public static byte[] A04;
    public static String[] A05 = {"uP2VmRjmPrkQ", "gRGWgf4lLYF9Rif8PQPDNbGokb9BUMtV", "bSjOyzwe8Lqn79dPeHIi8kfJVgfNJaEZ", "7R1XMZQjg8S2TiXm1wE8kLqT1leJFKD3", "sD", "qKJRf3b", "Q40N8hoONMcQBFaHNU", "iAP6W7CwppN1UlUQVXHbR"};
    public GK A00;
    public final int A01;
    public final lV A02;
    public final GP A03;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{7, 32, 56, 47, 34, 39, 42, 110, 45, 47, 61, 43};
    }

    static {
        A03();
    }

    public GQ(GL gl, GP gp, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.A03 = gp;
        this.A01 = i;
        this.A02 = new lV(gl, j, j2, j3, j4, j5, j6);
    }

    private final int A00(lN lNVar, long j, C0416Gt c0416Gt) {
        if (j != lNVar.A8f()) {
            c0416Gt.A00 = j;
            return 1;
        }
        if (A05[5].length() != 7) {
            throw new RuntimeException();
        }
        A05[4] = "eb0wJDSKJb6zWnRAqReB9UTGfXv";
        return 0;
    }

    private final GK A01(long j) {
        return new GK(j, this.A02.A05(j), lV.A00(this.A02), lV.A01(this.A02), lV.A02(this.A02), lV.A03(this.A02), lV.A04(this.A02));
    }

    private final void A04(boolean z, long j) {
        this.A00 = null;
        this.A03.AFA();
    }

    private final boolean A05(lN lNVar, long j) throws IOException {
        long jA8f = j - lNVar.A8f();
        if (jA8f >= 0 && jA8f <= 262144) {
            lNVar.AJJ((int) jA8f);
            return true;
        }
        return false;
    }

    public final int A06(lN lNVar, C0416Gt c0416Gt) throws IOException {
        while (true) {
            GK gk = (GK) C3M.A02(this.A00);
            long jA01 = gk.A01();
            long jA00 = gk.A00();
            long jA02 = gk.A02();
            if (jA00 - jA01 <= this.A01) {
                A04(false, jA01);
                String[] strArr = A05;
                if (strArr[3].charAt(1) != strArr[1].charAt(1)) {
                    throw new RuntimeException();
                }
                A05[5] = "cjf3Phs";
                return A00(lNVar, jA01, c0416Gt);
            }
            if (!A05(lNVar, jA02)) {
                return A00(lNVar, jA02, c0416Gt);
            }
            lNVar.AI1();
            GN gnAIC = this.A03.AIC(lNVar, gk.A04());
            switch (gnAIC.A00) {
                case -3:
                    A04(false, jA02);
                    return A00(lNVar, jA02, c0416Gt);
                case -2:
                    gk.A0D(gnAIC.A02, gnAIC.A01);
                    break;
                case -1:
                    gk.A0C(gnAIC.A02, gnAIC.A01);
                    break;
                case 0:
                    A05(lNVar, gnAIC.A01);
                    long floorPosition = gnAIC.A01;
                    A04(true, floorPosition);
                    return A00(lNVar, gnAIC.A01, c0416Gt);
                default:
                    throw new IllegalStateException(A02(0, 12, 109));
            }
        }
    }

    public final lV A07() {
        return this.A02;
    }

    public final void A08(long j) {
        if (this.A00 != null && this.A00.A03() == j) {
            return;
        }
        this.A00 = A01(j);
    }

    public final boolean A09() {
        return this.A00 != null;
    }
}
