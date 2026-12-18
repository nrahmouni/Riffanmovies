package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.4R;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.H1;
import com.facebook.ads.redexgen.X.KW;
import com.facebook.ads.redexgen.X.Ke;
import com.facebook.ads.redexgen.X.or;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0297jj implements KW {
    public or A00;
    public 4R A01;
    public H1 A02;

    public C0297jj(String str) {
        this.A00 = new 2D().A11(str).A14();
    }

    @EnsuresNonNull({"timestampAdjuster", "output"})
    private void A00() {
        3M.A02(this.A01);
    }

    public final void A52(4J r12) {
        A00();
        long jA03 = this.A01.A03();
        long jA04 = this.A01.A04();
        if (jA03 == -9223372036854775807L || jA04 == -9223372036854775807L) {
            return;
        }
        if (jA04 != this.A00.A0M) {
            this.A00 = this.A00.A07().A0s(jA04).A14();
            this.A02.A6W(this.A00);
        }
        int iA07 = r12.A07();
        this.A02.AI7(r12, iA07);
        this.A02.AIA(jA03, 1, iA07, 0, null);
    }

    public final void AA2(4R r3, GY gy, Ke ke) {
        this.A01 = r3;
        ke.A05();
        this.A02 = gy.AJh(ke.A03(), 5);
        this.A02.A6W(this.A00);
    }
}
