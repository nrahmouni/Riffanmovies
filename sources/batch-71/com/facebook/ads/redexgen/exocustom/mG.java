package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.EM;
import com.facebook.ads.redexgen.X.EN;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class mG implements EN {
    public long A00;
    public long A01;
    public mG A02;
    public EM A03;

    public mG(long j, int i) {
        A02(j, i);
    }

    public final int A00(long j) {
        return ((int) (j - this.A01)) + this.A03.A00;
    }

    public final mG A01() {
        this.A03 = null;
        mG mGVar = this.A02;
        this.A02 = null;
        return mGVar;
    }

    public final void A02(long j, int i) {
        3M.A08(this.A03 == null);
        this.A01 = j;
        this.A00 = ((long) i) + j;
    }

    public final void A03(EM em, mG mGVar) {
        this.A03 = em;
        this.A02 = mGVar;
    }

    public final EM A6m() {
        return (EM) 3M.A01(this.A03);
    }

    public final mG AC3() {
        if (this.A02 == null || this.A02.A03 == null) {
            return null;
        }
        return this.A02;
    }
}
