package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.RH;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C01566d extends DP {
    public final /* synthetic */ RH A00;

    public C01566d(RH rh) {
        this.A00 = rh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final void A03(DQ dq) {
        if (this.A00.A08 != null) {
            Qc.A0L(this.A00.A08.getInternalNativeAd()).A1f(true, true);
        }
        RH.A00(this.A00).onPlayed();
    }
}
