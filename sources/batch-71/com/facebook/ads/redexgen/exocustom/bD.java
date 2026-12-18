package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.JR;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class bD implements Runnable {
    public final /* synthetic */ JR A00;

    public bD(JR jr) {
        this.A00 = jr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (JR.A02(this.A00) != null && JR.A02(this.A00).getVisibility() == 0) {
                JR.A0j(this.A00, 8);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
