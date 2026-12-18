package com.instagram.common.viewpoint.core;

import com.facebook.ads.redexgen.X.A8;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class RunnableC0032pn implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C0031pm A01;
    public final /* synthetic */ Exception A02;

    public RunnableC0032pn(C0031pm c0031pm, int i, Exception exc) {
        this.A01 = c0031pm;
        this.A00 = i;
        this.A02 = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            try {
                if (this.A01.A01) {
                    if (!A8.A07 || !this.A01.A08()) {
                        this.A01.A05(this.A01.A05.AC6());
                        this.A01.A04.postDelayed(this.A01.A0A, this.A00);
                    } else {
                        this.A01.A0C();
                    }
                }
            } catch (Exception ex) {
                ex.initCause(this.A02);
                throw ex;
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
