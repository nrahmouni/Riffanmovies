package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.JU;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class b4 implements Runnable {
    public final /* synthetic */ JU A00;

    public b4(JU ju) {
        this.A00 = ju;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (JU.A0n(this.A00)) {
                JU.A0a(this.A00);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
