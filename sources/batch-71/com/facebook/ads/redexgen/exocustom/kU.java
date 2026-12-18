package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.Gg;
import com.facebook.ads.redexgen.X.Gh;
import com.facebook.ads.redexgen.X.Gw;
import com.facebook.ads.redexgen.X.Iw;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class kU implements Iw {
    public long A00 = -1L;
    public long A01 = -1L;
    public Gg A02;
    public Gh A03;

    public kU(Gh gh, Gg gg) {
        this.A03 = gh;
        this.A02 = gg;
    }

    public final void A00(long j) {
        this.A00 = j;
    }

    public final Gw A5R() {
        3M.A08(this.A00 != -1);
        return new lK(this.A03, this.A00);
    }

    public final long AGd(lN lNVar) {
        if (this.A01 < 0) {
            return -1L;
        }
        long result = -(this.A01 + 2);
        this.A01 = -1L;
        return result;
    }

    public final void AJR(long j) {
        long[] jArr = this.A02.A01;
        this.A01 = jArr[4a.A0L(jArr, j, true, true)];
    }
}
