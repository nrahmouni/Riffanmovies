package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import android.util.Pair;
import com.facebook.ads.redexgen.X.2i;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.44;
import com.facebook.ads.redexgen.X.GX;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.Ga;
import com.facebook.ads.redexgen.X.Gb;
import com.facebook.ads.redexgen.X.Gt;
import com.facebook.ads.redexgen.X.H1;
import com.facebook.ads.redexgen.X.H9;
import com.facebook.ads.redexgen.X.Kj;
import com.facebook.ads.redexgen.X.Kl;
import com.facebook.ads.redexgen.X.Kn;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class jT implements GX {
    public static byte[] A07;
    public static String[] A08 = {"DwCwNe", "sWjhkz5Jk0aFlWxF8RAhYepliqmDVBH5", "fJB4aZ6fjAPSNUZta8hrgw0qJ7r8hoM5", "QGFmFhkJVom57VKObFa8uqUV9", "rnOb7nHa90E2wPIfOCxC", "at6D0iA1D4bxl", "SWjjSn0lfORi", "B3tBBFyQt38AAQleoY5s"};
    public static final Gb A09;
    public GY A04;
    public H1 A05;
    public Kj A06;
    public int A01 = 0;
    public long A03 = -1L;
    public int A00 = -1;
    public long A02 = -1L;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 34);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A07 = new byte[]{87, 91, 2, 39, 50, 39, 102, 35, 62, 37, 35, 35, 34, 53, 102, 47, 40, 54, 51, 50, 102, 42, 35, 40, 33, 50, 46, 124, 102, 39, 28, 1, 7, 2, 2, 29, 0, 6, 23, 22, 82, 37, 51, 36, 82, 20, 29, 0, 31, 19, 6, 82, 6, 11, 2, 23, 72, 82, 127, 68, 89, 95, 90, 90, 69, 88, 94, 79, 78, 10, 69, 88, 10, 95, 68, 88, 79, 73, 69, 77, 68, 67, 80, 79, 78, 10, 93, 75, 92, 10, 76, 67, 70, 79, 10, 94, 83, 90, 79, 4, 103, 81, 70, 117, 72, 68, 66, 81, 83, 68, 95, 66, 17, 5, 20, 25, 31, 95, 23, 71, 65, 65, 93, 17, 28, 17, 7, 127, 107, 122, 119, 113, 49, 121, 41, 47, 47, 51, 115, 114, 127, 105, 55, 35, 50, 63, 57, 121, 36, 55, 33};
    }

    static {
        A03();
        A09 = new Gb() { // from class: com.facebook.ads.redexgen.X.jW
            public final GX[] A5F() {
                return jT.A08();
            }

            public final /* synthetic */ GX[] A5G(Uri uri, Map map) {
                return Ga.A01(this, uri, map);
            }
        };
    }

    private int A00(lN lNVar) throws IOException {
        3M.A08(this.A02 != -1);
        return ((Kj) 3M.A01(this.A06)).AI9(lNVar, this.A02 - lNVar.A8f()) ? -1 : 0;
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    private void A02() {
        3M.A02(this.A05);
    }

    private void A04(lN lNVar) throws IOException {
        3M.A08(lNVar.A8f() == 0);
        int i = this.A00;
        if (A08[5].length() != 13) {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[7] = "oJOrgM3DzNUfWcxP3ghI";
        strArr[4] = "cZhhMb4kvP2y4vGeSU9A";
        if (i != -1) {
            lNVar.AJJ(this.A00);
            this.A01 = 4;
        } else {
            if (Kn.A06(lNVar)) {
                lNVar.AJJ((int) (lNVar.A8a() - lNVar.A8f()));
                this.A01 = 1;
                return;
            }
            throw 2i.A01(A01(58, 42, 8), null);
        }
    }

    @RequiresNonNull({"extractorOutput", "trackOutput"})
    private void A05(lN lNVar) throws IOException {
        Kl wavFormat = Kn.A02(lNVar);
        if (wavFormat.A03 == 17) {
            this.A06 = new jV(this.A04, this.A05, wavFormat);
        } else if (wavFormat.A03 == 6) {
            this.A06 = new jU(this.A04, this.A05, wavFormat, A01(112, 15, 82), -1);
        } else if (wavFormat.A03 == 7) {
            this.A06 = new jU(this.A04, this.A05, wavFormat, A01(127, 15, 60), -1);
        } else {
            int iA00 = H9.A00(wavFormat.A03, wavFormat.A01);
            if (iA00 != 0) {
                this.A06 = new jU(this.A04, this.A05, wavFormat, A01(142, 9, 116), iA00);
            } else {
                throw 2i.A00(A01(29, 29, 80) + wavFormat.A03);
            }
        }
        this.A01 = 3;
    }

    private void A06(lN lNVar) throws IOException {
        this.A03 = Kn.A00(lNVar);
        this.A01 = 2;
    }

    private void A07(lN lNVar) throws IOException {
        Pair pairA01 = Kn.A01(lNVar);
        this.A00 = ((Long) pairA01.first).intValue();
        long jLongValue = ((Long) pairA01.second).longValue();
        if (this.A03 != -1) {
            String[] strArr = A08;
            if (strArr[7].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "zD8CpsX01ISLh3RSws8RgUnhS";
            strArr2[6] = "h3zG6U6JIHw0";
            if (jLongValue == 4294967295L) {
                jLongValue = this.A03;
            }
        }
        this.A02 = ((long) this.A00) + jLongValue;
        long jA8G = lNVar.A8G();
        if (jA8G != -1 && this.A02 > jA8G) {
            44.A07(A01(100, 12, 18), A01(2, 27, 100) + this.A02 + A01(0, 2, 89) + jA8G);
            this.A02 = jA8G;
        }
        ((Kj) 3M.A01(this.A06)).AA0(this.A00, this.A02);
        this.A01 = 4;
    }

    public static /* synthetic */ GX[] A08() {
        return new GX[]{new jT()};
    }

    public final void AA4(GY gy) {
        this.A04 = gy;
        this.A05 = gy.AJh(0, 1);
        gy.A6G();
    }

    public final int AGb(lN lNVar, Gt gt) throws IOException {
        A02();
        switch (this.A01) {
            case 0:
                A04(lNVar);
                return 0;
            case 1:
                A06(lNVar);
                if (A08[5].length() != 13) {
                    throw new RuntimeException();
                }
                String[] strArr = A08;
                strArr[3] = "VLLh2GyvdfrrOjqYmUQdrqO3c";
                strArr[6] = "Miu4m4vLnYY2";
                return 0;
            case 2:
                A05(lNVar);
                return 0;
            case 3:
                A07(lNVar);
                return 0;
            case 4:
                return A00(lNVar);
            default:
                throw new IllegalStateException();
        }
    }

    public final void AGr() {
    }

    public final void AIM(long j, long j2) {
        this.A01 = j == 0 ? 0 : 4;
        if (this.A06 != null) {
            this.A06.AI0(j2);
        }
    }

    public final boolean AJL(lN lNVar) throws IOException {
        return Kn.A06(lNVar);
    }
}
