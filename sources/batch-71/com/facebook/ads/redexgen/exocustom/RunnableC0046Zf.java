package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class RunnableC0046Zf implements Runnable {
    public final /* synthetic */ C0047Zg A00;
    public final /* synthetic */ InterfaceC0048Zh A01;

    public RunnableC0046Zf(C0047Zg c0047Zg, InterfaceC0048Zh interfaceC0048Zh) {
        this.A00 = c0047Zg;
        this.A01 = interfaceC0048Zh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            this.A01.ACO();
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
