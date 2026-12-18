package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.GN;
import com.facebook.ads.redexgen.X.GP;
import com.facebook.ads.redexgen.X.Gc;
import com.facebook.ads.redexgen.X.Gd;
import com.facebook.ads.redexgen.X.Gh;
import com.facebook.ads.redexgen.X.HC;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class lE implements GP {
    public static String[] A03 = {"Qzrb2NyX11iip4M0Dun9HjrVhDBjGiaF", "S4lxERGEQHczdoRlIRLlXReEKfWFWSGc", "txU8e6wljbe290bqTydjfEMDFUDvEmx5", "ZB68ibpDVF3DEFIIdRwQIG37zRUG2jhG", "NKfzuQ6LKFKezVni40AKhLW9Qs", "gUOm4cnsv29C5J2bDVOWEpGrIAhYUn7e", "xRx4EoAOCCZ90h8tA3pJ1YmFxzetviZR", "6LlO7okteSZZNTbDPWq3J1SHLhykMwkf"};
    public final int A00;
    public final Gc A01;
    public final Gh A02;

    public final /* synthetic */ void AFA() {
    }

    public lE(Gh gh, int i) {
        this.A02 = gh;
        this.A00 = i;
        this.A01 = new Gc();
    }

    public /* synthetic */ lE(Gh gh, int i, HC hc) {
        this(gh, i);
    }

    private long A00(lN lNVar) throws IOException {
        while (lNVar.A8a() < lNVar.A8G() - 6 && !Gd.A09(lNVar, this.A02, this.A00, this.A01)) {
            String[] strArr = A03;
            if (strArr[1].charAt(7) == strArr[7].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[6] = "MdA2mB0qiCN7NKRKcBY3aVGEnEzRIKP4";
            strArr2[3] = "Kp5wPJFyOGMB7tBJUi3Fl7WX9iQtExSk";
            lNVar.A3z(1);
        }
        if (lNVar.A8a() >= lNVar.A8G() - 6) {
            lNVar.A3z((int) (lNVar.A8G() - lNVar.A8a()));
            return this.A02.A09;
        }
        return this.A01.A00;
    }

    public final GN AIC(lN lNVar, long j) throws IOException {
        long rightFrameFirstSampleNumber = lNVar.A8f();
        long leftFrameFirstSampleNumber = A00(lNVar);
        long jA8a = lNVar.A8a();
        lNVar.A3z(Math.max(6, this.A02.A06));
        long searchPosition = A00(lNVar);
        long leftFramePosition = lNVar.A8a();
        if (leftFrameFirstSampleNumber <= j && searchPosition > j) {
            return GN.A03(jA8a);
        }
        if (searchPosition <= j) {
            return GN.A05(searchPosition, leftFramePosition);
        }
        return GN.A04(leftFrameFirstSampleNumber, rightFrameFirstSampleNumber);
    }
}
