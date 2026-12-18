package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.KL;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class RunnableC0063Zw implements Runnable {
    public final /* synthetic */ KL A00;

    public RunnableC0063Zw(KL kl) {
        this.A00 = kl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (this.A00.A0H.getVisibility() == 0) {
                this.A00.A0p(8);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
