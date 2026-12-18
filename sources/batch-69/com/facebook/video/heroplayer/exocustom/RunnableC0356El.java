package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.El, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class RunnableC0356El implements Runnable {
    public final InterfaceC0355Ek A00;

    public RunnableC0356El(InterfaceC0355Ek interfaceC0355Ek) {
        this.A00 = interfaceC0355Ek;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            this.A00.AE4();
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
