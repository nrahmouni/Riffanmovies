package com.facebook.video.heroplayer.exocustom;

import android.text.TextUtils;
import com.facebook.ads.redexgen.X.N3;
import com.facebook.ads.redexgen.X.Nw;
import com.facebook.ads.redexgen.X.W2;
import com.facebook.ads.redexgen.X.X0;
import com.facebook.ads.redexgen.X.Zp;
import com.facebook.ads.redexgen.X.eW;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class G7 extends eW {
    public final /* synthetic */ G2 A00;

    public G7(G2 g2) {
        this.A00 = g2;
    }

    public final void A03() {
        if (!this.A00.A07.A07()) {
            this.A00.A07.A05();
            if (!TextUtils.isEmpty(this.A00.A02.A25())) {
                this.A00.A05.AB5(this.A00.A02.A25(), new Zp().A03(this.A00.A0B).A02(this.A00.A07).A04(this.A00.A02.A0u()).A05());
                if (this.A00.A02.A1l()) {
                    this.A00.A04.A0F().ADs();
                }
                W2.A00(this.A00.A04).A0E(this.A00.A0A.A8d(), this.A00.A02.A25());
                N3.A07(this.A00.A02.A21(), this.A00.A04);
                this.A00.A04.A0F().A3D();
                Nw.A02(this.A00.A02.A0t(), X0.A00(this.A00.A02.A0v()));
                this.A00.A09.A4b(this.A00.A0A.A88());
            }
        }
    }
}
