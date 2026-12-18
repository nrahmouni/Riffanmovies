package com.facebook.ads.redexgen.exocustom;

import android.text.TextUtils;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.redexgen.X.NX;
import com.facebook.ads.redexgen.X.RO;
import com.facebook.ads.redexgen.X.S8;
import com.facebook.ads.redexgen.X.SB;
import com.facebook.ads.redexgen.X.SD;
import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.Vk;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0195fa implements NX {
    public static byte[] A03;
    public static String[] A04 = {"2TNZv5rtJTplZyjTIrSAFwUR6QP", "UjegX20Mk8HUIHIT", "Ti96PrkTuXG6IMzmEs5GDJe0LgUxYJn1", "WKFIsio5", "sT4eIPa9", "0D70Whi8Ioa2N41OWBvmw3gUZoSjgMHO", "iH11Sl", "erLbaj7N4o7d5mJ3hEM6"};
    public RO A00;
    public dL A01;
    public final NativeAdBase.MediaCacheFlag A02;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A04[6].length() == 1) {
                throw new RuntimeException();
            }
            A04[0] = "MdmGKNh4C3mG92xgGyorPLR3SXO";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 88);
            i4++;
        }
    }

    public static void A03() {
        A03 = new byte[]{-26, -39, -20, -31, -18, -35, -28, -35, -38, -35, -34, -26, -35};
    }

    static {
        A03();
    }

    public C0195fa(RO ro, dL dLVar, NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        this.A00 = ro;
        this.A01 = dLVar;
        this.A02 = mediaCacheFlag;
    }

    public final void ADB(V1 v1) {
        Vk.A00(new C0198fd(this, v1));
    }

    public final void AEJ(List<iN> list) {
        SF manager = new SF(this.A01);
        String firstRequestId = A02(6, 7, 23);
        for (iN iNVar : list) {
            if (A02(6, 7, 23).equals(firstRequestId)) {
                firstRequestId = iNVar.A0G();
            }
            if (this.A02.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                if (iNVar.A0E().A0F() != null) {
                    manager.A0c(new SD(iNVar.A0E().A0F().getUrl(), iNVar.A0E().A0F().getHeight(), iNVar.A0E().A0F().getWidth(), iNVar.A0G(), A02(0, 6, 32)));
                }
                if (iNVar.A0E().A0E() != null) {
                    manager.A0c(new SD(iNVar.A0E().A0E().getUrl(), iNVar.A0E().A0E().getHeight(), iNVar.A0E().A0E().getWidth(), iNVar.A0G(), A02(0, 6, 32)));
                }
                if (!TextUtils.isEmpty(iNVar.A0E().A0b())) {
                    manager.A0b(new SB(iNVar.A0E().A0b(), iNVar.A0G(), A02(0, 6, 32), iNVar.A0E().A0A()));
                }
            }
        }
        manager.A0X(new C0196fb(this, list), new S8(firstRequestId, A02(0, 6, 32)));
    }
}
