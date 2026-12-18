package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3r;
import com.facebook.ads.redexgen.X.FP;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class RunnableC0119ca implements Runnable {
    public static String[] A01 = {"0fkcP0qkooJjHTVfbhLx2tkCpGd0OFna", "p1gd3B5Ct7DKPvODYQTolzrd0LgfrtBN", "rmYfyU8Bm9KxYrCEfCG", "sF1L969qasPiePpmXEx7adR9aJdAWeLw", "kzt7lopfME6s7OSgWGNwxJKX", "QC51vbu0F72OIK2HY8z2UEZFD0jBOwFS", "4XYSXLyM8M4TfgzDQg4ZpOu7aTKHTlFn", "dVoCiQNodru3wB58oCUk2hQhzsuXsRx5"};
    public final /* synthetic */ FP A00;

    public RunnableC0119ca(FP fp) {
        this.A00 = fp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            3r.A0J(this.A00.A00, UZ.A0b);
        } catch (Throwable th) {
            String[] strArr = A01;
            if (strArr[0].charAt(2) == strArr[5].charAt(2)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[0] = "pO48jkJcNoSwJSuqskXr7bXGjqoRTLk3";
            strArr2[5] = "lGhpcmGFOUbeRs6EVQop3O3OMYtXEEPa";
            Vl.A00(th, this);
        }
    }
}
