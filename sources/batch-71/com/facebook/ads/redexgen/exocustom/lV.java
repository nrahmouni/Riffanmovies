package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.GK;
import com.facebook.ads.redexgen.X.GL;
import com.facebook.ads.redexgen.X.Gv;
import com.facebook.ads.redexgen.X.Gw;
import com.facebook.ads.redexgen.X.Gx;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class lV implements Gw {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final GL A06;

    public lV(GL gl, long j, long j2, long j3, long j4, long j5, long j6) {
        this.A06 = gl;
        this.A03 = j;
        this.A05 = j2;
        this.A02 = j3;
        this.A04 = j4;
        this.A01 = j5;
        this.A00 = j6;
    }

    public final long A05(long j) {
        return this.A06.AJf(j);
    }

    public final long A7l() {
        return this.A03;
    }

    public final Gv A8t(long j) {
        return new Gv(new Gx(j, GK.A05(this.A06.AJf(j), this.A05, this.A02, this.A04, this.A01, this.A00)));
    }

    public final boolean AAa() {
        return true;
    }
}
