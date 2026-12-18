package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.Gv;
import com.facebook.ads.redexgen.X.Gw;
import com.facebook.ads.redexgen.X.Gx;
import com.facebook.ads.redexgen.X.Kl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class jS implements Gw {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final Kl A04;

    public jS(Kl kl, int i, long j, long j2) {
        this.A04 = kl;
        this.A00 = i;
        this.A03 = j;
        this.A01 = (j2 - j) / ((long) kl.A02);
        this.A02 = A00(this.A01);
    }

    private long A00(long j) {
        return 4a.A0U(j * ((long) this.A00), 1000000L, this.A04.A04);
    }

    public final long A7l() {
        return this.A02;
    }

    public final Gv A8t(long j) {
        long jA0T = 4a.A0T((((long) this.A04.A04) * j) / (((long) this.A00) * 1000000), 0L, this.A01 - 1);
        long j2 = this.A03 + (((long) this.A04.A02) * jA0T);
        long jA00 = A00(jA0T);
        Gx gx = new Gx(jA00, j2);
        if (jA00 >= j || jA0T == this.A01 - 1) {
            return new Gv(gx);
        }
        long j3 = 1 + jA0T;
        return new Gv(gx, new Gx(A00(j3), this.A03 + (((long) this.A04.A02) * j3)));
    }

    public final boolean AAa() {
        return true;
    }
}
