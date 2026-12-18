package com.facebook.ads.redexgen.X;

import android.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class NL extends AbstractRunnableC0351Vt {
    public final /* synthetic */ Y0 A00;

    public NL(Y0 y0) {
        this.A00 = y0;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0351Vt
    public final void A07() {
        this.A00.A00.finish(3);
        this.A00.A00.A05().overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }
}
