package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.4K;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class cM implements Runnable {
    public final /* synthetic */ 4K A00;

    public cM(4K r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            4K.A13(this.A00, true);
            4K.A0F(this.A00).AFE(true);
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
