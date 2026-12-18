package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3r;
import com.facebook.ads.redexgen.X.G2;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class RunnableC0120cb implements Runnable {
    public final /* synthetic */ 3r A00;

    public RunnableC0120cb(3r r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            ((G2) this.A00).A09.A4b(((G2) this.A00).A0A.A7o());
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
