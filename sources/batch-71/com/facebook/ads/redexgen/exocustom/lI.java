package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Gv;
import com.facebook.ads.redexgen.X.Gw;
import com.facebook.ads.redexgen.X.Gx;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class lI implements Gw {
    public final long A00;
    public final Gv A01;

    public lI(long j) {
        this(j, 0L);
    }

    public lI(long j, long j2) {
        this.A00 = j;
        this.A01 = new Gv(j2 == 0 ? Gx.A04 : new Gx(0L, j2));
    }

    public final long A7l() {
        return this.A00;
    }

    public final Gv A8t(long j) {
        return this.A01;
    }

    public final boolean AAa() {
        return false;
    }
}
