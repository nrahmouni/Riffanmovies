package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.2i;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.Gr;
import com.facebook.ads.redexgen.X.H5;
import com.facebook.ads.redexgen.X.H8;
import com.facebook.ads.redexgen.X.Iy;
import com.facebook.ads.redexgen.X.Iz;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class kQ extends Iz {
    public static byte[] A01;
    public static String[] A02 = {"llfHvvp5w7AsdcfCf5e", "amqCmPcUyTwYr5NdTloeCtiw", "0NAIhycYLxj75", "dj34azdkZPKXRKaV6TbpL4Sg", "ijcAEj6S85lKiCQyoflHjypUMqTEGqRn", "eY0hdp8", "jqGnWXF3Z8AkxtecEpgwxV1mUEmkJWKs", "4zwbE0EN4gXO5y3Vp0p"};
    public static final byte[] A03;
    public static final byte[] A04;
    public boolean A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 125);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-1, 19, 2, 7, 13, -51, 13, 14, 19, 17};
    }

    static {
        A01();
        A04 = new byte[]{79, 112, 117, 115, 72, 101, 97, 100};
        A03 = new byte[]{79, 112, 117, 115, 84, 97, 103, 115};
    }

    public static boolean A02(4J r1) {
        return A03(r1, A04);
    }

    public static boolean A03(4J r4, byte[] bArr) {
        if (r4.A07() < bArr.length) {
            return false;
        }
        int iA09 = r4.A09();
        int startPosition = bArr.length;
        byte[] header = new byte[startPosition];
        int startPosition2 = bArr.length;
        r4.A0k(header, 0, startPosition2);
        r4.A0f(iA09);
        return Arrays.equals(header, bArr);
    }

    public final long A09(4J r3) {
        return A06(Gr.A05(r3.A0l()));
    }

    public final void A0B(boolean z) {
        super.A0B(z);
        if (z) {
            this.A00 = false;
        }
    }

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    @MetaExoPlayerCustomization("Replaces ImmutableList.of with MetaExoPlayerCustomizedCollections")
    public final boolean A0C(4J r8, long j, Iy iy) throws 2i {
        if (A03(r8, A04)) {
            byte[] headerBytes = Arrays.copyOf(r8.A0l(), r8.A0A());
            int iA01 = Gr.A01(headerBytes);
            List listA06 = Gr.A06(headerBytes);
            if (iy.A00 != null) {
                return true;
            }
            iy.A00 = new 2D().A11(A00(0, 10, 33)).A0b(iA01).A0m(48000).A12(listA06).A14();
            return true;
        }
        if (A03(r8, A03)) {
            3M.A02(iy.A00);
            if (this.A00) {
                return true;
            }
            this.A00 = true;
            r8.A0g(A03.length);
            H5 commentHeader = H8.A05(r8, false, false);
            Metadata metadataA02 = H8.A02(MetaExoPlayerCustomizedCollections.A02(commentHeader.A02));
            if (metadataA02 == null) {
                return true;
            }
            2D r4 = iy.A00.A07();
            String[] strArr = A02;
            if (strArr[3].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[3] = "80vtnZ0VGuLh5BtNytGnkcmL";
            strArr2[1] = "kfnMkjsOg47yHVBMKsSTRfGb";
            iy.A00 = r4.A0v(metadataA02.A04(iy.A00.A0P)).A14();
            return true;
        }
        3M.A02(iy.A00);
        return false;
    }
}
