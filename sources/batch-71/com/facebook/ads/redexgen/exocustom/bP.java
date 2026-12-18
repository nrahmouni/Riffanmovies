package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Is;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class bP implements Runnable {
    public final /* synthetic */ Is A00;

    public bP(Is is) {
        this.A00 = is;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (Is.A0y(this.A00)) {
                Is.A0d(this.A00);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
