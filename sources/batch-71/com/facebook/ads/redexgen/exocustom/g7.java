package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.6g;
import com.facebook.ads.redexgen.X.QI;
import com.facebook.ads.redexgen.X.Qg;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class g7 implements QI {
    public final /* synthetic */ 6g A00;

    public g7(6g r1) {
        this.A00 = r1;
    }

    public final void ACK(Qg qg) {
        qg.A0d(true);
        if (qg.A06 != null && qg.A07 == null) {
            qg.A06 = null;
        }
        qg.A07 = null;
        if (!Qg.A0J(qg) && !this.A00.A1x(qg.A0H) && qg.A0i()) {
            this.A00.removeDetachedView(qg.A0H, false);
        }
    }
}
