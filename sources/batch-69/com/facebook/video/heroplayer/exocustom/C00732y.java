package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.dp;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C00732y extends DG {
    public final /* synthetic */ D4 A00;

    public C00732y(D4 d4) {
        this.A00 = d4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final void A03(DH dh) {
        if (this.A00.A01 == null || dh.A00().getAction() != 0) {
            return;
        }
        this.A00.A04.removeCallbacksAndMessages(null);
        this.A00.A07(new dp(this));
    }
}
