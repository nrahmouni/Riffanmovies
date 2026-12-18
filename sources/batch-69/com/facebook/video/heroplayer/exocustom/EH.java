package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.i1;
import com.facebook.ads.redexgen.X.mA;
import com.facebook.ads.redexgen.X.o6;
import com.facebook.ads.redexgen.X.o7;
import com.facebook.ads.redexgen.X.oH;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class EH {
    public static String[] A00 = {"94gd2lHaz6driogpt3Nl1tWsjXgriMxS", "VA5F17cuoV6wg6So0a0DluDefxsQAbFW", "BZfou2TK48MMfd1yJcRZTZ4JcnnWlmHT", "ilV1kn3efEuJyycOIV0UyN70TAMLymqY", "v19hT7CAJaCb1rntEZC2LQpyBVrX3IkZ", "rkpPVUKbY", "FKwb9S", "XsKsPoEAnPyrLBiotdeURrQ5Q46xoiIz"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=16; index=17
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static o6 A01(EC ec, List<? extends EE>[] listArr) {
        C00321h c00321h = new C00321h();
        int i = 0;
        while (true) {
            boolean z = false;
            if (i >= ec.A02()) {
                mA mAVarA06 = ec.A06();
                for (int i2 = 0; i2 < mAVarA06.A01; i2++) {
                    oH oHVarA05 = mAVarA06.A05(i2);
                    int[] iArr = new int[oHVarA05.A01];
                    Arrays.fill(iArr, 0);
                    c00321h.A04(new o7(oHVarA05, false, iArr, new boolean[oHVarA05.A01]));
                }
                return new o6(c00321h.A05());
            }
            mA mAVarA07 = ec.A07(i);
            List<? extends EE> list = listArr[i];
            int i3 = 0;
            while (i3 < mAVarA07.A01) {
                oH oHVarA06 = mAVarA07.A05(i3);
                int iA05 = ec.A05(i, i3, z);
                String[] strArr = A00;
                if (strArr[7].charAt(11) == strArr[0].charAt(11)) {
                    String[] strArr2 = A00;
                    strArr2[7] = "wVGS7RX5kLdrLFKtRIe7uQsNtd1z6IxW";
                    strArr2[0] = "7aERijPLyLRrdgSw5lQfoyda5cW2h3c0";
                    boolean z2 = iA05 != 0;
                    int[] iArr2 = new int[oHVarA06.A01];
                    boolean[] zArr = new boolean[oHVarA06.A01];
                    for (int i4 = 0; i4 < oHVarA06.A01; i4++) {
                        iArr2[i4] = ec.A04(i, i3, i4);
                        boolean z3 = false;
                        if (A00[5].length() == 9) {
                            String[] strArr3 = A00;
                            strArr3[2] = "3DHxmUKuGZITV4091m9MLUNqu1ZkNm0q";
                            strArr3[3] = "2BQZhu0LL1SbQMNt9wHOkoks63NLimX3";
                            for (int i5 = 0; i5 < list.size(); i5++) {
                                EE ee = list.get(i5);
                                if (ee.A9D().equals(oHVarA06) && ee.A9y(i4) != -1) {
                                    z3 = true;
                                    break;
                                }
                            }
                            zArr[i4] = z3;
                        }
                    }
                    c00321h.A04(new o7(oHVarA06, z2, iArr2, zArr));
                    i3++;
                    z = false;
                }
                throw new RuntimeException();
            }
            i++;
        }
    }

    public static o6 A00(EC ec, EE[] eeArr) {
        List listA01;
        List[] listArr = new List[eeArr.length];
        for (int i = 0; i < eeArr.length; i++) {
            EE ee = eeArr[i];
            if (ee != null) {
                listA01 = AbstractC0256Am.A04(ee);
            } else {
                listA01 = i1.A01();
            }
            listArr[i] = listA01;
        }
        return A01(ec, listArr);
    }
}
