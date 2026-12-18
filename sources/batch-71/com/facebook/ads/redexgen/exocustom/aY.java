package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Jx;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class aY implements Runnable {
    public final /* synthetic */ Jx A00;

    public aY(Jx jx) {
        this.A00 = jx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            Jx.A0A(this.A00, true);
            if (this.A00.A06.A0E() != null) {
                this.A00.A06.A0E().AFE(true);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
