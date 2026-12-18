package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.3U;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.Go;
import com.facebook.ads.redexgen.X.Gp;
import com.facebook.ads.redexgen.X.Gq;
import com.facebook.ads.redexgen.X.H1;
import com.facebook.ads.redexgen.X.KJ;
import com.facebook.ads.redexgen.X.KQ;
import com.facebook.ads.redexgen.X.KS;
import com.facebook.ads.redexgen.X.KX;
import com.facebook.ads.redexgen.X.Ke;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0301jo implements KJ {
    public static byte[] A0F;
    public static String[] A0G = {"mAIJKcC20Y3eOfYyWQRzrg7mLeRMrJFl", "eZxkBrFzPoxgu8goyyke6z3uoIiInH7I", "", "7SF2NgL0Q5eCPREDvftOSH9OstPB", "tBtJ4FuF4UkjOIbBZeVQSFTGpUKvKhYU", "G", "JQCW8upC74KuI6xTj5WGF", "PsTmzjLTY6QrmqAE1gFrtVK8jOOfhc8D"};
    public long A01;
    public H1 A02;
    public KQ A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public final KX A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean[] A0E = new boolean[3];
    public final KS A0A = new KS(7, 128);
    public final KS A08 = new KS(8, 128);
    public final KS A09 = new KS(6, 128);
    public long A00 = -9223372036854775807L;
    public final 4J A07 = new 4J();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 62);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0F = new byte[]{60, 35, 46, 47, 37, 101, 43, 60, 41};
    }

    static {
        A02();
    }

    public C0301jo(KX kx, boolean z, boolean z2) {
        this.A0B = kx;
        this.A0C = z;
        this.A0D = z2;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    private void A01() {
        3M.A02(this.A02);
    }

    @RequiresNonNull({"output", "sampleReader"})
    private void A03(long j, int i, int i2, long j2) {
        if (!this.A05 || this.A03.A06()) {
            this.A0A.A04(i2);
            this.A08.A04(i2);
            if (!this.A05) {
                if (this.A0A.A03() && this.A08.A03()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(this.A0A.A01, this.A0A.A00));
                    arrayList.add(Arrays.copyOf(this.A08.A01, this.A08.A00));
                    Gp gpA09 = Gq.A09(this.A0A.A01, 3, this.A0A.A00);
                    Go goA07 = Gq.A07(this.A08.A01, 3, this.A08.A00);
                    this.A02.A6W(new 2D().A0y(this.A04).A11(A00(0, 9, 116)).A0w(3U.A01(gpA09.A08, gpA09.A01, gpA09.A04)).A0r(gpA09.A0A).A0f(gpA09.A03).A0Y(gpA09.A00).A12(arrayList).A14());
                    this.A05 = true;
                    this.A03.A04(gpA09);
                    this.A03.A03(goA07);
                    this.A0A.A00();
                    this.A08.A00();
                }
            } else {
                boolean sampleIsKeyFrame = this.A0A.A03();
                if (sampleIsKeyFrame) {
                    this.A03.A04(Gq.A09(this.A0A.A01, 3, this.A0A.A00));
                    this.A0A.A00();
                } else if (this.A08.A03()) {
                    this.A03.A03(Gq.A07(this.A08.A01, 3, this.A08.A00));
                    this.A08.A00();
                }
            }
        }
        if (this.A09.A04(i2)) {
            byte[] bArr = this.A09.A01;
            if (A0G[7].charAt(24) == 'z') {
                throw new RuntimeException();
            }
            String[] strArr = A0G;
            strArr[6] = "IcPmfl1yBNDnokE5CaufU";
            strArr[2] = "";
            this.A07.A0j(this.A09.A01, Gq.A02(bArr, this.A09.A00));
            this.A07.A0f(4);
            this.A0B.A02(j2, this.A07);
        }
        boolean sampleIsKeyFrame2 = this.A03.A07(j, i, this.A05, this.A06);
        if (sampleIsKeyFrame2) {
            this.A06 = false;
        }
    }

    @RequiresNonNull({"sampleReader"})
    private void A04(long j, int i, long j2) {
        if (!this.A05 || this.A03.A06()) {
            this.A0A.A01(i);
            this.A08.A01(i);
        }
        this.A09.A01(i);
        this.A03.A02(j, i, j2);
    }

    @RequiresNonNull({"sampleReader"})
    private void A05(byte[] bArr, int i, int i2) {
        if (!this.A05 || this.A03.A06()) {
            this.A0A.A02(bArr, i, i2);
            this.A08.A02(bArr, i, i2);
        }
        this.A09.A02(bArr, i, i2);
        this.A03.A05(bArr, i, i2);
    }

    public final void A52(4J r18) {
        A01();
        int iA09 = r18.A09();
        int iA0A = r18.A0A();
        byte[] bArrA0l = r18.A0l();
        long j = this.A01;
        int offset = r18.A07();
        this.A01 = j + ((long) offset);
        H1 h1 = this.A02;
        int offset2 = r18.A07();
        h1.AI7(r18, offset2);
        while (true) {
            int iA04 = Gq.A04(bArrA0l, iA09, iA0A, this.A0E);
            if (iA04 == iA0A) {
                A05(bArrA0l, iA09, iA0A);
                return;
            }
            int lengthToNalUnit = Gq.A01(bArrA0l, iA04);
            if (A0G[7].charAt(24) == 'z') {
                throw new RuntimeException();
            }
            String[] strArr = A0G;
            strArr[6] = "800XsA7BA4hpamNrxbWO1";
            strArr[2] = "";
            int i = iA04 - iA09;
            if (i > 0) {
                A05(bArrA0l, iA09, iA04);
            }
            int i2 = iA0A - iA04;
            long j2 = this.A01 - ((long) i2);
            int offset3 = i < 0 ? -i : 0;
            A03(j2, i2, offset3, this.A00);
            A04(j2, lengthToNalUnit, this.A00);
            iA09 = iA04 + 3;
        }
    }

    public final void A5U(GY gy, Ke ke) {
        ke.A05();
        this.A04 = ke.A04();
        this.A02 = gy.AJh(ke.A03(), 2);
        this.A03 = new KQ(this.A02, this.A0C, this.A0D);
        this.A0B.A03(gy, ke);
    }

    public final void AG5() {
    }

    public final void AG6(long j, int i) {
        if (j != -9223372036854775807L) {
            this.A00 = j;
        }
        this.A06 |= (i & 2) != 0;
    }

    public final void AIL() {
        this.A01 = 0L;
        this.A06 = false;
        this.A00 = -9223372036854775807L;
        Gq.A0H(this.A0E);
        this.A0A.A00();
        this.A08.A00();
        this.A09.A00();
        if (this.A03 != null) {
            this.A03.A01();
        }
    }
}
