package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.2i;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.H5;
import com.facebook.ads.redexgen.X.H6;
import com.facebook.ads.redexgen.X.H7;
import com.facebook.ads.redexgen.X.H8;
import com.facebook.ads.redexgen.X.Iy;
import com.facebook.ads.redexgen.X.Iz;
import com.facebook.ads.redexgen.X.J0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class kO extends Iz {
    public static byte[] A05;
    public static String[] A06 = {"uV3egKqPt", "vbtXlOI", "gip2ILD7nBGTUOP5yb7zSULibNYEk", "ypzju5tbq0Qdtgd67o3qNaulkzBfCJSX", "gCa1Tkio4U0hXnRqOcWVPONwWAtrpMS5", "m", "OXoEHzgO5FTzqO33f", "i"};
    public int A00;
    public H5 A01;
    public H7 A02;
    public J0 A03;
    public boolean A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=10; index=10
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private final J0 A02(4J r9) throws IOException {
        if (this.A02 == null) {
            this.A02 = H8.A06(r9);
            return null;
        }
        if (this.A01 == null) {
            this.A01 = H8.A04(r9);
            return null;
        }
        H7 h7 = this.A02;
        H5 h5 = this.A01;
        byte[] bArr = new byte[r9.A0A()];
        System.arraycopy(r9.A0l(), 0, bArr, 0, r9.A0A());
        H6[] h6ArrA0D = H8.A0D(r9, h7.A05);
        return new J0(h7, h5, bArr, h6ArrA0D, H8.A00(h6ArrA0D.length - 1));
    }

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 29);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{-108, -88, -105, -100, -94, 98, -87, -94, -91, -107, -100, -90};
    }

    static {
        A04();
    }

    public static int A00(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    public static int A01(byte b, J0 j0) {
        if (!j0.A04[A00(b, j0.A00, 1)].A03) {
            int modeNumber = j0.A02.A03;
            return modeNumber;
        }
        int modeNumber2 = j0.A02.A04;
        return modeNumber2;
    }

    public static void A05(4J r7, long j) {
        if (r7.A08() < r7.A0A() + 4) {
            r7.A0i(Arrays.copyOf(r7.A0l(), r7.A0A() + 4));
        } else {
            r7.A0e(r7.A0A() + 4);
        }
        byte[] bArrA0l = r7.A0l();
        bArrA0l[r7.A0A() - 4] = (byte) (j & 255);
        bArrA0l[r7.A0A() - 3] = (byte) ((j >>> 8) & 255);
        bArrA0l[r7.A0A() - 2] = (byte) ((j >>> 16) & 255);
        bArrA0l[r7.A0A() - 1] = (byte) (255 & (j >>> 24));
    }

    public static boolean A06(4J r1) {
        try {
            return H8.A0C(1, r1, true);
        } catch (2i unused) {
            return false;
        }
    }

    public final long A09(4J r7) {
        int i = 0;
        if ((r7.A0l()[0] & 1) == 1) {
            return -1L;
        }
        byte b = r7.A0l()[0];
        if (A06[4].charAt(1) != 'C') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[0] = "17tCp0Qcd";
        strArr[6] = "uqZ30DdcDRhFwj0kQ";
        int samplesInPacket = A01(b, (J0) 3M.A02(this.A03));
        if (this.A04) {
            int packetBlockSize = this.A00;
            i = (packetBlockSize + samplesInPacket) / 4;
        }
        A05(r7, i);
        this.A04 = true;
        this.A00 = samplesInPacket;
        return i;
    }

    public final void A0A(long j) {
        super.A0A(j);
        this.A04 = j != 0;
        this.A00 = this.A02 != null ? this.A02.A03 : 0;
    }

    public final void A0B(boolean z) {
        super.A0B(z);
        if (z) {
            this.A03 = null;
            this.A02 = null;
            this.A01 = null;
        }
        this.A00 = 0;
        this.A04 = false;
    }

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean A0C(4J r9, long j, Iy iy) throws IOException {
        if (this.A03 != null) {
            3M.A01(iy.A00);
            return false;
        }
        this.A03 = A02(r9);
        if (this.A03 == null) {
            return true;
        }
        J0 j0 = this.A03;
        H7 h7 = j0.A02;
        ArrayList<byte[]> codecInitializationData = new ArrayList<>();
        codecInitializationData.add(h7.A09);
        codecInitializationData.add(j0.A03);
        iy.A00 = new 2D().A11(A03(0, 12, 22)).A0a(h7.A02).A0j(h7.A00).A0b(h7.A05).A0m(h7.A06).A12(codecInitializationData).A0v(H8.A02(MetaExoPlayerCustomizedCollections.A02(j0.A01.A02))).A14();
        return true;
    }
}
