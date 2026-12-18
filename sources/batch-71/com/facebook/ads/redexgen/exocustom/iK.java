package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.AdError;
import com.facebook.ads.redexgen.X.73;
import com.facebook.ads.redexgen.X.7B;
import com.facebook.ads.redexgen.X.Re;
import com.facebook.ads.redexgen.X.U7;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class iK implements Re {
    public final /* synthetic */ 7B A00;
    public final /* synthetic */ boolean A01;

    public iK(7B r1, boolean z) {
        this.A00 = r1;
        this.A01 = z;
    }

    public final void ACM() {
        if (U7.A1o(7B.A02(this.A00)) && this.A01) {
            7B.A04(this.A00, AbstractC0113bu.A01(7B.A02(this.A00), (73) 7B.A01(this.A00), 0, new iL(this)));
        } else {
            7B.A06(this.A00).set(true);
            7B.A00(this.A00).AF4(this.A00);
        }
    }

    public final void ACN() {
        7B.A00(this.A00).AF7(this.A00, AdError.CACHE_ERROR);
    }
}
