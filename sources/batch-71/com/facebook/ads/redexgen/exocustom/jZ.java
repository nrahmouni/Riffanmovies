package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.4I;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.4R;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.KW;
import com.facebook.ads.redexgen.X.Ke;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class jZ implements KW {
    public final 4I A00 = new 4I(new byte[4]);
    public final /* synthetic */ jX A01;

    public jZ(jX jXVar) {
        this.A01 = jXVar;
    }

    public final void A52(4J r8) {
        int tableId = r8.A0I();
        if (tableId != 0) {
            return;
        }
        int tableId2 = r8.A0I();
        if ((tableId2 & 128) == 0) {
            return;
        }
        r8.A0g(6);
        int iA07 = r8.A07() / 4;
        for (int i = 0; i < iA07; i++) {
            r8.A0h(this.A00, 4);
            int programCount = this.A00.A04(16);
            this.A00.A09(3);
            if (programCount == 0) {
                this.A00.A09(13);
            } else {
                int iA04 = this.A00.A04(13);
                if (this.A01.A0B.get(iA04) == null) {
                    this.A01.A0B.put(iA04, new C0291jd(new jY(this.A01, iA04)));
                    jX.A02(this.A01);
                }
            }
        }
        int secondHeaderByte = this.A01.A09;
        if (secondHeaderByte != 2) {
            this.A01.A0B.remove(0);
        }
    }

    public final void AA2(4R r1, GY gy, Ke ke) {
    }
}
