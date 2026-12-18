package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Vl;
import com.facebook.ads.redexgen.X.nW;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5T, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C5T extends Thread {
    public final /* synthetic */ nW A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5T(nW nWVar, String str) {
        super(str);
        this.A00 = nWVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (Vl.A02(this)) {
            return;
        }
        try {
            nW.A0V(this.A00);
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
