package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Tf;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.XJ;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.dO;
import com.facebook.ads.redexgen.X.dR;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class EG implements dR {
    public final dL A01;
    public final US A02;
    public final dO A03;
    public final E1 A04;
    public final String A07;
    public final DR A06 = new DR() { // from class: com.facebook.ads.redexgen.X.3m
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
        public final void A03(C3Y c3y) {
            if (this.A00.A00.booleanValue()) {
                return;
            }
            this.A00.A01.A0F().AII();
            this.A00.A08();
        }
    };
    public final DX A05 = new DX() { // from class: com.facebook.ads.redexgen.X.3l
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
        public final void A03(C00783d c00783d) {
            if (!this.A00.A00.booleanValue()) {
                this.A00.A01.A0F().AIG();
                this.A00.A08();
            }
            this.A00.A00 = true;
        }
    };
    public Boolean A00 = false;

    public EG(dL dLVar, US us, E1 e1, String str, boolean z, C0321Dc c0321Dc, Map<String, String> extraParams) {
        this.A01 = dLVar;
        this.A02 = us;
        this.A07 = str;
        this.A04 = e1;
        this.A03 = new dO(e1, str, z, extraParams);
        if (U7.A25(this.A01)) {
            this.A01.A0F().AID();
            c0321Dc.A0m(this);
        } else {
            this.A01.A0F().AIE();
            this.A04.getEventBus().A03(new Tf[]{this.A06, this.A05});
        }
    }

    public final void A07() {
        EI ei = new EI(this);
        if (this.A04.A0t()) {
            XJ.A00(ei);
        } else {
            this.A04.getStateHandler().post(ei);
        }
    }

    public final synchronized void A08() {
        if (!this.A00.booleanValue()) {
            this.A02.ABQ(this.A07, this.A03.A06());
        }
    }

    public final void AE5() {
        this.A01.A0F().AIH();
        A08();
    }
}
