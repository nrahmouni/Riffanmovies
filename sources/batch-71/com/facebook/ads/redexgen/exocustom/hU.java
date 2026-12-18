package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.S7;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class hU implements S7 {
    public final boolean A00;

    public abstract void A00();

    public abstract void A01(boolean z);

    public hU(boolean z) {
        this.A00 = z;
    }

    public final void ACh() {
        if (this.A00) {
            A00();
        } else {
            A01(false);
        }
    }

    public final void ACq() {
        A01(true);
    }
}
