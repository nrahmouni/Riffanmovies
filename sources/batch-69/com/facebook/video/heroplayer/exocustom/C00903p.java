package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Kt;
import com.facebook.ads.redexgen.X.cz;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3p, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C00903p extends Kt {
    public final /* synthetic */ cz A00;

    public C00903p(cz czVar) {
        this.A00 = czVar;
    }

    public final void ACO() {
    }

    public final void ADG(int i, String str) {
        cz.A07(this.A00).set(true);
        if (cz.A05(this.A00) != null) {
            cz.A05(this.A00).AE2();
        }
    }

    public final void ADW() {
        if (!cz.A07(this.A00).get() && cz.A08(this.A00).compareAndSet(false, true) && cz.A05(this.A00) != null) {
            cz.A05(this.A00).ADW();
        }
    }

    public final void AFw() {
        if (cz.A05(this.A00) != null) {
            cz.A05(this.A00).AFw();
        }
    }
}
