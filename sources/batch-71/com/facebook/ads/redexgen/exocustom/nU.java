package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.3T;
import com.facebook.ads.redexgen.X.5n;
import com.facebook.ads.redexgen.X.6W;
import com.facebook.ads.redexgen.X.9Y;
import com.facebook.ads.redexgen.X.ob;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class nU implements 6W {
    public static byte[] A07;
    public static String[] A08 = {"yII62Bxz4ePSH41vB2jdKSugEbZVWw1P", "xxJts2URfaqafakNk2KbG7F81xmmDazV", "4dv2SznKWSxWwafbIX2ls1ujl8jSHd2n", "ZTUBGrXVNXomnx09AH", "GEOoy7FoThRACcjBmfZ1TUIlEpKlWtQ8", "rZtP7yRh3duuKSKGXoPyzbqapeA3agH5", "0fM4GZ86zQsT7VByU2LW0lXLtFUbu0NT", "1qHBrVxL1wzL98lt8KL7QvczAsaDn4yk"};
    public 6W A00;
    public nM A01;
    public boolean A04;
    public final 5n A05;
    public final nG A06;
    public boolean A03 = true;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"}, value = "This reverts a bug introduced in D48802706. The upgraded exoaccounts for this but not the old exo. Hence, this is needed here temporarily")
    public boolean A02 = MetaExoPlayerUpgradeConfig.A03(i2.A1d);

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{86, 110, 119, 111, 114, 107, 119, 126, 59, 105, 126, 117, 127, 126, 105, 126, 105, 59, 118, 126, 127, 114, 122, 59, 120, 119, 116, 120, 112, 104, 59, 126, 117, 122, 121, 119, 126, 127, 53};
    }

    static {
        A01();
    }

    public nU(5n r2, 3T r3) {
        this.A05 = r2;
        this.A06 = new nG(r3);
    }

    private void A02(boolean z) {
        if (A03(z)) {
            this.A03 = true;
            if (this.A04) {
                this.A06.A00();
                return;
            }
            return;
        }
        6W r5 = (6W) 3M.A01(this.A00);
        long jA8h = r5.A8h();
        if (this.A03) {
            long rendererClockPositionUs = this.A06.A8h();
            if (jA8h < rendererClockPositionUs) {
                this.A06.A01();
                return;
            }
            this.A03 = false;
            if (this.A04) {
                nG nGVar = this.A06;
                String[] strArr = A08;
                if (strArr[0].charAt(6) != strArr[7].charAt(6)) {
                    throw new RuntimeException();
                }
                A08[3] = "DdBgGw0WSHdH6u";
                nGVar.A00();
            }
        }
        this.A06.A02(jA8h);
        ob obVarA8e = r5.A8e();
        if (!obVarA8e.equals(this.A06.A8e())) {
            this.A06.AIt(obVarA8e);
            this.A05.AEb(obVarA8e);
        }
    }

    private boolean A03(boolean z) {
        if (this.A01 != null) {
            nM nMVar = this.A01;
            String[] strArr = A08;
            if (strArr[0].charAt(6) != strArr[7].charAt(6)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "259perxNRfR5uYao2q6cSAfIVJfeeK6N";
            strArr2[7] = "EI3wTVxb9Zi5034aB38J7XgUXur7uJJK";
            if (!nMVar.AAG()) {
                if (!this.A01.AAV()) {
                    if (!z) {
                        boolean zA9h = this.A01.A9h();
                        String[] strArr3 = A08;
                        if (strArr3[4].charAt(0) != strArr3[5].charAt(0)) {
                            A08[3] = "UNE8e4mByuhRiLOUb8sZtJ";
                            if (zA9h) {
                            }
                        } else if (zA9h) {
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final long A04(boolean z) {
        A02(z);
        return A8h();
    }

    public final void A05() {
        this.A04 = true;
        this.A06.A00();
    }

    public final void A06() {
        this.A04 = false;
        this.A06.A01();
    }

    public final void A07(long j) {
        this.A06.A02(j);
    }

    public final void A08(nM nMVar) {
        if (nMVar == this.A01) {
            this.A00 = null;
            this.A01 = null;
            this.A03 = true;
        }
    }

    public final void A09(nM nMVar) throws 9Y {
        6W r4 = nMVar.A8L();
        if (r4 != null) {
            6W rendererMediaClock = this.A00;
            if (r4 != rendererMediaClock) {
                6W r3 = this.A00;
                String[] strArr = A08;
                if (strArr[0].charAt(6) != strArr[7].charAt(6)) {
                    throw new RuntimeException();
                }
                A08[3] = "dGOISEf";
                if (r3 == null) {
                    this.A00 = r4;
                    this.A01 = nMVar;
                    this.A00.AIt(this.A06.A8e());
                    return;
                }
                throw 9Y.A02(new IllegalStateException(A00(0, 39, 8)));
            }
        }
    }

    public final ob A8e() {
        if (this.A00 != null) {
            return this.A00.A8e();
        }
        return this.A06.A8e();
    }

    public final long A8h() {
        if (this.A03) {
            return this.A06.A8h();
        }
        return ((6W) 3M.A01(this.A00)).A8h();
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "This reverts a bug introduced in D48802706. The upgraded exoaccounts for this but not the old exo. Hence, this is needed here temporarily")
    public final void AIt(ob obVar) {
        if (this.A00 != null) {
            this.A00.AIt(obVar);
            obVar = this.A00.A8e();
        }
        this.A06.AIt(obVar);
        if (this.A02) {
            this.A05.AEb(obVar);
        }
    }
}
