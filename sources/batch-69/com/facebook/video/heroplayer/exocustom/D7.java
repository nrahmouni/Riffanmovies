package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Tf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class D7 extends Tf<C3Q> {
    public final /* synthetic */ D6 A00;

    public D7(D6 d6) {
        this.A00 = d6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final void A03(C3Q c3q) {
        if (this.A00.A00 == null) {
            return;
        }
        this.A00.setText(this.A00.A02(this.A00.A00.getDuration() - this.A00.A00.getCurrentPositionInMillis()));
    }

    public final Class<C3Q> A01() {
        return C3Q.class;
    }
}
