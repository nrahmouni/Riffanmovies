package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Om;
import com.facebook.ads.redexgen.X.TE;
import com.facebook.ads.redexgen.X.U7;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class Xd {
    public static Xd A02;
    public final Om A00;
    public final Xf A01;

    public Xd(dL dLVar, Executor executor, TE te) {
        this.A01 = new Xf(dLVar);
        this.A00 = new Om(executor, te, dLVar);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(dL dLVar, Executor executor, TE te) {
        if (!U7.A1X(dLVar)) {
            return;
        }
        if (A02 == null) {
            A02 = new Xd(dLVar, executor, te);
            A02.A00();
        } else {
            A02.A02(te);
        }
    }

    private void A02(TE te) {
        Om.A08(this.A00, te);
    }
}
