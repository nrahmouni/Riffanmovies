package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.6g;
import com.facebook.ads.redexgen.X.QJ;
import com.facebook.ads.redexgen.X.Qg;
import com.facebook.ads.redexgen.X.Qn;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class gA implements Qn {
    public final /* synthetic */ 6g A00;

    public gA(6g r1) {
        this.A00 = r1;
    }

    public final void AGP(Qg qg, QJ qj, QJ qj2) {
        this.A00.A1l(qg, qj, qj2);
    }

    public final void AGR(Qg qg, QJ qj, QJ qj2) {
        this.A00.A0r.A0Y(qg);
        this.A00.A1m(qg, qj, qj2);
    }

    public final void AGT(Qg qg, QJ qj, QJ qj2) {
        qg.A0d(false);
        if (this.A00.A0C) {
            if (this.A00.A05.A0R(qg, qg, qj, qj2)) {
                this.A00.A1O();
            }
        } else {
            if (!this.A00.A05.A0Q(qg, qj, qj2)) {
                return;
            }
            this.A00.A1O();
        }
    }

    public final void AJo(Qg qg) {
        this.A00.A06.A1F(qg.A0H, this.A00.A0r);
    }
}
