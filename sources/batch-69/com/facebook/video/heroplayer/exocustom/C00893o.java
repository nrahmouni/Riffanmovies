package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.dO;
import com.facebook.ads.redexgen.X.h9;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C00893o extends DU {
    public final /* synthetic */ dO A00;

    public C00893o(dO dOVar) {
        this.A00 = dOVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final void A03(C3Z c3z) {
        h9 h9Var = new h9(dO.A03(this.A00), c3z.A03(), c3z.A01(), c3z.A02());
        if (c3z.A00() >= 0.05d) {
            h9Var.A06(c3z.A01());
        }
        dO.A00(this.A00);
        dO.A01(this.A00).A04(h9Var);
    }
}
