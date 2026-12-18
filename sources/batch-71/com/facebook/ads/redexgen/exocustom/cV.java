package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Mw;
import com.facebook.ads.redexgen.X.My;
import com.facebook.ads.redexgen.X.N9;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class cV {
    public String A02;
    public String A03;
    public String A04;
    public final Mw A06;
    public final N9 A07;
    public final dL A08;
    public My A01 = My.A01(null);
    public int A00 = 1000;
    public boolean A05 = false;

    public cV(dL dLVar, Mw mw, N9 n9) {
        this.A08 = dLVar;
        this.A06 = mw;
        this.A07 = n9;
    }

    public final cV A09(int i) {
        this.A00 = i;
        return this;
    }

    public final cV A0A(My my) {
        this.A01 = my;
        return this;
    }

    public final cV A0B(String str) {
        this.A04 = str;
        return this;
    }

    public final cV A0C(String str) {
        this.A02 = str;
        return this;
    }

    public final cV A0D(String str) {
        this.A03 = str;
        return this;
    }

    public final cV A0E(boolean z) {
        this.A05 = z;
        return this;
    }

    public final cX A0F() {
        return new cX(this, null);
    }
}
