package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Bw;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class f9 implements Runnable {
    public final /* synthetic */ Bw A00;

    public f9(Bw bw) {
        this.A00 = bw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            Bw.A03(this.A00);
            throw null;
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
