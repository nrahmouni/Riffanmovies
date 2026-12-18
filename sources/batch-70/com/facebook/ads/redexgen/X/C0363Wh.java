package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0363Wh {
    public static String[] A05 = {"hdh4k6eZclrlxxYg19ck", "OIQuDIQFpzBifrZrtJIvg4BasUaQd63c", "6y0NffGMqcG8EugdtirNjkqg6svCH2Zl", "13Ua2r6CYJwc6p6BI5coDxRAaPqMz7yS", "7WkbYpbXunBRly3lB1oHckvOip2eqLp6", "2PYz6J8qU0vRqLO17bgOak7iCaiihwk", "gvpJ77qQnx", "SLFhDDNvl2CxgKHJ1vqMDyCxDe74woQD"};
    public boolean A00 = false;
    public final Handler A01 = new Handler(Looper.getMainLooper());
    public final hy A02;
    public final dL A03;
    public final Wf A04;

    public C0363Wh(dL dLVar, hy hyVar, Wf wf) {
        this.A03 = dLVar;
        this.A04 = wf;
        this.A02 = hyVar;
    }

    public static C0363Wh A00(dL dLVar, hy hyVar, Wf wf) {
        Object creativeAsCtaLoggingHelper = dLVar.A0I();
        if (creativeAsCtaLoggingHelper == null) {
            creativeAsCtaLoggingHelper = new C0363Wh(dLVar, hyVar, wf);
            dLVar.A0P(creativeAsCtaLoggingHelper);
        }
        return (C0363Wh) creativeAsCtaLoggingHelper;
    }

    public static boolean A01(dL dLVar) {
        return U7.A1b(dLVar) && WN.A0I(dLVar);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0051 */
    public final C0362Wg A02(hy hyVar) {
        boolean z;
        if (U7.A1h(this.A03)) {
            z = hyVar.A1W() && A01(this.A03);
            return new C0362Wg(z, z);
        }
        boolean zA1W = hyVar.A1W();
        if (zA1W) {
            boolean zA01 = A01(this.A03);
            String[] strArr = A05;
            if (strArr[5].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[2] = "D5RQoHah0ZffyX7n6MMHscTeZuBHZQ8g";
            strArr2[4] = "oKN8Sif1fTCm3hFJqGEcKAR8lt3N8fjA";
            z = zA01;
        }
        return new C0362Wg(zA1W, z);
    }

    public final void A03() {
        this.A00 = false;
        this.A01.removeCallbacksAndMessages(null);
    }
}
