package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.AdError;
import com.facebook.ads.redexgen.X.7B;
import com.facebook.ads.redexgen.X.S7;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class iM implements S7 {
    public final /* synthetic */ 7B A00;

    public iM(7B r1) {
        this.A00 = r1;
    }

    private void A00(boolean z) {
        if (z) {
            7B.A06(this.A00).set(true);
            7B.A00(this.A00).AF4(this.A00);
        } else {
            7B.A00(this.A00).AF7(this.A00, AdError.CACHE_ERROR);
        }
    }

    public final void ACh() {
        A00(false);
    }

    public final void ACq() {
        A00(true);
    }
}
