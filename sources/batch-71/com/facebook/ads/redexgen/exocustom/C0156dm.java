package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.LH;
import com.facebook.ads.redexgen.X.S7;
import com.facebook.ads.redexgen.X.S8;
import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.Vt;
import com.facebook.ads.redexgen.X.XG;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0156dm extends Vt {
    public static String[] A05 = {"peP5GJDM9me8QDpiMTE0HYbhk5UQvsuj", "UmJsGkUZcFFvxG21gGzKuNxtLbnsNH0B", "InCZKAYVJ2xyVT3RLHGk", "cxu83bHx4KSubY78z6WW", "55WyHuuOCemh1dLUozRA9kNqY", "hUMsj3tCoCX6inz1bILbzXUTN", "Ib1pT8H4oQaxudtz", "STVRCs5pIYaR1pHj"};
    public final /* synthetic */ S7 A00;
    public final /* synthetic */ S8 A01;
    public final /* synthetic */ SF A02;
    public final /* synthetic */ ArrayList A03;
    public final /* synthetic */ ArrayList A04;

    public C0156dm(SF sf, ArrayList arrayList, S8 s8, S7 s7, ArrayList arrayList2) {
        this.A02 = sf;
        this.A03 = arrayList;
        this.A01 = s8;
        this.A00 = s7;
        this.A04 = arrayList2;
    }

    public final void A07() {
        AtomicBoolean atomicBooleanA0E = SF.A0E(this.A03);
        if (SF.A07(this.A02) instanceof dL) {
            dL dLVar = (dL) SF.A07(this.A02);
            if (this.A01.A00 == -1) {
                boolean z = atomicBooleanA0E.get();
                String[] strArr = A05;
                if (strArr[6].length() == strArr[7].length()) {
                    String[] strArr2 = A05;
                    strArr2[3] = "VVOoEaVD2AhQqE2eihnl";
                    strArr2[2] = "7KTPepw5ZZxiUEMCto3C";
                    if (z) {
                        dLVar.A0F().A4h(XG.A01(SF.A00(this.A02)));
                    } else {
                        dLVar.A0F().A4f(XG.A01(SF.A00(this.A02)));
                    }
                }
                throw new RuntimeException();
            }
            if (atomicBooleanA0E.get()) {
                LH lhA0F = dLVar.A0F();
                long jA01 = XG.A01(SF.A00(this.A02));
                S8 s8 = this.A01;
                String[] strArr3 = A05;
                if (strArr3[4].length() == strArr3[5].length()) {
                    String[] strArr4 = A05;
                    strArr4[4] = "xsAs6ZK2AKeTr6tr707KlGvOM";
                    strArr4[5] = "GxI5mwrGpMJ9ldsuxbhmmAcT7";
                    lhA0F.A4i(jA01, s8.A00);
                }
                throw new RuntimeException();
            }
            dLVar.A0F().A4g(XG.A01(SF.A00(this.A02)), this.A01.A00);
        }
        SF.A01(this.A02).post(new C0157dn(this, atomicBooleanA0E));
        SF.A0E(this.A04);
    }
}
