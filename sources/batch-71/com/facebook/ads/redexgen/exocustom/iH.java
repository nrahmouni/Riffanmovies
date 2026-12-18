package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.AdError;
import com.facebook.ads.redexgen.X.7B;
import com.facebook.ads.redexgen.X.NP;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class iH implements NP {
    public final /* synthetic */ 7B A00;

    public iH(7B r1) {
        this.A00 = r1;
    }

    public final void AEZ(AdError adError) {
        7B.A00(this.A00).AF7(this.A00, adError);
    }

    public final void AEa() {
        7B.A06(this.A00).set(true);
        7B.A00(this.A00).AF4(this.A00);
    }
}
