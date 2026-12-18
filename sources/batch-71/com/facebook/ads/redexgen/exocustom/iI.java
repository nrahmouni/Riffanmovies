package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.AdError;
import com.facebook.ads.redexgen.X.7B;
import com.facebook.ads.redexgen.X.Re;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class iI implements Re {
    public final /* synthetic */ 7B A00;

    public iI(7B r1) {
        this.A00 = r1;
    }

    public final void ACM() {
        7B.A06(this.A00).set(true);
        7B.A00(this.A00).AF4(this.A00);
    }

    public final void ACN() {
        7B.A00(this.A00).AF7(this.A00, AdError.CACHE_ERROR);
    }
}
