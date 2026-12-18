package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.Gv;
import com.facebook.ads.redexgen.X.Gw;
import com.facebook.ads.redexgen.X.Gx;
import com.facebook.ads.redexgen.X.It;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class kW implements Gw {
    public final /* synthetic */ kV A00;

    public kW(kV kVVar) {
        this.A00 = kVVar;
    }

    public /* synthetic */ kW(kV kVVar, It it) {
        this(kVVar);
    }

    public final long A7l() {
        return this.A00.A0B.A05(this.A00.A07);
    }

    public final Gv A8t(long j) {
        long jA06 = this.A00.A0B.A06(j);
        long j2 = this.A00.A09;
        long j3 = this.A00.A08;
        long targetGranule = this.A00.A09;
        long j4 = (j3 - targetGranule) * jA06;
        long targetGranule2 = this.A00.A07;
        long estimatedPosition = 4a.A0T((j2 + (j4 / targetGranule2)) - 30000, this.A00.A09, this.A00.A08 - 1);
        return new Gv(new Gx(j, estimatedPosition));
    }

    public final boolean AAa() {
        return true;
    }
}
