package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Ef;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class dF implements Runnable {
    public final /* synthetic */ Ef A00;

    public dF(Ef ef) {
        this.A00 = ef;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (this.A00.A0B() == 0) {
                return;
            }
            Ef.A02(this.A00).scrollBy(Ef.A00(this.A00), 0);
            Ef.A01(this.A00).postDelayed(this, 16L);
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
