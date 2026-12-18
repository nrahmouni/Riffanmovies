package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class S2 extends Thread {
    public final long A00;

    public S2(long j) {
        this.A00 = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC0343Vl.A02(this)) {
            return;
        }
        while (true) {
            try {
                try {
                    Thread.sleep(this.A00);
                } catch (Throwable th) {
                    AbstractC0343Vl.A00(th, this);
                    return;
                }
            } catch (InterruptedException unused) {
            }
            S0.A01();
        }
    }
}
