package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.Gd;
import com.facebook.ads.redexgen.X.Gf;
import com.facebook.ads.redexgen.X.Gg;
import com.facebook.ads.redexgen.X.Gh;
import com.facebook.ads.redexgen.X.Iy;
import com.facebook.ads.redexgen.X.Iz;
import com.facebook.ads.redexgen.X.or;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class kT extends Iz {
    public static String[] A02 = {"WZkrugZ9k", "x4SWtznAL", "HpTT9hwXiF", "GejxPsVIqdMqn4uNSueU2CvK5QdcE", "kY6PJZpIMUpeuimCFjYxSQzMMPc04", "AyPx1MENxNPCbM7HZGi1kOnAmMtkHxm9", "mMmHuZ9NaaUgibHMJoRcA4q0AdWca5ys", "Hii3DdXYVzyt8ReiNrO7wglp0i"};
    public Gh A00;
    public kU A01;

    private int A00(4J r5) {
        int i = (r5.A0l()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            r5.A0g(4);
            String[] strArr = A02;
            String str = strArr[6];
            String str2 = strArr[5];
            int iCharAt = str.charAt(19);
            int blockSizeKey = str2.charAt(19);
            if (iCharAt == blockSizeKey) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[1] = "Cisj8wK8S";
            strArr2[0] = "koTyuZ08X";
            r5.A0S();
        }
        int result = Gd.A00(r5, i);
        r5.A0f(0);
        return result;
    }

    public static boolean A01(4J r4) {
        return r4.A07() >= 5 && r4.A0I() == 127 && r4.A0Q() == 1179402563;
    }

    public static boolean A02(byte[] bArr) {
        return bArr[0] == -1;
    }

    public final long A09(4J r3) {
        if (!A02(r3.A0l())) {
            return -1L;
        }
        return A00(r3);
    }

    public final void A0B(boolean z) {
        super.A0B(z);
        if (z) {
            this.A00 = null;
            this.A01 = null;
        }
    }

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean A0C(4J r8, long j, Iy iy) {
        byte[] bArrA0l = r8.A0l();
        Gh gh = this.A00;
        if (gh == null) {
            Gh gh2 = new Gh(bArrA0l, 17);
            this.A00 = gh2;
            iy.A00 = gh2.A08(Arrays.copyOfRange(bArrA0l, 9, r8.A0A()), null);
            return true;
        }
        if ((bArrA0l[0] & 127) == 3) {
            Gg ggA03 = Gf.A03(r8);
            Gh streamMetadata = gh.A09(ggA03);
            this.A00 = streamMetadata;
            this.A01 = new kU(streamMetadata, ggA03);
            return true;
        }
        if (!A02(bArrA0l)) {
            return true;
        }
        if (this.A01 != null) {
            this.A01.A00(j);
            iy.A01 = this.A01;
        }
        or orVar = iy.A00;
        String[] strArr = A02;
        if (strArr[4].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[3] = "zwTfeKiQLRobCpiZaAgtU0oyP8s29";
        strArr2[2] = "wrCWS6iAkk";
        3M.A01(orVar);
        return false;
    }
}
