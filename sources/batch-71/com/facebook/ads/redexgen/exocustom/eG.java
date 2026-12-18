package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class eG implements Runnable {
    public final /* synthetic */ eJ A00;

    public eG(eJ eJVar) {
        this.A00 = eJVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A0A();
            this.A00.A01.removeCallbacks(this);
            this.A00.A01.postDelayed(this, 250L);
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
