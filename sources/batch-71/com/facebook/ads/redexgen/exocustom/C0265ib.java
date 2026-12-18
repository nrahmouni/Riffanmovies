package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.5G;
import com.facebook.ads.redexgen.X.7L;
import com.facebook.ads.redexgen.X.Vt;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0265ib extends Vt {
    public final /* synthetic */ iZ A00;
    public final /* synthetic */ 5G A01;

    public C0265ib(iZ iZVar, 5G r2) {
        this.A00 = iZVar;
        this.A01 = r2;
    }

    public final void A07() {
        7L.A0D(this.A00.A00);
        if (7L.A06(this.A00.A00) != null) {
            this.A01.setAdViewabilityChecker(7L.A06(this.A00.A00));
            7L.A06(this.A00.A00).A0U();
        }
    }
}
